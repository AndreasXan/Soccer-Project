package com.example.soccerproject;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TeamRepository teamRepo;
    private PlayerRepository playerRepo;
    private MatchRepository matchRepo;
    EditText name1, name2, country, league, extra, age;
    private SoccerAdapter adapter;
    private String currentType = "MATCH";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //  Initialize repos
        teamRepo = new TeamRepository();
        playerRepo = new PlayerRepository();
        matchRepo = new MatchRepository();

        // Add sample data
        teamRepo.addAll(DataProvider.createSampleTeams());
        playerRepo.addAll(DataProvider.createSamplePlayers());
        matchRepo.addAll(DataProvider.createSampleMatches());

        //  Recycler
        RecyclerView recycler = findViewById(R.id.recyclerView);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        adapter = new SoccerAdapter(matchRepo.getAll());
        recycler.setAdapter(adapter);

        // Initialize buttons
        Button btnTeams = findViewById(R.id.btnTeams);
        Button btnPlayers = findViewById(R.id.btnPlayers);
        Button btnMatches = findViewById(R.id.btnMatches);
        Button btnAdd = findViewById(R.id.btnAdd);
        name1 = findViewById(R.id.inputName1);
        name2 = findViewById(R.id.inputName2);
        country = findViewById(R.id.inputCountry);
        league = findViewById(R.id.inputLeague);
        extra = findViewById(R.id.inputExtra);
        age = findViewById(R.id.inputAge);

        btnTeams.setOnClickListener(v -> {
            currentType = "TEAM";
            adapter.update(teamRepo.getAll());

            name2.setVisibility(View.GONE);

            name1.setHint("Team Name");
            extra.setHint("Stadium");
            league.setHint("League");
        });

        btnPlayers.setOnClickListener(v -> {
            currentType = "PLAYER";
            adapter.update(playerRepo.getAll());

            name2.setVisibility(View.GONE);

            name1.setHint("Player Name");
            extra.setHint("Team");
            league.setHint("Position");
        });

        btnMatches.setOnClickListener(v -> {
            currentType = "MATCH";
            adapter.update(matchRepo.getAll());
            name2.setVisibility(View.VISIBLE);
            name1.setHint("Home Team");
            name2.setHint("Away Team");
            country.setHint("Country");
            league.setHint("League");
            extra.setHint("Stadium");
            age.setHint("Year");
        });

        // Add button
        btnAdd.setOnClickListener(v -> {

            String n1 = name1.getText().toString();
            String n2 = name2.getText().toString();
            String c = country.getText().toString();
            String l = league.getText().toString();
            String ex = extra.getText().toString();
            int a = age.getText().toString().isEmpty() ? 0 : Integer.parseInt(age.getText().toString());

            if (currentType.equals("PLAYER")) {

                Player p = new Player(n1, c, l, ex, a);
                playerRepo.add(p);
                adapter.update(playerRepo.getAll());
            }
            else if (currentType.equals("TEAM")) {

                Team t = new Team(n1, c, l, ex, a);
                teamRepo.add(t);
                adapter.update(teamRepo.getAll());
            }
            else {

                Match m = new Match(n1, n2, c, l, ex, a);
                matchRepo.add(m);
                adapter.update(matchRepo.getAll());
            }

            // Clear fields after pressing add button
            name1.setText("");
            name2.setText("");
            country.setText("");
            league.setText("");
            extra.setText("");
            age.setText("");
        });



        // Search
        EditText search = findViewById(R.id.searchBar);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String q = s.toString().toLowerCase();

                if (currentType.equals("PLAYER")) {
                    adapter.update(playerRepo.filterByIterator(
                            p -> p.searchableText().contains(q)
                    ));
                }
                else if (currentType.equals("TEAM")) {
                    adapter.update(teamRepo.filterByIterator(
                            t -> t.searchableText().contains(q)
                    ));
                }
                else {
                    adapter.update(matchRepo.filterByIterator(
                            m -> m.searchableText().contains(q)
                    ));

                }
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void afterTextChanged(Editable s) {}
        });
    }
}