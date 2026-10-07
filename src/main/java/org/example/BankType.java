package org.example;
import java.math.BigDecimal;

public enum BankType {
/*
    NEO("NeoCredit Bank", new BigDecimal("0.01")),
    AUM("Arum Finteh", new BigDecimal("0.02")),
    VTA("Vector Alliance Bank", new BigDecimal(("0.00")));
*/
    NEO("НеоКредит Банк", new BigDecimal("0.01")),
    AUM("Арум Финтех", new BigDecimal("0.02")),
    VTA("Вектор Альянс Банк", new BigDecimal(("0.00")));

    public String name;
    public BigDecimal comission;

    BankType(String name, BigDecimal comission) {
        this.name = name;
        this.comission = comission;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getComission() {
        return comission;
    }
}
