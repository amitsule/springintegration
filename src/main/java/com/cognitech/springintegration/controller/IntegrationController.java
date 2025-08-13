package com.cognitech.springintegration.controller;

import com.cognitech.springintegration.model.Address;
import com.cognitech.springintegration.model.Student;
import com.cognitech.springintegration.service.IntegrationGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/integrate")
public class IntegrationController
{
    private IntegrationGateway gateway;

    public IntegrationController(IntegrationGateway gateway)
    {
        this.gateway = gateway;
    }

    @GetMapping(value = "{name}")
    public String getMessageFromIntegrationService(@PathVariable("name") String name)
    {
        return this.gateway.sendMessage(name);
    }

    @PostMapping
    public void processStudent(@RequestBody Student student)
    {
        this.gateway.processStudent(student);
    }

    @PostMapping("/student")
    public void processPostStudent(@RequestBody Student student)
    {
        this.gateway.process(student);
    }

    @PostMapping("/address")
    public void processStudent(@RequestBody Address address)
    {
        this.gateway.process(address);
    }
}
