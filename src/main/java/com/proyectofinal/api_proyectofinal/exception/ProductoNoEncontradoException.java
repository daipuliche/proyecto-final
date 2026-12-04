package com.proyectofinal.api_proyectofinal.exception;

public class ProductoNoEncontradoException extends RuntimeException{
    public ProductoNoEncontradoException(String mensaje) {

        /*
        el super llama al constructor de la clase padre (RuntimeException) con el mensaje de error 
        guarda el mensaje y lo expone con getMessage() cuando se captura la excepcion
        crear nuestras propias nos permite comunicar errores de dominio con nombres claros, 
        en lugar de usar excepciones genericas como eption o illegalArgumentException
        */

        super(mensaje);
    }
}
