package com.example.soccerproject;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;


public class MatchRepository extends Repository<Match> {
    public MatchIterator iterator() {
        return new MatchIterator(items);
    }

    public List<Match> getAll() {
        List<Match> list = new ArrayList<>();

        MatchIterator it = iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }

        return list;
    }
    public List<Match> filterByIterator(Predicate<Match> condition) {
        List<Match> result = new ArrayList<>();

        MatchIterator it = iterator();

        while (it.hasNext()) {
            Match m = it.next();

            if (condition.test(m)) {
                result.add(m);
            }
        }

        return result;
    }
}