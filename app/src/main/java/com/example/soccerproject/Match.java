package com.example.soccerproject;

public class Match implements SoccerEntity{
    String name1;
    String name2;
    String country;
    String league;
    String stadium;
    int age;
    public Match(String name1, String name2, String country, String league, String stadium, int age){
        this.name1 = validate(name1, "Unknown name");
        this.name2 = validate(name2, "Unknown name");
        this.country = validate(country, "Unknown country");
        this.league = validate(league, "Unknown league");
        this.stadium = validate(stadium, "Unknown stadium");
        this.age = ageValidate(age);
    }

    @Override
    public String validate(String value, String defaultValue) {
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
    @Override
    public int ageValidate(int age) {
        return (age <= 0) ? 0 : age;
    }
    @Override
    public String getTeam(){
        return this.name1 + " " + this.name2;
    }
    @Override
    public String getCountry(){
        return this.country;
    }
    @Override
    public int getAge(){
        return this.age;
    }
    @Override
    public String getLeague(){
        return this.league;
    }
    public String getStadium(){
        return this.stadium;
    }
    @Override
    public String getName(){
        return this.name1 + " vs. " + this.name2;
    }
    @Override
    public String searchableText() {
        return (name1 + " " + name2 + " " + league + " " + stadium).toLowerCase();
    }

}