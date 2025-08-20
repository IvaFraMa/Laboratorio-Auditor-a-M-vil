package d0;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import o.v;
/* loaded from: classes.dex */
public final class s implements r {

    /* renamed from: b  reason: collision with root package name */
    public static final s f862b = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, d0.s] */
    static {
        new ArrayList(new h4.f(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128}, true));
    }

    public static p a(Activity activity) {
        Rect rect;
        int i5;
        boolean isInMultiWindowMode;
        o.o lVar;
        v b6;
        Object systemService;
        WindowMetrics currentWindowMetrics;
        h4.i.g(activity, "activity");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            systemService = activity.getSystemService(WindowManager.class);
            currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
            rect = currentWindowMetrics.getBounds();
            h4.i.f(rect, "wm.currentWindowMetrics.bounds");
        } else {
            int i7 = 0;
            if (i6 >= 29) {
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
                    h4.i.e(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                    rect = new Rect((Rect) invoke);
                } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e6) {
                    Log.w("s", e6);
                    rect = b(activity);
                }
            } else if (i6 >= 28) {
                rect = b(activity);
            } else if (i6 >= 24) {
                rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                isInMultiWindowMode = activity.isInMultiWindowMode();
                if (!isInMultiWindowMode) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    if (identifier > 0) {
                        i7 = resources.getDimensionPixelSize(identifier);
                    }
                    int i8 = rect.bottom + i7;
                    if (i8 == point.y) {
                        rect.bottom = i8;
                    } else {
                        int i9 = rect.right + i7;
                        if (i9 == point.x) {
                            rect.right = i9;
                        }
                    }
                }
            } else {
                Display defaultDisplay2 = activity.getWindowManager().getDefaultDisplay();
                h4.i.f(defaultDisplay2, "defaultDisplay");
                Point point2 = new Point();
                defaultDisplay2.getRealSize(point2);
                Rect rect2 = new Rect();
                int i10 = point2.x;
                if (i10 != 0 && (i5 = point2.y) != 0) {
                    rect2.right = i10;
                    rect2.bottom = i5;
                } else {
                    defaultDisplay2.getRectSize(rect2);
                }
                rect = rect2;
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            if (i11 >= 30) {
                b6 = h0.a.f1376a.a(activity);
            } else {
                throw new Exception("Incompatible SDK version");
            }
        } else {
            if (i11 >= 30) {
                lVar = new o.n();
            } else if (i11 >= 29) {
                lVar = new o.m();
            } else {
                lVar = new o.l();
            }
            b6 = lVar.b();
            h4.i.f(b6, "{\n            WindowInse…ilder().build()\n        }");
        }
        return new p(new a0.b(rect), b6);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Rect b(android.app.Activity r10) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.s.b(android.app.Activity):android.graphics.Rect");
    }
}
