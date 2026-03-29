package com.example.soccerproject;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MatchIterator implements Iterator{
    List<Match> matchList;
    int position = 0;
    MatchIterator(List<Match> matchList){
        this.matchList = matchList;
    }
    @Override
    public boolean hasNext(){
        return position < matchList.size();
    }
    @Override
    public Match next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more players");
        }
        return matchList.get(position++);
    }
}