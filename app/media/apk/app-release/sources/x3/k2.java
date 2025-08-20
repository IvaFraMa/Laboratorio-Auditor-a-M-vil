package x3;

import java.text.MessageFormat;
import java.util.logging.Level;
/* loaded from: classes.dex */
public final class k2 extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public v3.n0 f3814d;

    @Override // v3.f
    public final void h(int i5, String str) {
        v3.n0 n0Var = this.f3814d;
        Level u5 = a0.u(i5);
        if (c0.c.isLoggable(u5)) {
            c0.a(n0Var, u5, str);
        }
    }

    @Override // v3.f
    public final void i(int i5, String str, Object... objArr) {
        v3.n0 n0Var = this.f3814d;
        Level u5 = a0.u(i5);
        if (c0.c.isLoggable(u5)) {
            c0.a(n0Var, u5, MessageFormat.format(str, objArr));
        }
    }
}
