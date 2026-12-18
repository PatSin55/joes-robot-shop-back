package com.example.joes_robot_shop.exception;

public class EntityAlreadyExistException extends Exception{
    public EntityAlreadyExistException(String message) {
        super(message);
    }

    public static <T> EntityAlreadyExistException createEntityAlreadyExistException(T param, Class c, String function ) {
        String message = "Cet objet existe déja en base de données:"+param+", classe:"+c+"Fonction: "+function;
        return new EntityAlreadyExistException(message);
    }
}
