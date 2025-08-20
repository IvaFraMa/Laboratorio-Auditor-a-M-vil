package a3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Window;
import android.view.WindowInsets;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class y {
    public static void a(Context context, io.flutter.embedding.engine.renderer.k kVar) {
        int captionBar;
        List<Rect> boundingRects;
        Window window;
        Activity y5 = t0.a.y(context);
        WindowInsets windowInsets = null;
        if (y5 != null && (window = y5.getWindow()) != null) {
            windowInsets = window.getDecorView().getRootWindowInsets();
        }
        if (windowInsets != null) {
            captionBar = WindowInsets.Type.captionBar();
            boundingRects = windowInsets.getBoundingRects(captionBar);
        } else {
            boundingRects = Collections.emptyList();
        }
        int i5 = kVar.f1556d;
        for (Rect rect : boundingRects) {
            i5 = Math.max(i5, rect.bottom);
        }
        kVar.f1556d = i5;
    }
}
