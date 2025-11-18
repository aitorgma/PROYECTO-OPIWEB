package com.opiweb.app.exceptions;

public class UsuarioNotFoundException extends RuntimeException{
    public UsuarioNotFoundException (Long id){
        super("No se ha encontrado el usuario con ID: "+ id);
    }
 public UsuarioNotFoundException(String username) {
        super("No se ha encontrado el usuario de alias: " + username);
    }

}