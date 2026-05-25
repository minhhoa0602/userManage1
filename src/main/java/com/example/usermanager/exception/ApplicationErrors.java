package com.example.usermanager.exception;


public class ApplicationErrors  {
    public static ApplicationException USER_EXISTED = new ApplicationException(4001,400,"username existed");
    public static ApplicationException USER__NOT_FOUND = new ApplicationException(4002,400,"user not found");

    public static ApplicationException DEPARTMENT_NOT_FOUND = new ApplicationException(4004,400,"department not found");
}
