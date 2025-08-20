package o;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public final class l extends o {
    public static Field c = null;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f2174d = false;

    /* renamed from: e  reason: collision with root package name */
    public static Constructor f2175e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f2176f = false;

    /* renamed from: a  reason: collision with root package name */
    public WindowInsets f2177a = e();

    /* renamed from: b  reason: collision with root package name */
    public k.b f2178b;

    private static WindowInsets e() {
        if (!f2174d) {
            try {
                c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
            }
            f2174d = true;
        }
        Field field = c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
            }
        }
        if (!f2176f) {
            try {
                f2175e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
            }
            f2176f = true;
        }
        Constructor constructor = f2175e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
            }
        }
        return null;
    }

    @Override // o.o
    public v b() {
        a();
        v a6 = v.a(this.f2177a, null);
        u uVar = a6.f2191a;
        uVar.j(null);
        uVar.l(this.f2178b);
        return a6;
    }

    @Override // o.o
    public void c(k.b bVar) {
        this.f2178b = bVar;
    }

    @Override // o.o
    public void d(k.b bVar) {
        WindowInsets windowInsets = this.f2177a;
        if (windowInsets != null) {
            this.f2177a = windowInsets.replaceSystemWindowInsets(bVar.f1853a, bVar.f1854b, bVar.c, bVar.f1855d);
        }
    }
}
