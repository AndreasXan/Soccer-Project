package com.example.soccerproject;

import java.util.List;
import java.util.ArrayList;

public class DataProvider {
    static List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga", "Camp Nou", 1899));
        teams.add(new Team("Manchester United", "England", "Premier League", "Old Trafford", 1878));
        teams.add(new Team("Bayern Munich", "Germany", "Bundesliga", "Allianz Arena", 1900));
        teams.add(new Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897));
        teams.add(new Team("Paris Saint-Germain", "France", "Ligue 1", "Parc des Princes", 1970));
        teams.add(new Team("Ajax Amsterdam", "Netherlands", "Eredivisie", "Johan Cruyff Arena",
                1900));
        teams.add(new Team("River Plate", "Argentina", "Primera División", "El Monumental", 1901));
        teams.add(new Team("Flamengo", "Brazil", "Brasileirão", "Maracanã", 1895));
        return teams;
    }
    // Example Players Data
    static List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();

        players.add(new Player("Lionel Messi", "Argentina", "Forward", "FC Barcelona", 34));
        players.add(new Player("Cristiano Ronaldo", "Portugal", "Forward", "Juventus", 36));
        players.add(new Player("Robert Lewandowski", "Poland", "Forward", "Bayern Munich", 32));
        players.add(new Player("Kevin De Bruyne", "Belgium", "Midfielder", "Manchester City", 29));
        players.add(new Player("Virgil van Dijk", "Netherlands", "Defender", "Liverpool", 30));
        players.add(new Player("Manuel Neuer", "Germany", "Goalkeeper", "Bayern Munich", 35));
        players.add(new Player("Kylian Mbappé", "France", "Forward", "Paris Saint-Germain", 22));
        players.add(new Player("Erling Haaland", "Norway", "Forward", "Borussia Dortmund", 20));
        players.add(new Player("Bruno Fernandes", "Portugal", "Midfielder", "Manchester United", 26));
        players.add(new Player("Joshua Kimmich", "Germany", "Midfielder", "Bayern Munich", 26));
        players.add(new Player("Jan Oblak", "Slovenia", "Goalkeeper", "Atletico Madrid", 28));
        players.add(new Player("Neymar Jr.", "Brazil", "Forward", "Paris Saint-Germain", 29));

        return players;
    }
    // Example Matches Data
    static List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();

        matches.add(new Match("FC Barcelona", "Real Madrid", "Spain", "La Liga", "Camp Nou", 2023));
        matches.add(new Match("Manchester United", "Liverpool", "England", "Premier League", "Old Trafford", 2023));
        matches.add(new Match("Bayern Munich", "Borussia Dortmund", "Germany", "Bundesliga", "Allianz Arena", 2023));
        matches.add(new Match("Juventus", "AC Milan", "Italy", "Serie A", "Allianz Stadium", 2023));
        matches.add(new Match("Paris Saint-Germain", "Lyon", "France", "Ligue 1", "Parc des Princes", 2023));
        matches.add(new Match("FC Barcelona", "Bayern Munich", "Europe", "Champions League", "Camp Nou", 2023));
        matches.add(new Match("Manchester City", "Paris Saint-Germain", "Europe", "Champions League", "Etihad Stadium", 2023));
        matches.add(new Match("Liverpool", "Ajax Amsterdam", "Europe", "Champions League", "Anfield", 2023));

        return matches;
    }
}
