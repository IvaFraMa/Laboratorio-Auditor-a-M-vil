package h0;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import h4.i;
import o.v;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1376a = new Object();

    public final v a(Context context) {
        Object systemService;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        i.g(context, "context");
        systemService = context.getSystemService(WindowManager.class);
        currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        i.f(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return v.a(windowInsets, null);
    }
}
