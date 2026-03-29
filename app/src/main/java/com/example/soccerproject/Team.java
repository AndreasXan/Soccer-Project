package com.example.soccerproject;

public class Team implements SoccerEntity{
    String name;
    String country;
    String league;
    String stadium;
    int age;
    public Team(String name, String country, String league, String stadium, int age){
        this.name = validate(name, "Unknown name");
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

        return this.name;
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

        return this.name;
    }
    @Override
    public String searchableText() {
        return (name + " " + country + " " + league + " " + stadium).toLowerCase();
    }


}
