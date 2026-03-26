package com.example.smartshop.ServiceTest;

import com.example.smartshop.DTO.ClientCreationDto;
import com.example.smartshop.DTO.ClientDto;
import com.example.smartshop.Exceptions.BusinessValidationException;
import com.example.smartshop.Mapper.ClientMapper;
import com.example.smartshop.Models.Client;
import com.example.smartshop.Models.User;
import com.example.smartshop.Models.Enums.LoyaltyLevel;
import com.example.smartshop.Repositories.ClientRepository;
import com.example.smartshop.Repositories.UserRepository;
import com.example.smartshop.Services.ClientServiceImpl;
import com.example.smartshop.Util.PasswordEncoder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClientServiceImplTest {


    @Mock
    private UserRepository userRepository;
    @Mock
    private ClientRepository clientRepository;
    @Mock
    private ClientMapper clientMapper;
    @Mock
    private PasswordEncoder passwordEncoder;


    @InjectMocks
    private ClientServiceImpl clientService;


    private ClientCreationDto creationDto;
    private User mockUser;
    private ClientDto expectedClientDto;


    @BeforeEach
    void setUp() {

        creationDto = new ClientCreationDto();
        creationDto.setUsername("testuser");
        creationDto.setPassword("rawpassword");
        creationDto.setName("Test Corp");
        creationDto.setEmail("test@corp.com");


        mockUser = new User();
        mockUser.setId(1L);


        expectedClientDto = new ClientDto();
        expectedClientDto.setId(5L);
    }


    @Test
    void createClient_Success() {


        Client realClient = new Client();


        Client clientSpy = spy(realClient);


        when(userRepository.findByUsername(creationDto.getUsername())).thenReturn(Optional.empty());


        when(passwordEncoder.encode(creationDto.getPassword())).thenReturn("hashed_password_123");


        when(clientMapper.toClientEntity(creationDto)).thenReturn(clientSpy);


        when(userRepository.save(any(User.class))).thenReturn(mockUser);


        when(clientRepository.save(any(Client.class))).thenReturn(clientSpy);


        when(clientMapper.toDto(clientSpy)).thenReturn(expectedClientDto);


        ClientDto result = clientService.createClient(creationDto);



        assertNotNull(result);
        assertEquals(5L, result.getId(), "The returned DTO should have the generated Client ID.");


        verify(clientSpy, times(1)).setUser(mockUser);


        verify(clientSpy, times(1)).setLoyaltyLevel(LoyaltyLevel.BASIC);
        verify(clientSpy, times(1)).setTotalSpent(BigDecimal.ZERO);


        verify(userRepository, times(1)).save(any(User.class));
        verify(clientRepository, times(1)).save(clientSpy); // Client save must use the SPY/real object
    }


    @Test
    void createClient_UsernameExists_ThrowsException() {

        when(userRepository.findByUsername(creationDto.getUsername())).thenReturn(Optional.of(mockUser));


        assertThrows(BusinessValidationException.class,
                () -> clientService.createClient(creationDto),
                "Should throw BusinessValidationException when username already exists.");


        verify(userRepository, never()).save(any(User.class));
        verify(clientRepository, never()).save(any(Client.class));
    }
}