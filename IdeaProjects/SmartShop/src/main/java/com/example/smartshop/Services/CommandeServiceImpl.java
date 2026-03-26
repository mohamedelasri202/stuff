package com.example.smartshop.Services;

import com.example.smartshop.DTO.CommandeDto;
import com.example.smartshop.DTO.OrderItemDto;
import com.example.smartshop.Exceptions.BusinessValidationException;
import com.example.smartshop.Exceptions.ResourceNotFoundException;
import com.example.smartshop.Mapper.CommandeMapper;
import com.example.smartshop.Mapper.OrderItemMapper;
import com.example.smartshop.Models.*;
import com.example.smartshop.Models.Enums.LoyaltyLevel;
import com.example.smartshop.Models.Enums.OrderStatus;
import com.example.smartshop.Repositories.ClientRepository;
import com.example.smartshop.Repositories.CommandeRepository;
import com.example.smartshop.Repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeServiceImpl implements CommandeServiceInterface {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;
    private final CommandeMapper commandeMapper;
    private final ProductRepository productRepository;
    private final OrderItemMapper orderItemMapper;


    private final BigDecimal DISCOUNT_RATE_PLATINUM = new BigDecimal("0.15");
    private final BigDecimal DISCOUNT_RATE_GOLD = new BigDecimal("0.10");
    private final BigDecimal DISCOUNT_RATE_SILVER = new BigDecimal("0.05");

    private final BigDecimal THRESHOLD_PLATINUM = new BigDecimal("1200.00");
    private final int ORDERS_THRESHOLD_PLATINUM = 20;
    private final BigDecimal THRESHOLD_GOLD = new BigDecimal("800.00");
    private final int ORDERS_THRESHOLD_GOLD = 10;
    private final BigDecimal THRESHOLD_SILVER = new BigDecimal("500.00");
    private final int ORDERS_THRESHOLD_SILVER = 3;
    private final BigDecimal PROMO_RATE = new BigDecimal("0.05");


    public CommandeServiceImpl(CommandeRepository commandeRepository, ClientRepository clientRepository, CommandeMapper commandeMapper, ProductRepository productRepository, OrderItemMapper orderItemMapper) {
        this.commandeRepository = commandeRepository;
        this.clientRepository = clientRepository;
        this.commandeMapper = commandeMapper;
        this.productRepository = productRepository;
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    @Transactional
    public CommandeDto createCommande(CommandeDto commandeDto) {

        Client client = clientRepository.findById(commandeDto.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + commandeDto.getClientId()));


        if (commandeDto.getItems() == null || commandeDto.getItems().isEmpty()) {
            throw new BusinessValidationException("Order must contain at least one item.");
        }


        Commande newCommande = commandeMapper.toEntity(commandeDto);
        newCommande.setClient(client);


        BigDecimal subtotalHT = BigDecimal.ZERO;
        BigDecimal totalDiscountAmount = BigDecimal.ZERO;
        List<OrderItem> itemsToSave = new ArrayList<>();



        for (OrderItemDto itemDto : commandeDto.getItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + itemDto.getProductId()));


            if (itemDto.getQuantity() == null || itemDto.getQuantity() <= 0) {
                throw new BusinessValidationException("Quantity must be greater than zero for product: " + product.getName());
            }


            if (itemDto.getQuantity() > product.getAvailableStock()) {

                newCommande.setOrderStatus(OrderStatus.REJECTED);
                commandeRepository.save(newCommande);
                throw new BusinessValidationException("Stock insufficient for product: " + product.getName() +
                        ". Available: " + product.getAvailableStock());
            }


            OrderItem orderItem = orderItemMapper.toEntity(itemDto);
            orderItem.setCommande(newCommande);
            orderItem.setProduct(product);


            orderItem.setUnitPrice(product.getUnitPrice());


            orderItem.setLineTotal(product.getUnitPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity())));

            subtotalHT = subtotalHT.add(orderItem.getLineTotal());
            itemsToSave.add(orderItem);
        }


        newCommande.setSousTotalHT(subtotalHT);



        BigDecimal currentSubtotalHT = newCommande.getSousTotalHT();
        LoyaltyLevel tier = client.getLoyaltyLevel();
        BigDecimal loyaltyDiscountAmount = BigDecimal.ZERO;
        BigDecimal discountRate = BigDecimal.ZERO;


        if (tier.equals(LoyaltyLevel.PLATINUM) &&
                currentSubtotalHT.compareTo(THRESHOLD_PLATINUM) >= 0) {

            discountRate = DISCOUNT_RATE_PLATINUM;

        } else if (tier.equals(LoyaltyLevel.GOLD) &&
                currentSubtotalHT.compareTo(THRESHOLD_GOLD) >= 0) {

            discountRate = DISCOUNT_RATE_GOLD;

        } else if (tier.equals(LoyaltyLevel.SILVER) &&
                currentSubtotalHT.compareTo(THRESHOLD_SILVER) >= 0) {

            discountRate = DISCOUNT_RATE_SILVER;

        }


        loyaltyDiscountAmount = currentSubtotalHT.multiply(discountRate);
        totalDiscountAmount = totalDiscountAmount.add(loyaltyDiscountAmount);


        if (newCommande.getPromoCode() != null && newCommande.getPromoCode().matches("PROMO-[A-Z0-9]{4}")) {
            BigDecimal promoDiscount = subtotalHT.multiply(PROMO_RATE);
            totalDiscountAmount = totalDiscountAmount.add(promoDiscount);
        }


        newCommande.setTotalDiscountAmount(totalDiscountAmount);


        BigDecimal amountHtAfterDiscount = subtotalHT.subtract(totalDiscountAmount);
        newCommande.setAmountHTAfterDiscount(amountHtAfterDiscount);


        BigDecimal vatAmount = amountHtAfterDiscount.multiply(new BigDecimal("0.20"));
        newCommande.setVat(vatAmount);


        BigDecimal totalHTTC = amountHtAfterDiscount.add(vatAmount);
        newCommande.setTotalWithTax(totalHTTC);




        newCommande.setItems(itemsToSave);
        newCommande.setOrderStatus(OrderStatus.PENDING);
        newCommande.setRemainingAmount(totalHTTC);
        newCommande.setDate(new Date());


        Commande savedCommande = commandeRepository.save(newCommande);


        return commandeMapper.toDto(savedCommande);
    }


    public CommandeDto confirmCommande(Long id) {
        Commande order = commandeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

        if(order.getOrderStatus() != OrderStatus.PENDING) {
            throw new BusinessValidationException("Order status is NOT PENDING");
        }
        Client client = order.getClient();
        if(order.getRemainingAmount().compareTo(BigDecimal.ZERO) != 0) {
            throw new BusinessValidationException("Order cannot be confirmed. Remaining amount due is: " + order.getRemainingAmount());
        }
        for(OrderItem orderItem : order.getItems()) {
            Product product = orderItem.getProduct();
            if(product.getAvailableStock() < orderItem.getQuantity()) {
                throw new BusinessValidationException("Product quantity less than available stock: " + product.getName());
            }
            product.setAvailableStock(product.getAvailableStock() - orderItem.getQuantity());
            productRepository.save(product);
        }
        client.setTotalOrders(client.getTotalOrders() + 1);
        client.setTotalSpent(client.getTotalSpent().add(order.getTotalWithTax()));


        client.setLastOrderDate(new Date());


        if (client.getFirstOrderDate() == null) {
            client.setFirstOrderDate(new Date());
        }


        LoyaltyLevel newTier = calculateNewLoyaltyTier(client.getTotalOrders(), client.getTotalSpent());
        client.setLoyaltyLevel(newTier);


        clientRepository.save(client);



        order.setOrderStatus(OrderStatus.RECEIVED);


        Commande savedCommande = commandeRepository.save(order);

        return commandeMapper.toDto(savedCommande);




    }


    private LoyaltyLevel calculateNewLoyaltyTier(Integer totalOrders, BigDecimal totalSpent) {


        if (totalOrders >= ORDERS_THRESHOLD_PLATINUM || totalSpent.compareTo(THRESHOLD_PLATINUM) >= 0) {
            return LoyaltyLevel.PLATINUM;
        }


        if (totalOrders >= ORDERS_THRESHOLD_GOLD || totalSpent.compareTo(THRESHOLD_GOLD) >= 0) {
            return LoyaltyLevel.GOLD;
        }


        if (totalOrders >= ORDERS_THRESHOLD_SILVER || totalSpent.compareTo(THRESHOLD_SILVER) >= 0) {
            return LoyaltyLevel.SILVER;
        }


        return LoyaltyLevel.BASIC;
    }


    public List<CommandeDto> getAllOrders() {

        List<Commande> orders = commandeRepository.findAll();

        return orders.stream()
                .map(commandeMapper::toDto)
                .collect(Collectors.toList());
    }
    public List<CommandeDto> getOrdersByClient(Long clientId) {


        List<Commande> orders = commandeRepository.findAllByClientId(clientId);


        return orders.stream()
                .map(commandeMapper::toDto)
                .collect(Collectors.toList());
    }








}