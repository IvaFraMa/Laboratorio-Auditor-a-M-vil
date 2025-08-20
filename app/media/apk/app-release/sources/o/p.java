package o;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
/* loaded from: classes.dex */
public abstract class p extends u {

    /* renamed from: f  reason: collision with root package name */
    public static boolean f2180f = false;

    /* renamed from: g  reason: collision with root package name */
    public static Method f2181g;

    /* renamed from: h  reason: collision with root package name */
    public static Class f2182h;

    /* renamed from: i  reason: collision with root package name */
    public static Field f2183i;

    /* renamed from: j  reason: collision with root package name */
    public static Field f2184j;
    public final WindowInsets c;

    /* renamed from: d  reason: collision with root package name */
    public k.b f2185d;

    /* renamed from: e  reason: collision with root package name */
    public k.b f2186e;

    public p(v vVar, WindowInsets windowInsets) {
        super(vVar);
        this.f2185d = null;
        this.c = windowInsets;
    }

    private k.b m(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f2180f) {
                n();
            }
            Method method = f2181g;
            if (method != null && f2182h != null && f2183i != null) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2183i.get(f2184j.get(invoke));
                    if (rect == null) {
                        return null;
                    }
                    return k.b.a(rect.left, rect.top, rect.right, rect.bottom);
                } catch (ReflectiveOperationException e6) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private static void n() {
        try {
            f2181g = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f2182h = cls;
            f2183i = cls.getDeclaredField("mVisibleInsets");
            f2184j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f2183i.setAccessible(true);
            f2184j.setAccessible(true);
        } catch (ReflectiveOperationException e6) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
        }
        f2180f = true;
    }

    @Override // o.u
    public void d(View view) {
        k.b m5 = m(view);
        if (m5 == null) {
            m5 = k.b.f1852e;
        }
        o(m5);
    }

    @Override // o.u
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f2186e, ((p) obj).f2186e);
        }
        return false;
    }

    @Override // o.u
    public final k.b g() {
        if (this.f2185d == null) {
            WindowInsets windowInsets = this.c;
            this.f2185d = k.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f2185d;
    }

    @Override // o.u
    public boolean i() {
        return this.c.isRound();
    }

    @Override // o.u
    public void j(k.b[] bVarArr) {
    }

    @Override // o.u
    public void k(v vVar) {
    }

    public void o(k.b bVar) {
        this.f2186e = bVar;
    }
}
