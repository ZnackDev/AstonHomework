package ru.aston.hometask.module3.adapter;

public class PayPal implements Payment {

    @Override
    public String pay() {
        return "Оплата через PayPal";
    }
}
