package com.stockmodels.exception;

public class AnalysisNotFoundException extends RuntimeException{

    public AnalysisNotFoundException(Long id) {
        super("Analys whit id" + id + "not found");
    }
}
