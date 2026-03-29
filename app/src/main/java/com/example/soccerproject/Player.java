package com.example.soccerproject;

public class Player implements SoccerEntity {
        String name;
        String country;
        String league;
        String team;
        int age;

        public Player(String name, String country, String league,String team, int age){
            this.name = validate(name, "Unknown name");
            this.country = validate(country, "Unknown country");
            this.league = validate(league, "Unknown league");
            this.team = validate(team, "Unknwon Team");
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
        public String getName(){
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
        @Override
        public String getTeam(){
            return this.team;
        }
        @Override
        public String searchableText() {
            return (name + " " + team + " " + country + " " + league).toLowerCase();
        }

}
