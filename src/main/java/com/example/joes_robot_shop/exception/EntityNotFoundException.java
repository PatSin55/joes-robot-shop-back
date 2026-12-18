package com.example.joes_robot_shop.exception;

public class EntityNotFoundException extends Exception{
    public EntityNotFoundException(String message) {
        super(message);
    }

    public static <T> EntityNotFoundException createEntityNotFoundException(T param,String nomObjet, Class c, String function ) {
        String message = "Cet objet n'existe pas en base de données: Attribut: "+nomObjet+": "+param+", classe:"+c+"Fonction: "+function;
        return new EntityNotFoundException(message);
    }
}
