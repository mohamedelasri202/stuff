package com.bloodbank.service;

import com.bloodbank.dao.ReceiverDAO;
import com.bloodbank.model.AvailabilityStatusRecipient;
import com.bloodbank.model.Recipient;
import com.bloodbank.model.UrgencyLevel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReceiverService {


    ReceiverDAO receiverDAO ;

    public ReceiverService(){
        this.receiverDAO = new ReceiverDAO();

    }

    public void addRecipient(Recipient recipient){
        receiverDAO.save(recipient);
    }

    public Recipient getRecipientById   (long recipientId){
       return  receiverDAO.getRecipientById(recipientId);
    }
    public Recipient updateRecipientStatus(long recipientId, AvailabilityStatusRecipient status){
        return receiverDAO.updateRecipientStatus(recipientId,status);
    }


    public Map<UrgencyLevel ,Long  > getReceiversByUrgencyLevel(){
       return   receiverDAO.getAllReceivers().stream().collect(Collectors.groupingBy(Recipient::getUrgency,Collectors.counting()));
    }

}
