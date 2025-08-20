package o;

import android.view.View;
import android.view.WindowInsets;
/* loaded from: classes.dex */
public abstract class h {
    public static v a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        v a6 = v.a(rootWindowInsets, null);
        u uVar = a6.f2191a;
        uVar.k(a6);
        uVar.d(view.getRootView());
        return a6;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i5) {
        view.setScrollIndicators(i5);
    }

    public static void d(View view, int i5, int i6) {
        view.setScrollIndicators(i5, i6);
    }
}
