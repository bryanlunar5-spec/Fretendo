
package com.fredetendo.cloud;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int bg = Color.rgb(8, 13, 25);
    int panel = Color.rgb(19, 29, 49);
    int cyan = Color.rgb(101, 214, 255);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(1);
        page.setPadding(40, 50, 40, 40);
        scroll.addView(page);

        addText(page, "FREDETENDO CLOUD", 27, Color.WHITE, true);
        addText(page, "SEU MUNDO GAMER NA NUVEM", 14, cyan, true);

        addGame(page, "GTA V", "Mundo aberto", 
            "https://www.xbox.com/pt-BR/cloud-gaming");

        addGame(page, "FORZA HORIZON", "Corrida",
            "https://www.xbox.com/pt-BR/cloud-gaming");

        addGame(page, "FORTNITE", "Multiplayer",
            "https://www.xbox.com/pt-BR/cloud-gaming");

        addGame(page, "GEFORCE NOW", "Catálogo de jogos de PC",
            "https://www.nvidia.com/en-us/geforce-now/");

        addText(page, "FREDETENDO CLOUD 1.0", 13,
            Color.LTGRAY, false);

        setContentView(scroll);
    }

    void addGame(LinearLayout page, String name,
                 String genre, String url) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(1);
        card.setPadding(25, 25, 25, 25);
        card.setBackground(round(panel, 20));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 25, 0, 0);
        page.addView(card, params);

        addText(card, name, 21, Color.WHITE, true);
        addText(card, genre, 14, Color.LTGRAY, false);

        Button button = new Button(this);
        button.setText("ABRIR SERVIÇO");
        button.setAllCaps(false);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(
                Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        card.addView(button);
    }

    void addText(LinearLayout parent, String value,
                 int size, int color, boolean bold) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        parent.addView(text);
    }

    GradientDrawable round(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        return shape;
    }
}
