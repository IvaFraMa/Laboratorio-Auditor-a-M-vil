package m2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.InterruptedIOException;
/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile v3.n1 f1974a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile v3.n1 f1975b;
    public static volatile v3.n1 c;

    /* renamed from: d  reason: collision with root package name */
    public static volatile v3.n1 f1976d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile v3.n1 f1977e;

    /* renamed from: f  reason: collision with root package name */
    public static Boolean f1978f;

    /* renamed from: g  reason: collision with root package name */
    public static Boolean f1979g;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f1980h;

    /* renamed from: i  reason: collision with root package name */
    public static Boolean f1981i;

    public static g1.f C(Object obj) {
        return new g1.f(obj.getClass().getSimpleName());
    }

    public static byte D(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static Boolean E(byte b6) {
        if (b6 != 0) {
            if (b6 != 1) {
                return null;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static String a(int i5, int i6, String str) {
        if (i5 < 0) {
            return x4.x.t("%s (%s) must not be negative", str, Integer.valueOf(i5));
        }
        if (i6 >= 0) {
            return x4.x.t("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i5), Integer.valueOf(i6));
        }
        throw new IllegalArgumentException(q.c0.c("negative size: ", i6));
    }

    public static void b(int i5, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(x4.x.t(str, Integer.valueOf(i5)));
        }
    }

    public static void c(Object obj, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(x4.x.t(str, obj));
        }
    }

    public static void d(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void e(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(boolean z5, String str, long j5) {
        if (!z5) {
            throw new IllegalArgumentException(x4.x.t(str, Long.valueOf(j5)));
        }
    }

    public static void g(boolean z5, String str, Object obj, Object obj2) {
        if (!z5) {
            throw new IllegalArgumentException(x4.x.t(str, obj, obj2));
        }
    }

    public static void h(int i5, int i6) {
        String t5;
        if (i5 >= 0 && i5 < i6) {
            return;
        }
        if (i5 >= 0) {
            if (i6 >= 0) {
                t5 = x4.x.t("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i5), Integer.valueOf(i6));
            } else {
                throw new IllegalArgumentException(q.c0.c("negative size: ", i6));
            }
        } else {
            t5 = x4.x.t("%s (%s) must not be negative", "index", Integer.valueOf(i5));
        }
        throw new IndexOutOfBoundsException(t5);
    }

    public static void i(String str, int i5) {
        if (i5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i5);
    }

    public static void j(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void k(int i5, int i6) {
        if (i5 >= 0 && i5 <= i6) {
            return;
        }
        throw new IndexOutOfBoundsException(a(i5, i6, "index"));
    }

    public static void l(int i5, int i6, int i7) {
        String a6;
        if (i5 >= 0 && i6 >= i5 && i6 <= i7) {
            return;
        }
        if (i5 >= 0 && i5 <= i7) {
            if (i6 >= 0 && i6 <= i7) {
                a6 = x4.x.t("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i5));
            } else {
                a6 = a(i6, i7, "end index");
            }
        } else {
            a6 = a(i5, i7, "start index");
        }
        throw new IndexOutOfBoundsException(a6);
    }

    public static void m(Object obj, String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(x4.x.t(str, obj));
        }
    }

    public static void n(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static int o(double d6, double d7) {
        if (d6 < d7) {
            return -1;
        }
        int i5 = (d6 > d7 ? 1 : (d6 == d7 ? 0 : -1));
        if (i5 > 0) {
            return 1;
        }
        if (i5 == 0) {
            return 0;
        }
        if (Double.isNaN(d7)) {
            return !Double.isNaN(d6) ? 1 : 0;
        }
        return -1;
    }

    public static v3.n1 p() {
        v3.n1 n1Var = c;
        if (n1Var == null) {
            synchronized (d0.class) {
                try {
                    n1Var = c;
                    if (n1Var == null) {
                        v3.k1 b6 = v3.n1.b();
                        b6.c = v3.m1.f3226d;
                        b6.f3222d = v3.n1.a("google.firestore.v1.Firestore", "RunAggregationQuery");
                        b6.f3223e = true;
                        o0 x5 = o0.x();
                        com.google.protobuf.x xVar = c4.c.f518a;
                        b6.f3220a = new c4.b(x5);
                        b6.f3221b = new c4.b(p0.w());
                        n1Var = b6.a();
                        c = n1Var;
                    }
                } finally {
                }
            }
        }
        return n1Var;
    }

    public static boolean u(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f1978f == null) {
            f1978f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (!f1978f.booleanValue() || Build.VERSION.SDK_INT >= 24) {
            if (f1979g == null) {
                f1979g = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            }
            if (f1979g.booleanValue()) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 26 || i5 >= 30) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public void A(v3.y1 y1Var) {
    }

    public void B() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
    }

    public void q(int i5) {
    }

    public void r(int i5, long j5) {
    }

    public void s(long j5) {
    }

    public void t(long j5) {
    }

    public abstract v3.w0 v(v3.g0 g0Var);

    public void w(int i5) {
    }

    public void x(int i5, long j5, long j6) {
    }

    public void y(long j5) {
    }

    public void z(long j5) {
    }
}
