package x3;

import java.io.InputStream;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class e0 extends s0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3669e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3670f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f3671g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f3672h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, v3.j1 j1Var) {
        super(0, g0Var.c.f3734f);
        u1.z0 z0Var = f4.a.f1273b;
        this.f3669e = 1;
        this.f3672h = g0Var;
        this.f3670f = z0Var;
        this.f3671g = j1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, v3.j1] */
    @Override // x3.s0
    public final void b() {
        int i5 = this.f3669e;
        Object obj = this.f3672h;
        Object obj2 = this.f3671g;
        Object obj3 = this.f3670f;
        switch (i5) {
            case 0:
                v3.y1 g5 = v3.y1.f3323m.g(String.format("Unable to find compressor by name %s", (String) obj2));
                ?? obj4 = new Object();
                ((h0) obj).getClass();
                ((v3.f) obj3).j(obj4, g5);
                return;
            case 1:
                f4.b.d();
                try {
                    f4.c cVar = ((g0) obj).c.f3731b;
                    f4.b.a();
                    f4.b.b();
                    if (((g0) obj).f3718b == null) {
                        ((g0) obj).f3717a.k((v3.j1) obj2);
                    }
                    f4.b.f1274a.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        f4.b.f1274a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            case 2:
                f4.b.d();
                try {
                    f4.c cVar2 = ((g0) obj).c.f3731b;
                    f4.b.a();
                    f4.b.b();
                    c();
                    f4.b.f1274a.getClass();
                    return;
                } catch (Throwable th3) {
                    try {
                        f4.b.f1274a.getClass();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            case 3:
                ((v3.f) obj3).j(new Object(), (v3.y1) obj2);
                return;
            default:
                ((v3.f) obj3).j(new Object(), (v3.y1) obj2);
                return;
        }
    }

    public final void c() {
        Object obj = this.f3672h;
        g0 g0Var = (g0) obj;
        v3.y1 y1Var = g0Var.f3718b;
        Object obj2 = this.f3671g;
        if (y1Var != null) {
            h6 h6Var = (h6) obj2;
            Logger logger = t1.f4027a;
            while (true) {
                InputStream next = h6Var.next();
                if (next != null) {
                    t1.b(next);
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                try {
                    InputStream next2 = ((h6) obj2).next();
                    if (next2 != null) {
                        ((g0) obj).f3717a.l(((g0) obj).c.f3730a.c(next2));
                        next2.close();
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    h6 h6Var2 = (h6) obj2;
                    Logger logger2 = t1.f4027a;
                    while (true) {
                        InputStream next3 = h6Var2.next();
                        if (next3 != null) {
                            t1.b(next3);
                        } else {
                            v3.y1 g5 = v3.y1.f3316f.f(th).g("Failed to read message.");
                            g0Var.f3718b = g5;
                            g0Var.c.f3738j.f(g5);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, h6 h6Var) {
        super(0, g0Var.c.f3734f);
        u1.z0 z0Var = f4.a.f1273b;
        this.f3669e = 2;
        this.f3672h = g0Var;
        this.f3670f = z0Var;
        this.f3671g = h6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, v3.f fVar, String str) {
        super(0, h0Var.f3734f);
        this.f3669e = 0;
        this.f3672h = h0Var;
        this.f3670f = fVar;
        this.f3671g = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(x0 x0Var, v3.f fVar, v3.y1 y1Var) {
        super(0, x0Var.c);
        this.f3669e = 3;
        this.f3672h = x0Var;
        this.f3670f = fVar;
        this.f3671g = y1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(b3 b3Var, v3.f fVar, v3.y1 y1Var) {
        super(0, b3Var.f3625e);
        this.f3669e = 4;
        this.f3672h = b3Var;
        this.f3670f = fVar;
        this.f3671g = y1Var;
    }
}
