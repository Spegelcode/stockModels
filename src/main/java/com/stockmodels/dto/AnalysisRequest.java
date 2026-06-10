package com.stockmodels.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AnalysisRequest {

    @NotBlank(message = "Symbol cannot be empty")
    @Pattern(regexp ="^[A-Z]{1,5}$", message = "Symbol must be 1-5 uppercase letters")
    private String symbol;

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}
