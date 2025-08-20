package t3;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
/* loaded from: classes.dex */
public final class j extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2949b;

    public /* synthetic */ j(int i5, Object obj) {
        this.f2948a = i5;
        this.f2949b = obj;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f2948a) {
            case 0:
                webView.loadUrl(webResourceRequest.getUrl().toString());
                return false;
            default:
                ((k) this.f2949b).f2950a.c.loadUrl(webResourceRequest.getUrl().toString());
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f2948a) {
            case 0:
                return super.shouldOverrideUrlLoading(webView, str);
            default:
                ((k) this.f2949b).f2950a.c.loadUrl(str);
                return true;
        }
    }
}
