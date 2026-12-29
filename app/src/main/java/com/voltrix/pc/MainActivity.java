package com.voltrix.pc;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebResourceRequest;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 13, 24);
    private final int panel = Color.rgb(20, 28, 46);
    private final int cyan = Color.rgb(40, 210, 230);
    private final int white = Color.rgb(240, 246, 255);
    private final int muted = Color.rgb(150, 165, 190);
    private LinearLayout root;
    private WebView browser;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showHome();
    }

    private void showHome() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(22), dp(28), dp(22), dp(24));
        page.setBackgroundColor(bg);

        TextView logo = text("VOLTRIX", 31, cyan, true);
        logo.setLetterSpacing(0.12f);
        page.addView(logo);
        TextView pc = text("PC  /  DESKTOP WEB MODE", 12, muted, true);
        pc.setLetterSpacing(0.13f);
        page.addView(pc);

        TextView hero = text("O teu ambiente PC\nno Android.", 27, white, true);
        hero.setPadding(0, dp(30), 0, dp(10));
        page.addView(hero);
        page.addView(text("Acede às versões de computador dos sites dentro do VOLTRIX, sem abrir o navegador normal do tablet.", 14, muted, false));

        LinearLayout status = card();
        status.addView(text("VERSÃO EM DESENVOLVIMENTO", 11, cyan, true));
        status.addView(text("ALPHA 0.2  •  NAVEGADOR DESKTOP", 15, white, true));
        page.addView(status, marginTop(22));

        TextView section = text("SERVIÇOS DE PC", 12, muted, true);
        section.setPadding(0, dp(24), 0, dp(12));
        page.addView(section);
        page.addView(service("MICROSOFT STORE — PC", "Site oficial da Microsoft Store, em modo computador", "https://apps.microsoft.com/"));
        page.addView(service("GOOGLE — DESKTOP", "Google aberto em modo computador dentro do VOLTRIX", "https://www.google.com/?igu=1"));

        LinearLayout note = card();
        note.addView(text("IMPORTANTE", 13, cyan, true));
        TextView body = text("Estas são as páginas oficiais abertas em modo desktop. A aplicação Microsoft Store do Windows não pode ser instalada nem executada diretamente no Android. Jogos de PC e programas Windows ainda não são executados nesta versão.", 12, muted, false);
        body.setPadding(0, dp(7), 0, 0);
        note.addView(body);
        page.addView(note, marginTop(14));

        TextView footer = text("VOLTRIX PC  •  BUILD 0.2-ALPHA", 11, muted, true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(25), 0, 0);
        page.addView(footer);
        setContentView(page);
    }

    private View service(String title, String subtitle, String url) {
        LinearLayout box = card();
        box.addView(text(title, 15, white, true));
        TextView sub = text(subtitle, 12, muted, false);
        sub.setPadding(0, dp(5), 0, dp(10));
        box.addView(sub);
        Button b = new Button(this);
        b.setText("ABRIR NO VOLTRIX");
        b.setTextColor(bg);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan));
        b.setOnClickListener(v -> openDesktop(url));
        box.addView(b);
        return box;
    }

    private void openDesktop(String url) {
        LinearLayout screen = new LinearLayout(this);
        screen.setOrientation(LinearLayout.VERTICAL);
        screen.setBackgroundColor(bg);
        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(8), dp(5), dp(8), dp(5));
        Button back = new Button(this);
        back.setText("‹ VOLTAR");
        back.setAllCaps(false);
        back.setOnClickListener(v -> showHome());
        bar.addView(back, new LinearLayout.LayoutParams(-2, -2));
        TextView label = text("VOLTRIX  /  PC WEB", 12, cyan, true);
        label.setGravity(Gravity.CENTER);
        bar.addView(label, new LinearLayout.LayoutParams(0, -2, 1));
        screen.addView(bar);

        browser = new WebView(this);
        browser.setBackgroundColor(Color.WHITE);
        WebSettings settings = browser.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        browser.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleUrl(view, request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleUrl(view, Uri.parse(url));
            }
        });
        screen.addView(browser, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(screen);
        browser.loadUrl(url);
    }

    private boolean handleUrl(WebView view, Uri uri) {
        String scheme = uri.getScheme();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            return false;
        }
        if ("ms-windows-store".equalsIgnoreCase(scheme)) {
            Toast.makeText(this, "A aplicação Microsoft Store do Windows não está disponível no Android. Continua a usar a loja pelo site.", Toast.LENGTH_LONG).show();
            return true;
        }
        if ("intent".equalsIgnoreCase(scheme)) {
            Toast.makeText(this, "Esta ligação abre uma aplicação do Windows que não está instalada no Android.", Toast.LENGTH_LONG).show();
            return true;
        }
        return true;
    }

    @Override public void onBackPressed() {
        if (browser != null && browser.canGoBack()) browser.goBack();
        else showHome();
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
