package com.example.soccerproject;

public interface SoccerEntity {
    public String getName();
    public String getCountry();
    public int getAge();
    public String getLeague();
    public String validate(String value, String defaultValue);
    public int ageValidate(int age);
    public String getTeam();

    String searchableText();
    }

