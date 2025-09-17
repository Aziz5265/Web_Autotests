package com.gucci.entities;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
public class Payment {
    String nameOnCard;
    String cardNumber;
    String cvcCode;
    String expirationMonth;
    String expirationYear;
}
