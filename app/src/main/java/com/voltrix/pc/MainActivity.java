package com.voltrix.pc;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7, 11, 22);
    private final int panel = Color.rgb(17, 25, 43);
    private final int panel2 = Color.rgb(23, 35, 57);
    private final int cyan = Color.rgb(37, 220, 235);
    private final int white = Color.rgb(242, 247, 255);
    private final int muted = Color.rgb(145, 163, 190);
    private WebView browser;
    private ValueCallback<Uri[]> fileChooserCallback;
    private static final int FILE_CHOOSER_REQUEST = 7401;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showHome();
    }

    private void showHome() {
        browser = null;
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(bg);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(18), dp(20), dp(28));
        scroll.addView(page);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("VOLTRIX", 25, cyan, true);
        logo.setLetterSpacing(0.10f);
        top.addView(logo, new LinearLayout.LayoutParams(0, -2, 1));
        TextView edition = pill("PC • ALPHA 0.14");
        top.addView(edition);
        page.addView(top);

        TextView tagline = text("O TEU ESPAÇO DIGITAL", 10, muted, true);
        tagline.setLetterSpacing(0.18f);
        tagline.setPadding(0, dp(3), 0, dp(18));
        page.addView(tagline);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(22), dp(20), dp(20));
        GradientDrawable heroBg = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(13, 69, 91), Color.rgb(20, 35, 67), Color.rgb(26, 25, 57)});
        heroBg.setCornerRadius(dp(22));
        hero.setBackground(heroBg);
        TextView eyebrow = text("BEM-VINDO AO VOLTRIX", 10, cyan, true);
        eyebrow.setLetterSpacing(0.13f);
        hero.addView(eyebrow);
        TextView heading = text("O teu PC.\nÀ tua maneira.", 29, white, true);
        heading.setPadding(0, dp(12), 0, dp(7));
        hero.addView(heading);
        hero.addView(text("Um launcher em evolução para aceder a serviços e experiências web em modo computador.", 13, Color.rgb(205, 218, 237), false));
        TextView state = pill("●  SISTEMA ONLINE");
        state.setPadding(dp(11), dp(8), dp(11), dp(8));
        LinearLayout.LayoutParams stateLp = new LinearLayout.LayoutParams(-2, -2);
        stateLp.topMargin = dp(18);
        hero.addView(state, stateLp);
        page.addView(hero);

        LinearLayout searchRow = new LinearLayout(this);
        searchRow.setGravity(Gravity.CENTER_VERTICAL);
        searchRow.setPadding(0, dp(13), 0, dp(3));
        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextColor(white);
        search.setHintTextColor(muted);
        search.setHint("Pesquisar na web ou escrever um endereço");
        search.setTextSize(13);
        search.setPadding(dp(13), 0, dp(10), 0);
        search.setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan));
        searchRow.addView(search, new LinearLayout.LayoutParams(0, dp(48), 1));
        Button searchButton = new Button(this);
        searchButton.setText("IR");
        searchButton.setTextColor(bg);
        searchButton.setAllCaps(false);
        searchButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan));
        LinearLayout.LayoutParams searchButtonLp = new LinearLayout.LayoutParams(dp(64), dp(48));
        searchButtonLp.leftMargin = dp(8);
        searchRow.addView(searchButton, searchButtonLp);
        searchButton.setOnClickListener(v -> openSearch(search.getText().toString()));
        search.setOnEditorActionListener((v, actionId, event) -> {
            openSearch(search.getText().toString());
            return true;
        });
        page.addView(searchRow);

        section(page, "APLICAÇÕES", "Abre os teus serviços");
        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);
        row1.addView(appTile("M", "Microsoft\nStore", "Catálogo oficial Microsoft", cyan,
                v -> openDesktop("https://apps.microsoft.com/")), weight());
        row1.addView(appTile("G", "Google", "Pesquisa • Desktop", Color.rgb(89, 160, 255),
                v -> openDesktop("https://www.google.com/?igu=1")), weight());
        page.addView(row1);
        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);
        row2.addView(appTile("W", "Web Browser", "Navegação integrada", Color.rgb(157, 125, 255),
                v -> openDesktop("https://www.google.com/?igu=1")), weight());
        row2.addView(appTile("?", "Sobre", "Estado do projeto", Color.rgb(255, 177, 91),
                v -> showAbout()), weight());
        page.addView(row2);
        LinearLayout row3 = new LinearLayout(this);
        row3.setOrientation(LinearLayout.HORIZONTAL);
        row3.addView(appTile("S", "Steam", "Loja • Versão web", Color.rgb(115, 150, 255),
                v -> openDesktop("https://store.steampowered.com/")), weight());
        row3.addView(appTile("Y", "YouTube", "Vídeos • Versão web", Color.rgb(255, 91, 91),
                v -> openDesktop("https://www.youtube.com/")), weight());
        page.addView(row3);
        LinearLayout row4 = new LinearLayout(this);
        row4.setOrientation(LinearLayout.HORIZONTAL);
        row4.addView(appTile("X", "Xbox Cloud", "Jogos por streaming", Color.rgb(112, 205, 125),
                v -> openDesktop("https://www.xbox.com/play")), weight());
        row4.addView(appTile("+", "Adicionar", "Mais serviços em breve", Color.rgb(255, 177, 91),
                v -> Toast.makeText(this, "Mais aplicações serão adicionadas nas próximas versões.", Toast.LENGTH_SHORT).show()), weight());
        page.addView(row4);

        LinearLayout row5 = new LinearLayout(this);
        row5.setOrientation(LinearLayout.HORIZONTAL);
        row5.addView(appTile("W", "Motor Windows", "Diagnóstico local", Color.rgb(80, 205, 170),
                v -> showCompatibility()), weight());
        page.addView(row5);

        section(page, "CENTRO DE CONTROLO", "Informação da versão");
        LinearLayout info = card();
        info.addView(infoLine("VERSÃO", "ALPHA 0.14"));
        info.addView(separator());
        info.addView(infoLine("PLATAFORMA", "Android • Telemóvel e tablet"));
        info.addView(separator());
        info.addView(infoLine("MODO", "Web em formato desktop"));
        page.addView(info, marginTop(10));

        TextView warning = text("A Store abre o catálogo oficial da Microsoft. As ligações da aplicação Windows são encaminhadas para a página web do produto; instalar aplicações MSIX/UWP e executar a Store nativa ainda requer o motor Windows local.", 11, muted, false);
        warning.setPadding(dp(4), dp(16), dp(4), 0);
        page.addView(warning);
        TextView footer = text("VOLTRIX PC  •  FEITO PARA EVOLUIR", 10, muted, true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(24), 0, 0);
        page.addView(footer);
        setContentView(scroll);
    }

    private LinearLayout appTile(String symbol, String name, String detail, int accent, View.OnClickListener click) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setPadding(dp(13), dp(14), dp(10), dp(14));
        tile.setMinimumHeight(dp(142));
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(panel);
        shape.setCornerRadius(dp(17));
        shape.setStroke(dp(1), Color.rgb(37, 53, 78));
        tile.setBackground(shape);
        TextView icon = new TextView(this);
        icon.setText(symbol);
        icon.setTextSize(20);
        icon.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        icon.setTextColor(bg);
        icon.setGravity(Gravity.CENTER);
        GradientDrawable iconBg = new GradientDrawable();
        iconBg.setColor(accent);
        iconBg.setCornerRadius(dp(12));
        icon.setBackground(iconBg);
        tile.addView(icon, new LinearLayout.LayoutParams(dp(42), dp(42)));
        TextView title = text(name, 14, white, true);
        title.setPadding(0, dp(12), 0, dp(3));
        tile.addView(title);
        tile.addView(text(detail, 10, muted, false));
        tile.setOnClickListener(click);
        return tile;
    }

    private LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1);
        p.setMargins(dp(4), dp(4), dp(4), dp(4));
        return p;
    }

    private void section(LinearLayout page, String title, String subtitle) {
        TextView t = text(title, 12, cyan, true);
        t.setLetterSpacing(0.12f);
        t.setPadding(0, dp(24), 0, dp(3));
        page.addView(t);
        page.addView(text(subtitle, 11, muted, false));
    }

    private void showRemotePc() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(20), dp(20), dp(24));
        page.setBackgroundColor(bg);
        Button back = new Button(this);
        back.setText("‹  Voltar ao VOLTRIX");
        back.setAllCaps(false);
        back.setOnClickListener(v -> showHome());
        page.addView(back);
        TextView heading = text("LIGAR AO TEU PC REAL", 23, white, true);
        heading.setPadding(0, dp(22), 0, dp(8));
        page.addView(heading);
        page.addView(text("Os jogos correm no Windows verdadeiro do teu computador e a imagem é transmitida para o Android.", 14, muted, false));
        LinearLayout info = card();
        info.addView(infoLine("COMPUTADOR", "Windows 10/11"));
        info.addView(separator());
        info.addView(infoLine("SERVIDOR", "Sunshine"));
        info.addView(separator());
        info.addView(infoLine("CLIENTE", "Moonlight"));
        page.addView(info, marginTop(20));
        TextView steps = text("COMO CONFIGURAR", 12, cyan, true);
        steps.setPadding(0, dp(24), 0, dp(10));
        page.addView(steps);
        page.addView(text("1. No PC Windows, instala e abre o Sunshine.\n2. Configura a palavra-passe no Sunshine.\n3. Liga o tablet à mesma rede Wi-Fi do PC.\n4. Abre o Moonlight, escolhe o PC e faz o emparelhamento.\n5. Seleciona o ambiente de trabalho ou um jogo para transmitir.", 13, white, false));
        Button launch = new Button(this);
        launch.setText("ABRIR MOONLIGHT");
        launch.setAllCaps(false);
        launch.setTextColor(bg);
        launch.setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan));
        page.addView(launch, marginTop(22));
        launch.setOnClickListener(v -> {
            try {
                Intent intent = getPackageManager().getLaunchIntentForPackage("com.limelight");
                if (intent != null) startActivity(intent);
                else startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.limelight")));
            } catch (Exception e) {
                try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.limelight"))); }
                catch (Exception ignored) { Toast.makeText(this, "Não foi possível abrir o Moonlight.", Toast.LENGTH_SHORT).show(); }
            }
        });
        TextView note = text("Esta primeira integração abre o cliente Moonlight. A transmissão é real, mas ainda não está incorporada diretamente no VOLTRIX. O PC anfitrião tem de estar ligado.", 11, muted, false);
        note.setPadding(0, dp(18), 0, 0);
        page.addView(note);
        setContentView(page);
    }

    private void showCompatibility() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(20), dp(20), dp(26));
        page.setBackgroundColor(bg);
        Button back = new Button(this);
        back.setText("‹  Voltar ao VOLTRIX");
        back.setAllCaps(false);
        back.setOnClickListener(v -> showHome());
        page.addView(back);

        TextView heading = text("MOTOR WINDOWS LOCAL", 23, white, true);
        heading.setPadding(0, dp(22), 0, dp(8));
        page.addView(heading);
        page.addView(text("O VOLTRIX está a preparar a execução local de aplicações Windows. Esta página verifica as capacidades reais do teu Android; não finge que o dispositivo é um PC.", 13, muted, false));

        android.app.ActivityManager am = (android.app.ActivityManager)getSystemService(ACTIVITY_SERVICE);
        android.app.ActivityManager.MemoryInfo mem = new android.app.ActivityManager.MemoryInfo();
        am.getMemoryInfo(mem);
        String abi = android.os.Build.SUPPORTED_ABIS != null && android.os.Build.SUPPORTED_ABIS.length > 0
                ? android.os.Build.SUPPORTED_ABIS[0] : "Desconhecida";
        String ram = String.format(java.util.Locale.US, "%.1f GB", mem.totalMem / 1073741824.0);
        String gpu = getPackageManager().hasSystemFeature("android.hardware.vulkan.version")
                ? "Vulkan disponível" : "Vulkan não confirmado";
        LinearLayout details = card();
        details.addView(infoLine("PROCESSADOR / ABI", abi));
        details.addView(separator());
        details.addView(infoLine("MEMÓRIA RAM", ram));
        details.addView(separator());
        details.addView(infoLine("ANDROID", android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")"));
        details.addView(separator());
        details.addView(infoLine("GRÁFICOS", gpu));
        page.addView(details, marginTop(18));

        TextView status = text("ESTADO DO MOTOR", 12, cyan, true);
        status.setPadding(0, dp(24), 0, dp(8));
        page.addView(status);
        WindowsRuntime.Status runtime = WindowsRuntime.inspect(this);
        page.addView(text("VERIFICAÇÃO DOS COMPONENTES", 12, cyan, true));
        page.addView(text(runtime.summary(), 13, white, false));
        TextView path = text("Pasta preparada: " + runtime.root.getAbsolutePath(), 10, muted, false);
        path.setPadding(0, dp(12), 0, 0);
        page.addView(path);
        TextView disclaimer = text("O verificador não instala nem executa componentes. Nesta compilação, Wine, Box64, rootfs e camada gráfica ainda não estão incluídos.", 11, muted, false);
        disclaimer.setPadding(0, dp(14), 0, 0);
        page.addView(disclaimer);
        TextView note = text("Próxima etapa: integrar e compilar os componentes de compatibilidade para ARM64 e testar primeiro aplicações Windows simples. Jogos com anti-cheat, drivers ou requisitos gráficos especiais podem não funcionar.", 11, muted, false);
        note.setPadding(0, dp(18), 0, 0);
        page.addView(note);
        setContentView(page);
    }

    private void showAbout() {
        Toast.makeText(this, "VOLTRIX PC Alpha 0.14 • Verificação do motor local.", Toast.LENGTH_LONG).show();
    }

    private TextView pill(String value) {
        TextView t = text(value, 9, cyan, true);
        t.setGravity(Gravity.CENTER);
        GradientDrawable b = new GradientDrawable();
        b.setColor(Color.rgb(20, 63, 76));
        b.setCornerRadius(dp(30));
        t.setBackground(b);
        t.setPadding(dp(9), dp(6), dp(9), dp(6));
        return t;
    }

    private LinearLayout card() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(15), dp(7), dp(15), dp(7));
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(panel);
        shape.setCornerRadius(dp(16));
        shape.setStroke(dp(1), Color.rgb(37, 53, 78));
        box.setBackground(shape);
        return box;
    }

    private View separator() {
        View v = new View(this);
        v.setBackgroundColor(Color.rgb(37, 53, 78));
        return new LinearLayout.LayoutParams(-1, dp(1)).height == 0 ? v : makeSeparator();
    }

    private View makeSeparator() {
        View v = new View(this);
        v.setBackgroundColor(Color.rgb(37, 53, 78));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(1));
        p.topMargin = dp(2); p.bottomMargin = dp(2);
        v.setLayoutParams(p);
        return v;
    }

    private View infoLine(String key, String value) {
        LinearLayout line = new LinearLayout(this);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(0, dp(10), 0, dp(10));
        TextView left = text(key, 10, muted, true);
        line.addView(left, new LinearLayout.LayoutParams(0, -2, 1));
        line.addView(text(value, 11, white, true));
        return line;
    }

    private void openDesktop(String url) {
        LinearLayout screen = new LinearLayout(this);
        screen.setOrientation(LinearLayout.VERTICAL);
        screen.setBackgroundColor(bg);
        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(8), dp(5), dp(8), dp(5));
        Button back = new Button(this);
        back.setText("‹");
        back.setTextSize(20);
        back.setAllCaps(false);
        back.setOnClickListener(v -> {
            if (browser != null && browser.canGoBack()) browser.goBack();
            else showHome();
        });
        bar.addView(back, new LinearLayout.LayoutParams(dp(48), -2));
        TextView label = text("VOLTRIX  /  PC WEB", 11, cyan, true);
        label.setGravity(Gravity.CENTER);
        bar.addView(label, new LinearLayout.LayoutParams(0, -2, 1));
        Button refresh = new Button(this);
        refresh.setText("↻");
        refresh.setTextSize(19);
        refresh.setAllCaps(false);
        refresh.setOnClickListener(v -> { if (browser != null) browser.reload(); });
        bar.addView(refresh, new LinearLayout.LayoutParams(dp(48), -2));
        Button external = new Button(this);
        external.setText("↗");
        external.setTextSize(18);
        external.setAllCaps(false);
        external.setOnClickListener(v -> openExternalBrowser());
        bar.addView(external, new LinearLayout.LayoutParams(dp(44), -2));
        Button home = new Button(this);
        home.setText("⌂");
        home.setTextSize(19);
        home.setAllCaps(false);
        home.setOnClickListener(v -> showHome());
        bar.addView(home, new LinearLayout.LayoutParams(dp(44), -2));
        screen.addView(bar);
        ProgressBar loading = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        loading.setMax(100);
        loading.setProgressTintList(android.content.res.ColorStateList.valueOf(cyan));
        loading.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(panel2));
        screen.addView(loading, new LinearLayout.LayoutParams(-1, dp(3)));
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
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        browser.setWebChromeClient(new WebChromeClient() {
            @Override public void onProgressChanged(WebView view, int newProgress) {
                loading.setProgress(newProgress);
                loading.setVisibility(newProgress >= 100 ? View.GONE : View.VISIBLE);
            }
            @Override public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> callback,
                    FileChooserParams params) {
                if (fileChooserCallback != null) {
                    fileChooserCallback.onReceiveValue(null);
                    fileChooserCallback = null;
                }
                fileChooserCallback = callback;
                try {
                    Intent intent = params.createIntent();
                    startActivityForResult(intent, FILE_CHOOSER_REQUEST);
                    return true;
                } catch (Exception e) {
                    fileChooserCallback = null;
                    Toast.makeText(MainActivity.this, "Não foi possível abrir os ficheiros.", Toast.LENGTH_SHORT).show();
                    return false;
                }
            }
        });
        browser.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleUrl(view, request.getUrl());
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleUrl(view, Uri.parse(url));
            }
            @Override public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.evaluateJavascript("(function(){try{Object.defineProperty(navigator,'platform',{get:function(){return 'Win32';}});Object.defineProperty(navigator,'maxTouchPoints',{get:function(){return 0;}});Object.defineProperty(navigator,'vendor',{get:function(){return 'Google Inc.';}});Object.defineProperty(navigator,'webdriver',{get:function(){return false;}});var brands=[{brand:'Chromium',version:'131'},{brand:'Google Chrome',version:'131'},{brand:'Not_A Brand',version:'24'}];var full=[{brand:'Chromium',version:'131.0.0.0'},{brand:'Google Chrome',version:'131.0.0.0'},{brand:'Not_A Brand',version:'24.0.0.0'}];var data={brands:brands,mobile:false,platform:'Windows',getHighEntropyValues:function(){return Promise.resolve({architecture:'x86',bitness:'64',model:'',platform:'Windows',platformVersion:'10.0.0',uaFullVersion:'131.0.0.0',fullVersionList:full});},toJSON:function(){return {brands:brands,mobile:false,platform:'Windows'};}};Object.defineProperty(navigator,'userAgentData',{get:function(){return data;}});}catch(e){}})();", null);
                if (url != null && url.contains("apps.microsoft.com")) {
                    view.evaluateJavascript("(function(){var hideWindowsOnlyAction=function(){document.querySelectorAll('a,button,[role=button]').forEach(function(el){var t=(el.innerText||el.getAttribute('aria-label')||'').trim().toLowerCase();if(t.includes('abrir aplicação da store')||t.includes('abrir aplicação store')||t.includes('open the store app')){el.style.setProperty('display','none','important');}});};hideWindowsOnlyAction();new MutationObserver(hideWindowsOnlyAction).observe(document.documentElement,{childList:true,subtree:true});})();", null);
                }
            }
        });
        browser.setDownloadListener((downloadUrl, userAgent, contentDisposition, mimeType, contentLength) -> {
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(downloadUrl));
                String cookie = CookieManager.getInstance().getCookie(downloadUrl);
                if (cookie != null) request.addRequestHeader("Cookie", cookie);
                if (userAgent != null) request.addRequestHeader("User-Agent", userAgent);
                String fileName = android.webkit.URLUtil.guessFileName(downloadUrl, contentDisposition, mimeType);
                request.setTitle(fileName);
                request.setDescription("A transferir através do VOLTRIX PC");
                request.setMimeType(mimeType);
                request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                request.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, fileName);
                DownloadManager manager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
                manager.enqueue(request);
                Toast.makeText(this, "Transferência iniciada. Consulta as notificações.", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(this, "Não foi possível iniciar esta transferência.", Toast.LENGTH_LONG).show();
            }
        });
        screen.addView(browser, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(screen);
        browser.loadUrl(url);
    }

    private void openSearch(String query) {
        String value = query == null ? "" : query.trim();
        if (value.isEmpty()) {
            Toast.makeText(this, "Escreve uma pesquisa ou endereço.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (value.startsWith("https://") || value.startsWith("http://")) {
            openDesktop(value);
        } else if (value.contains(".") && !value.contains(" ")) {
            openDesktop("https://" + value);
        } else {
            openDesktop("https://www.google.com/search?q=" + Uri.encode(value));
        }
    }

    private void openExternalBrowser() {
        if (browser == null || browser.getUrl() == null) return;
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(browser.getUrl()));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Não foi possível abrir o navegador externo.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean handleUrl(WebView view, Uri uri) {
        String scheme = uri.getScheme();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) return false;
        if ("intent".equalsIgnoreCase(scheme)) {
            try {
                Intent intent = Intent.parseUri(uri.toString(), Intent.URI_INTENT_SCHEME);
                String fallback = intent.getStringExtra("browser_fallback_url");
                if (fallback != null && (fallback.startsWith("https://") || fallback.startsWith("http://"))) {
                    view.loadUrl(fallback);
                } else {
                    Toast.makeText(this, "Esta aplicação pediu uma função externa que o navegador integrado não suporta.", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Não foi possível abrir esta ligação nesta versão.", Toast.LENGTH_LONG).show();
            }
            return true;
        }
        if ("ms-windows-store".equalsIgnoreCase(scheme)) {
            String productId = uri.getQueryParameter("productid");
            if (productId == null || productId.trim().isEmpty()) {
                productId = uri.getQueryParameter("ProductId");
            }
            if (productId != null && !productId.trim().isEmpty()) {
                view.loadUrl("https://apps.microsoft.com/detail/" + Uri.encode(productId.trim()));
            } else {
                view.loadUrl("https://apps.microsoft.com/");
            }
            return true;
        }
        return true;
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == FILE_CHOOSER_REQUEST && fileChooserCallback != null) {
            Uri[] results = null;
            if (resultCode == RESULT_OK && data != null) {
                if (data.getClipData() != null) {
                    int count = data.getClipData().getItemCount();
                    results = new Uri[count];
                    for (int i = 0; i < count; i++) results[i] = data.getClipData().getItemAt(i).getUri();
                } else if (data.getData() != null) {
                    results = new Uri[]{data.getData()};
                }
            }
            fileChooserCallback.onReceiveValue(results);
            fileChooserCallback = null;
        }
    }

    @Override public void onBackPressed() {
        if (browser != null && browser.canGoBack()) browser.goBack();
        else showHome();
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