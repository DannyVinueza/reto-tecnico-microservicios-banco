package com.reto.cuentas.exception;

public class SaldoNoDisponibleException extends RuntimeException{
    public SaldoNoDisponibleException(String message){
        super(message);
    }
}
