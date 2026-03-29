package com.example.soccerproject;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;

public class PlayerRepository extends Repository<Player> {

    public PlayerIterator iterator() {
        return new PlayerIterator(items);
    }
    public List<Player> getAll() {
        List<Player> list = new ArrayList<>();

        PlayerIterator it = iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }

        return list;
    }

    public List<Player> filterByIterator(Predicate<Player> condition) {
        List<Player> result = new ArrayList<>();

        PlayerIterator it = iterator();

        while (it.hasNext()) {
            Player p = it.next();

            if (condition.test(p)) {
                result.add(p);
            }
        }

        return result;
    }

}