package com.abdogoda.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.xml.xpath.XPath;

@Controller
public class HomeController {
    @Value("${spring.application.name}")
    private String appName;

    @RequestMapping("/")
    public String index(){
        System.out.println(appName);
        return "index.html";
    }

    @RequestMapping("/payments")
    public String payments(){
        return "payments.html";
    }

    @RequestMapping("/payments/{method}")
    @ResponseBody
    public String payments(@PathVariable String method){
        OrderService orderService = switch (method){
            case "paypal" -> orderService = new OrderService(new PayPalPaymentService());
            case "stripe" -> orderService = new OrderService(new StripePaymentService());
            default -> throw  new IllegalArgumentException("Invalid method");
        };

        return orderService.placeOrder();
    }
}
