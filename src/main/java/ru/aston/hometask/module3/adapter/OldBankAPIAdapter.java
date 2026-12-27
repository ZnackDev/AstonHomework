package ru.aston.hometask.module3.adapter;

public class OldBankAPIAdapter implements Payment {

    private final OldBankAPI oldBankAPI;

    public OldBankAPIAdapter(OldBankAPI oldBankAPI) {
        this.oldBankAPI = oldBankAPI;
    }

    @Override
    public String pay() {
        return oldBankAPI.oldBankPaymentProcess();
    }
}
