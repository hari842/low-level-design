package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import patterns.structuralDesignPatterns.decorator.AlmondMilk;
import patterns.structuralDesignPatterns.decorator.Beverage;
import patterns.structuralDesignPatterns.decorator.Espresso;
import patterns.structuralDesignPatterns.decorator.GoatMilk;
import patterns.structuralDesignPatterns.decorator.Milk;
import patterns.behavioralDesignPatterns.observer.EmailNotification;
import patterns.behavioralDesignPatterns.observer.OrderService;
import patterns.behavioralDesignPatterns.observer.ProductOrder;
import patterns.behavioralDesignPatterns.observer.SmsNotification;
import patterns.behavioralDesignPatterns.observer.WhatsappNotification;
import patterns.behavioralDesignPatterns.strategy.AbstractApplications;
import patterns.behavioralDesignPatterns.strategy.CardPayment;
import patterns.behavioralDesignPatterns.strategy.Phonepe;

@RestController
@RequestMapping("/demo")
public class PatternDemoController {
    @GetMapping("/strategy")
    public String strategy() {
        AbstractApplications phonepe = new Phonepe();
        phonepe.setPayment(new CardPayment());
        phonepe.makePayment();
        return "PhonePe switched at runtime to CardPayment";
    }

    @GetMapping("/decorator")
    public String decorator() {
        Beverage beverage = new Milk(new Espresso());
        beverage = new AlmondMilk(beverage);
        beverage = new GoatMilk(beverage);
        return beverage.getDescription() + ", Cost : " + beverage.cost();
    }

    @GetMapping("/observer")
    public String observer() {
        OrderService orderService = new OrderService();
        orderService.registerObservers(new EmailNotification());
        orderService.registerObservers(new SmsNotification());
        orderService.registerObservers(new WhatsappNotification());
        orderService.updateOrderStatus("SHIPPING");

        ProductOrder productOrder = new ProductOrder();
        productOrder.registerObservers(new WhatsappNotification());
        productOrder.updateOrderStatus("APPROVED");

        return "Observer demo completed";
    }
}
