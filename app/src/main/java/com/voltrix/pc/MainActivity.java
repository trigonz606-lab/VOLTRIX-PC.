package com.voltrix.pc;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 13, 24);
    private final int panel = Color.rgb(20, 28, 46);
    private final int cyan = Color.rgb(40, 210, 230);
    private final int white = Color.rgb(240, 246, 255);
    private final int muted = Color.rgb(150, 165, 190);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(28));
        scroll.addView(root);

        TextView logo = text("VOLTRIX", 31, cyan, true);
        logo.setLetterSpacing(0.12f);
        root.addView(logo);
        TextView pc = text("PC  /  MOBILE EDITION", 12, muted, true);
        pc.setLetterSpacing(0.16f);
        root.addView(pc);

        TextView hero = text("O teu espaço de PC\nno Android.", 27, white, true);
        hero.setPadding(0, dp(34), 0, dp(10));
        root.addView(hero);
        TextView desc = text("Protótipo inicial VOLTRIX PC. Esta versão ainda não virtualiza o Windows nem executa jogos de PC localmente.", 14, muted, false);
        root.addView(desc);

        LinearLayout status = card();
        TextView st = text("ESTADO DO PROJETO", 11, cyan, true);
        status.addView(st);
        TextView st2 = text("ALPHA 0.1  •  INTERFACE INICIAL", 15, white, true);
        st2.setPadding(0, dp(8), 0, 0);
        status.addView(st2);
        root.addView(status, marginTop(26));

        TextView section = text("ATALHOS", 12, muted, true);
        section.setPadding(0, dp(27), 0, dp(12));
        root.addView(section);

        root.addView(action("GOOGLE  /  BROWSER", "Abrir Google no navegador", "https://www.google.com"));
        root.addView(action("MICROSOFT STORE", "Abrir a página web da Store", "https://www.microsoft.com/store"));
        root.addView(info("JOGOS DE PC", "Ainda não disponíveis nesta versão. Será necessário integrar uma solução de streaming ou virtualização compatível."));
        root.addView(info("AMBIENTE WINDOWS", "Em desenvolvimento. Esta aplicação ainda não é um sistema Windows nem um emulador completo."));

        TextView footer = text("VOLTRIX PC  •  BUILD 0.1-ALPHA", 11, muted, true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(30), 0, dp(10));
        root.addView(footer);
        setContentView(scroll);
    }

    private LinearLayout card() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(16), dp(16), dp(16));
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(panel);
        shape.setCornerRadius(dp(16));
        shape.setStroke(dp(1), Color.rgb(39, 61, 86));
        box.setBackground(shape);
        return box;
    }

    private View action(String title, String subtitle, String url) {
        LinearLayout box = card();
        TextView t = text(title, 15, white, true);
        box.addView(t);
        TextView s = text(subtitle, 12, muted, false);
        s.setPadding(0, dp(5), 0, dp(12));
        box.addView(s);
        Button b = new Button(this);
        b.setText("ABRIR");
        b.setTextColor(bg);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan));
        b.setOnClickListener(v -> {
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
            catch (Exception e) { Toast.makeText(this, "Não foi possível abrir o link.", Toast.LENGTH_SHORT).show(); }
        });
        box.addView(b);
        LinearLayout.LayoutParams lp = marginTop(10);
        return box;
    }

    private View info(String title, String body) {
        LinearLayout box = card();
        box.addView(text(title, 15, white, true));
        TextView d = text(body, 12, muted, false);
        d.setPadding(0, dp(7), 0, 0);
        box.addView(d);
        return box;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout.LayoutParams marginTop(int top) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(top);
        return p;
    }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
}
