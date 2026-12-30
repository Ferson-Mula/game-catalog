package com.fersonmula.game_catalog.controllers.exceptions;

import java.util.HashMap;
import java.util.Map;

public class ValidationError extends StandardError {

    private final Map<String, String> errors = new HashMap<>();



    public Map<String, String> getErrors() {
        return errors;
    }


}
