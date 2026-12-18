package com.example.joes_robot_shop.exception;

public class DatabaseActionException extends Exception{
    public DatabaseActionException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseActionException(String message) {
        super(message);
    }

    public static <T> DatabaseActionException createDatabaseActionException(T param, Class c, String function ) {
        String message = "Une erreur s'est produite lors de l'action sur la base de donnée avec cette donnée:"+param+", classe:"+c+"Fonction: "+function;
        return new DatabaseActionException(message);
    }
}
