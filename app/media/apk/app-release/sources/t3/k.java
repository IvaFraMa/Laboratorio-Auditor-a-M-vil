package t3;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.flutter.plugins.urllauncher.WebViewActivity;
/* loaded from: classes.dex */
public final class k extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebViewActivity f2950a;

    public k(WebViewActivity webViewActivity) {
        this.f2950a = webViewActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z5, boolean z6, Message message) {
        j jVar = new j(1, this);
        WebView webView2 = new WebView(this.f2950a.c.getContext());
        webView2.setWebViewClient(jVar);
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
