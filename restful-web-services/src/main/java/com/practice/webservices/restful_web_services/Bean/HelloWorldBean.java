package com.practice.webservices.restful_web_services.Bean;

public class HelloWorldBean {
    private String message;
    public HelloWorldBean(String message){
        this.message = message;
    }
    public void setMessage(String message){
        this.message = message;
    }
    public String getMessage(){
        return message;
    }
    @Override
    public String toString(){
        return "Hello World Bean [message=" + message + "]";
    }
}
