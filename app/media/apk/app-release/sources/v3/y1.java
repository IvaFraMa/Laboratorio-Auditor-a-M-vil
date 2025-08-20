package v3;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: d  reason: collision with root package name */
    public static final List f3314d;

    /* renamed from: e  reason: collision with root package name */
    public static final y1 f3315e;

    /* renamed from: f  reason: collision with root package name */
    public static final y1 f3316f;

    /* renamed from: g  reason: collision with root package name */
    public static final y1 f3317g;

    /* renamed from: h  reason: collision with root package name */
    public static final y1 f3318h;

    /* renamed from: i  reason: collision with root package name */
    public static final y1 f3319i;

    /* renamed from: j  reason: collision with root package name */
    public static final y1 f3320j;

    /* renamed from: k  reason: collision with root package name */
    public static final y1 f3321k;

    /* renamed from: l  reason: collision with root package name */
    public static final y1 f3322l;

    /* renamed from: m  reason: collision with root package name */
    public static final y1 f3323m;

    /* renamed from: n  reason: collision with root package name */
    public static final y1 f3324n;

    /* renamed from: o  reason: collision with root package name */
    public static final h1 f3325o;
    public static final h1 p;

    /* renamed from: a  reason: collision with root package name */
    public final v1 f3326a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3327b;
    public final Throwable c;

    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object, v3.i1] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Object, v3.i1] */
    static {
        v1[] values;
        y1 y1Var;
        TreeMap treeMap = new TreeMap();
        for (v1 v1Var : v1.values()) {
            if (((y1) treeMap.put(Integer.valueOf(v1Var.c), new y1(v1Var, null, null))) != null) {
                throw new IllegalStateException("Code value duplication between " + y1Var.f3326a.name() + " & " + v1Var.name());
            }
        }
        f3314d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f3315e = v1.f3282e.a();
        f3316f = v1.f3283f.a();
        f3317g = v1.f3284g.a();
        v1.f3285h.a();
        f3318h = v1.f3286i.a();
        v1.f3287j.a();
        v1.f3288k.a();
        f3319i = v1.f3289l.a();
        f3320j = v1.f3297u.a();
        f3321k = v1.f3290m.a();
        f3322l = v1.f3291n.a();
        v1.f3292o.a();
        v1.p.a();
        v1.f3293q.a();
        f3323m = v1.f3294r.a();
        f3324n = v1.f3295s.a();
        v1.f3296t.a();
        f3325o = new h1("grpc-status", false, new Object());
        p = new h1("grpc-message", false, new Object());
    }

    public y1(v1 v1Var, String str, Throwable th) {
        m2.d0.j(v1Var, "code");
        this.f3326a = v1Var;
        this.f3327b = str;
        this.c = th;
    }

    public static String b(y1 y1Var) {
        String str = y1Var.f3327b;
        v1 v1Var = y1Var.f3326a;
        if (str == null) {
            return v1Var.toString();
        }
        return v1Var + ": " + y1Var.f3327b;
    }

    public static y1 c(int i5) {
        if (i5 >= 0) {
            List list = f3314d;
            if (i5 < list.size()) {
                return (y1) list.get(i5);
            }
        }
        return f3317g.g("Unknown code " + i5);
    }

    public static y1 d(Throwable th) {
        m2.d0.j(th, "t");
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof z1) {
                return ((z1) th2).c;
            }
            if (th2 instanceof a2) {
                return ((a2) th2).c;
            }
        }
        return f3317g.f(th);
    }

    public final y1 a(String str) {
        if (str == null) {
            return this;
        }
        Throwable th = this.c;
        v1 v1Var = this.f3326a;
        String str2 = this.f3327b;
        if (str2 == null) {
            return new y1(v1Var, str, th);
        }
        return new y1(v1Var, str2 + "\n" + str, th);
    }

    public final boolean e() {
        return v1.f3282e == this.f3326a;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final y1 f(Throwable th) {
        return x4.x.n(this.c, th) ? this : new y1(this.f3326a, this.f3327b, th);
    }

    public final y1 g(String str) {
        return x4.x.n(this.f3327b, str) ? this : new y1(this.f3326a, str, this.c);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3326a.name(), "code");
        C.b(this.f3327b, "description");
        Throwable th = this.c;
        String str = th;
        if (th != null) {
            Object obj = g1.k.f1351a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            str = stringWriter.toString();
        }
        C.b(str, "cause");
        return C.toString();
    }
}
