package com.sr.user.service.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public  ResourceNotFoundException(){
        super("Resource Not found on server !!");
    }

    public  ResourceNotFoundException(String massage){
        super(massage);
    }

    //extra properties you want to implement here...........

}
