package com.gucci.entities;

import net.datafaker.Faker;

import java.util.Locale;

public class PaymentGenerated {

    private static final Faker faker = new Faker(new Locale("en"));

     public static Payment randomPayment(){

         return Payment.builder()
                 .nameOnCard(faker.name().firstName())
                 .cardNumber(faker.finance().creditCard())
                 .cvcCode(faker.number().digits(3))
                 .expirationMonth(String.valueOf(faker.number().numberBetween(1,12)))
                 .expirationYear(String.valueOf(faker.number().numberBetween(2025,2035)))
                 .build();
     }
}
