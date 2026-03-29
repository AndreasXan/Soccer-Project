package com.example.soccerproject;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class TeamRepository extends Repository<Team> {

    public TeamIterator iterator() {
        return new TeamIterator(items);
    }

    public List<Team> getAll() {
        List<Team> list = new ArrayList<>();

        TeamIterator it = iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }

        return list;
    }

    public List<Team> filterByIterator(Predicate<Team> condition) {
        List<Team> result = new ArrayList<>();

        TeamIterator it = iterator();

        while (it.hasNext()) {
            Team t = it.next();

            if (condition.test(t)) {
                result.add(t);
            }
        }

        return result;
    }
}
