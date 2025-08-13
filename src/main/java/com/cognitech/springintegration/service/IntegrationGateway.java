package com.cognitech.springintegration.service;

import com.cognitech.springintegration.Constants;
import com.cognitech.springintegration.model.Student;
import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.stereotype.Component;

@MessagingGateway
public interface IntegrationGateway
{
    @Gateway(requestChannel = Constants.GATEWAY_CHANNEL)
    public String sendMessage(String message);

    @Gateway(requestChannel = Constants.STUDENT_CHANNEL)
    public String processStudent(Student student);

    @Gateway(requestChannel = Constants.ROUTER_CHANNEL)
    public <T> void process(T object);
}
