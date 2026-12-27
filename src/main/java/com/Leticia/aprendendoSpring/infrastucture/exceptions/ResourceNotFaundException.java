package com.Leticia.aprendendoSpring.infrastucture.exceptions;

public class ResourceNotFaundException extends RuntimeException{

    public ResourceNotFaundException(String mensagem){
        super(mensagem);
    }
    public ResourceNotFaundException(String mensagem, Throwable throwable){
        super (mensagem,throwable);
    }
}
