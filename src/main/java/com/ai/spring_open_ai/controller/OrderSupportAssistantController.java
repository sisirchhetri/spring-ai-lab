package com.ai.spring_open_ai.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.spring_open_ai.service.OrderSupportAssistantService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController 
@RequestMapping("/api")
public class OrderSupportAssistantController {

    private  OrderSupportAssistantService orderSupportAssistantService;

    public OrderSupportAssistantController(OrderSupportAssistantService orderSupportAssistantService) {
        this.orderSupportAssistantService = orderSupportAssistantService;
    }

    @GetMapping("/order-support")
    public String getOrderSupportResponse(
        @RequestParam String customerName,
        @RequestParam String orderId, 
        @RequestParam String customerMessage){

        // return orderSupportAssistantService.assitWithOrderSupport(customerName, orderId, customerMessage);
        return orderSupportAssistantService.assitWithOrderSupportTemplateResouce(customerName, orderId, customerMessage);
    } 

    @GetMapping("/order-support-policy-specific")
    public String getOrderSupportResponse1(
        @RequestParam String customerName,
        @RequestParam String orderId, 
        @RequestParam String customerMessage){

        // return orderSupportAssistantService.assitWithOrderSupport(customerName, orderId, customerMessage);
        return orderSupportAssistantService.assitWithOrderSupportTemplateResouceNPromptStuffing(customerName, orderId, customerMessage);
    } 

}
