package f0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import d0.g;
import d0.o;
import d0.p;
import d0.s;
import h4.i;
import java.util.ArrayList;
import java.util.List;
import o.l;
import o.m;
import o.n;
import o.v;
/* loaded from: classes.dex */
public abstract class e {
    public static g a(p pVar, FoldingFeature foldingFeature) {
        d0.f fVar;
        d0.d dVar;
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type != 2) {
                return null;
            }
            fVar = d0.f.c;
        } else {
            fVar = d0.f.f839b;
        }
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state != 2) {
                return null;
            }
            dVar = d0.d.c;
        } else {
            dVar = d0.d.f837b;
        }
        Rect bounds = foldingFeature.getBounds();
        i.f(bounds, "oemFeature.bounds");
        a0.b bVar = new a0.b(bounds);
        Rect c = pVar.f858a.c();
        if (bVar.a() == 0 && bVar.b() == 0) {
            return null;
        }
        if (bVar.b() != c.width() && bVar.a() != c.height()) {
            return null;
        }
        if (bVar.b() < c.width() && bVar.a() < c.height()) {
            return null;
        }
        if (bVar.b() == c.width() && bVar.a() == c.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        i.f(bounds2, "oemFeature.bounds");
        return new g(new a0.b(bounds2), fVar, dVar);
    }

    public static o b(Context context, WindowLayoutInfo windowLayoutInfo) {
        o.o lVar;
        p pVar;
        Object systemService;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        WindowMetrics currentWindowMetrics2;
        Rect bounds;
        i.g(context, "context");
        i.g(windowLayoutInfo, "info");
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            s sVar = s.f862b;
            if (i5 >= 30) {
                systemService = context.getSystemService(WindowManager.class);
                WindowManager windowManager = (WindowManager) systemService;
                currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                windowInsets = currentWindowMetrics.getWindowInsets();
                v a6 = v.a(windowInsets, null);
                currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
                bounds = currentWindowMetrics2.getBounds();
                i.f(bounds, "wm.currentWindowMetrics.bounds");
                pVar = new p(bounds, a6);
            } else {
                Context context2 = context;
                while (context2 instanceof ContextWrapper) {
                    boolean z5 = context2 instanceof Activity;
                    if (!z5 && !(context2 instanceof InputMethodService)) {
                        ContextWrapper contextWrapper = (ContextWrapper) context2;
                        if (contextWrapper.getBaseContext() != null) {
                            context2 = contextWrapper.getBaseContext();
                            i.f(context2, "iterator.baseContext");
                        }
                    }
                    if (z5) {
                        pVar = s.a((Activity) context);
                    } else if (context2 instanceof InputMethodService) {
                        Object systemService2 = context.getSystemService("window");
                        i.e(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                        Display defaultDisplay = ((WindowManager) systemService2).getDefaultDisplay();
                        i.f(defaultDisplay, "wm.defaultDisplay");
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        Rect rect = new Rect(0, 0, point.x, point.y);
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 30) {
                            lVar = new n();
                        } else if (i6 >= 29) {
                            lVar = new m();
                        } else {
                            lVar = new l();
                        }
                        v b6 = lVar.b();
                        i.f(b6, "Builder().build()");
                        pVar = new p(rect, b6);
                    } else {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                }
                throw new IllegalArgumentException("Context " + context + " is not a UiContext");
            }
            return c(pVar, windowLayoutInfo);
        } else if (i5 >= 29 && (context instanceof Activity)) {
            s sVar2 = s.f862b;
            return c(s.a((Activity) context), windowLayoutInfo);
        } else {
            throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
        }
    }

    public static o c(p pVar, WindowLayoutInfo windowLayoutInfo) {
        g gVar;
        i.g(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        i.f(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                i.f(foldingFeature, "feature");
                gVar = a(pVar, foldingFeature);
            } else {
                gVar = null;
            }
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        return new o(arrayList);
    }
}
