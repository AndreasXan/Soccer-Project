package com.example.soccerproject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {

    protected List<T> items = new ArrayList<>();

    //  Add one item
    public void add(T item) {
        items.add(item);
    }

    //  Add multiple items
    public void addAll(List<T> list) {
        items.addAll(list);
    }
}
