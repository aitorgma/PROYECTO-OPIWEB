package com.opiweb.app.exceptions;

public class VotoDuplicadoException extends RuntimeException{
    public VotoDuplicadoException (String username, String opcion){
        super("El usuario '"+ username + "' ya ha respondido a esta encuesta. Su respuesta ha sido: " + opcion);
    }

}