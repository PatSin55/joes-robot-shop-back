package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.exception.EntityNotFoundException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;

public class Utils {
    public static boolean isEmpty(String s){
        return s.isBlank()||s.isEmpty();
    }

    public static boolean isNull(String s){
        return Objects.equals(s, null);
    }

    public static boolean exists(String s){
        return !isNull(s)&&!isEmpty(s);
    }

    public static <T> T checkExists(T param, Class classOfTheFunction, String function, String objectName){
        if (param!=null){
            return param;
        }
        else {
            throw new IllegalArgumentException("Le paramètre "+objectName+" est obligatoire mais sa valeur est "+param+". Classe:"+classOfTheFunction.getName()+", fonction "+function);
        }

    }

    public static <T> void checkExistss(T param, Class classOfTheFunction, String function, String objectName){
        if (param!=null){
            // C'est bon ca existe
        }
        else {
            throw new IllegalArgumentException("Le paramètre "+param+" est obligatoire. Classe:"+classOfTheFunction.getName()+", fonction "+function);
        }

    }

    public static <T,K> T checkEntityExistInDb(K param, Function<K, Optional<T>> function, String nomObj, Class classeAppelante, String fonctionAppelante) throws EntityNotFoundException {
        return function.apply(param).orElseThrow(
                () ->
                        EntityNotFoundException.createEntityNotFoundException(
                                param,
                                nomObj,
                                classeAppelante,
                                fonctionAppelante
                        )
        );
    }



    public static String sha256(String input) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    digest.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder();

            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }

            return hex.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Long randomid(){
        return  ThreadLocalRandom.current()
                .nextLong(1L, 9999L)+System.currentTimeMillis();
    }
}
