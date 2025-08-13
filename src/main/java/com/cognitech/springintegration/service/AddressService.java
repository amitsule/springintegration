package com.cognitech.springintegration.service;

import com.cognitech.springintegration.Constants;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessagingException;

public class AddressService
{
    @ServiceActivator(inputChannel = Constants.ADDRESS_ROUTER_CHANNEL)
    public void receiveStudentMessage(Message<?> message) throws MessagingException
    {
        System.out.println("================ address.router.channel ============");
        System.out.println(message);
        System.out.println("====================================================");
        System.out.println(message.getPayload());
    }
}
