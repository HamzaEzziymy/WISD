package com.example.creditcardproject;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "creditCard")
public class CreditCard {
    private Long CreditCardId;
    private int number;
    private String type;

    public CreditCard() {}

    public CreditCard(Long creditCardId, int number, String type) {
        this.CreditCardId = creditCardId;
        this.number = number;
        this.type = type;
    }

//    geters
    public Long getCreditCardId() {
        return CreditCardId;
    }
    public int getNumber() {
        return number;
    }
    public String getType() {
        return type;
    }
//    seters

    public void setCreditCardId(Long creditCardId) {
        CreditCardId = creditCardId;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setType(String type) {
        this.type = type;
    }

    public CharSequence getCardNumber() {
        return null;
    }
}
