package com.example.joes_robot_shop.configuration;

import com.example.joes_robot_shop.exception.EntityAlreadyExistException;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerException {

    @ExceptionHandler(EntityAlreadyExistException.class)
    public ResponseEntity<String> handle(EntityAlreadyExistException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST) // Mettre un code pour chaque type d'entité? créer une classe avec tous les codes d'erreur en constante et une fonction qui renvoit le code en fonction de la classe qui est concerné par l'erreur
                // Ou encore renvoyé le code d'erreur direct dans le service lors du throw nex Exception
                .body(ex.getMessage());
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handle(EntityNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getMessage());
    }
}
