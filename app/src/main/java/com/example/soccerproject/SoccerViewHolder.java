package com.example.soccerproject;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class SoccerViewHolder extends RecyclerView.ViewHolder {

    private TextView textMain;
    private TextView textSub;

    public SoccerViewHolder(View itemView) {
        super(itemView);

        textMain = itemView.findViewById(R.id.textMain);
        textSub = itemView.findViewById(R.id.textSub);
    }

    public void bind(SoccerEntity item) {

        textMain.setText(item.getName());

        //Show attributes depending on the object type
        if (item instanceof Match) {
            Match m = (Match) item;
            textSub.setText(" Country: " + m.getCountry() + " | League: " + m.getLeague() + " | Stadium: " + m.getStadium() + " | Year: " + m.getAge());
        }
        else if (item instanceof Player) {
            Player p = (Player) item;
            textSub.setText(" Country: " + p.getCountry() +" | Team :" + p.getTeam() + " | League: " + p.getLeague() + " |  Age: " + p.getAge());
        }
        else if (item instanceof Team) {Team t = (Team) item;textSub.setText(" Country: " + t.getCountry() + " | League: " + t.getLeague() + " | Stadium: " + t.getStadium() + " | Age: " + t.getAge());
        }
    }
}
