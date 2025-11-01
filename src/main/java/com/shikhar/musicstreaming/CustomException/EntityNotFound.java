package com.shikhar.musicstreaming.CustomException;

import javax.persistence.EntityNotFoundException;

public class EntityNotFound extends RuntimeException {
    public EntityNotFound(String msg){
        super(msg);
    }
}
