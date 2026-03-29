package com.example.soccerproject;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class PlayerIterator implements Iterator{
    List<Player> playerList;
    int position = 0;
    PlayerIterator(List<Player> playerList){
        this.playerList = playerList;
    }
    @Override
    public boolean hasNext(){
        return position < playerList.size();
    }
    @Override
    public Player next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more players");
        }
        return playerList.get(position++);
    }
    }


