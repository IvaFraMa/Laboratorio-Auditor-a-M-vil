package x3;

import java.text.MessageFormat;
import java.util.logging.Level;
/* loaded from: classes.dex */
public final class a0 extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final c0 f3567d;

    /* renamed from: e  reason: collision with root package name */
    public final j6 f3568e;

    public a0(c0 c0Var, j6 j6Var) {
        this.f3567d = c0Var;
        m2.d0.j(j6Var, "time");
        this.f3568e = j6Var;
    }

    public static Level u(int i5) {
        if (i5 != 0) {
            int i6 = i5 - 1;
            return i6 != 1 ? (i6 == 2 || i6 == 3) ? Level.FINE : Level.FINEST : Level.FINER;
        }
        throw null;
    }

    @Override // v3.f
    public final void h(int i5, String str) {
        v3.i0 i0Var;
        c0 c0Var = this.f3567d;
        v3.n0 n0Var = c0Var.f3637b;
        Level u5 = u(i5);
        if (c0.c.isLoggable(u5)) {
            c0.a(n0Var, u5, str);
        }
        if (t(i5) && i5 != 1) {
            if (i5 != 0) {
                int i6 = i5 - 1;
                if (i6 != 2) {
                    if (i6 != 3) {
                        i0Var = v3.i0.c;
                    } else {
                        i0Var = v3.i0.f3203e;
                    }
                } else {
                    i0Var = v3.i0.f3202d;
                }
                v3.i0 i0Var2 = i0Var;
                Long valueOf = Long.valueOf(((r4) this.f3568e).a());
                m2.d0.j(str, "description");
                m2.d0.j(valueOf, "timestampNanos");
                new v3.j0(str, i0Var2, valueOf.longValue(), null, null);
                synchronized (c0Var.f3636a) {
                    c0Var.getClass();
                }
                return;
            }
            throw null;
        }
    }

    @Override // v3.f
    public final void i(int i5, String str, Object... objArr) {
        h(i5, (t(i5) || c0.c.isLoggable(u(i5))) ? MessageFormat.format(str, objArr) : null);
    }

    public final boolean t(int i5) {
        if (i5 != 1) {
            c0 c0Var = this.f3567d;
            synchronized (c0Var.f3636a) {
                c0Var.getClass();
            }
        }
        return false;
    }
}
