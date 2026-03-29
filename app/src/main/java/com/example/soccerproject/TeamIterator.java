package com.example.soccerproject;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class TeamIterator implements Iterator{
    List<Team> teamList;
    int position = 0;
    TeamIterator(List<Team> teamList){
        this.teamList = teamList;
    }
    @Override
    public boolean hasNext(){
        return position < teamList.size();
    }
    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more players");
        }
        return teamList.get(position++);
    }
}