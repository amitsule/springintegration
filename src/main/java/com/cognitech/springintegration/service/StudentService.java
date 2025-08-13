package com.cognitech.springintegration.service;

import com.cognitech.springintegration.Constants;
import com.cognitech.springintegration.model.Student;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class StudentService
{
    @ServiceActivator(inputChannel = Constants.STUDENT_OBJECT_JSON_CHANNEL, outputChannel = Constants.STUDENT_JSON_OBJECT_CHANNEL)
    public Message<?> receiveMessage(Message<?> message) throws MessagingException
    {
        System.out.println("====================================================");
        System.out.println(message);
        System.out.println("====================================================");
        System.out.println("Object to JSON : " + message.getPayload());
        return message;
    }

    //----------------------------------------------------------------------------------------------------------
    @ServiceActivator(inputChannel = Constants.STUDENT_JSON_OBJECT_FROM_TRANSFORMER_CHANNEL)
    public void processJsonToObject(Message<?> message) throws MessagingException
    {
        MessageChannel replyChannel = (MessageChannel) message.getHeaders().getReplyChannel();
        MessageBuilder.fromMessage(message);
        System.out.println("====================================================");
        System.out.println("Json To Object : " + message.getPayload());
        Student student = (Student) message.getPayload();
        Message<?> newMessage = MessageBuilder.withPayload(student.toString()).build();
        replyChannel.send(newMessage);
    }

    //----------------------------------------------------------------------------------------------------------
    @ServiceActivator(inputChannel = Constants.STUDENT_ROUTER_CHANNEL)
    public void receiveStudentMessage(Message<?> message) throws MessagingException
    {
        System.out.println("================ student.router.channel ============");
        System.out.println(message);
        System.out.println("====================================================");
        System.out.println(message.getPayload());
    }

    //----------------------------------------------------------------------------------------------------------
    @ServiceActivator(inputChannel = "student.channel.1")
    public void receiveStudentChannel1Message(Message<?> message) throws MessagingException
    {
        System.out.println("================ student.channel.1 =================");
        System.out.println(message);
        System.out.println("====================================================");
        System.out.println(message.getPayload());
    }

    //----------------------------------------------------------------------------------------------------------
    @ServiceActivator(inputChannel = "student.channel.2")
    public void receiveStudentChannel2Message(Message<?> message) throws MessagingException
    {
        System.out.println("================ student.channel.2 =================");
        System.out.println(message);
        System.out.println("====================================================");
        System.out.println(message.getPayload());
    }
}
