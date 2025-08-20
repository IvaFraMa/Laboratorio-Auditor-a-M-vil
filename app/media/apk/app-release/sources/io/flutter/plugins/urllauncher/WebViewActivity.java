package io.flutter.plugins.urllauncher;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import j.c;
import j.e;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import t3.i;
import t3.j;
import t3.k;
/* loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f1717e = 0;
    public WebView c;

    /* renamed from: a  reason: collision with root package name */
    public final i f1718a = new i(this);

    /* renamed from: b  reason: collision with root package name */
    public final j f1719b = new j(0, this);

    /* renamed from: d  reason: collision with root package name */
    public final IntentFilter f1720d = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> map;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.c = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra("enableJavaScript", false);
        boolean booleanExtra2 = intent.getBooleanExtra("enableDomStorage", false);
        Bundle bundleExtra = intent.getBundleExtra("com.android.browser.headers");
        if (bundleExtra == null) {
            map = Collections.emptyMap();
        } else {
            HashMap hashMap = new HashMap();
            for (String str : bundleExtra.keySet()) {
                hashMap.put(str, bundleExtra.getString(str));
            }
            map = hashMap;
        }
        this.c.loadUrl(stringExtra, map);
        this.c.getSettings().setJavaScriptEnabled(booleanExtra);
        this.c.getSettings().setDomStorageEnabled(booleanExtra2);
        this.c.setWebViewClient(this.f1719b);
        this.c.getSettings().setSupportMultipleWindows(true);
        this.c.setWebChromeClient(new k(this));
        BroadcastReceiver broadcastReceiver = this.f1718a;
        IntentFilter intentFilter = this.f1720d;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            e.a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else if (i5 >= 26) {
            c.a(this, broadcastReceiver, intentFilter, null, null, 2);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f1718a);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (i5 == 4 && this.c.canGoBack()) {
            this.c.goBack();
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }
}
