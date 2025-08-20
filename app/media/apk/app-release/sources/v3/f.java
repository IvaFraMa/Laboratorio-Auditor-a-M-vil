package v3;

import java.util.List;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final b f3189a = new b("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");

    /* renamed from: b  reason: collision with root package name */
    public static final b f3190b = new b("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");
    public static final b c = new b("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    public abstract void a(x3.k kVar, Executor executor, g0 g0Var);

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
        if (r0.size() == 1) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v3.c0 b() {
        /*
            r4 = this;
            java.util.List r0 = r4.c()
            r1 = 0
            if (r0 == 0) goto Lf
            int r2 = r0.size()
            r3 = 1
            if (r2 != r3) goto Lf
            goto L10
        Lf:
            r3 = 0
        L10:
            java.lang.String r2 = "%s does not have exactly one group"
            m2.d0.m(r0, r2, r3)
            java.lang.Object r0 = r0.get(r1)
            v3.c0 r0 = (v3.c0) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.f.b():v3.c0");
    }

    public abstract List c();

    public abstract c d();

    public abstract f e();

    public abstract Object f();

    public abstract String g();

    public abstract void h(int i5, String str);

    public abstract void i(int i5, String str, Object... objArr);

    public abstract void j(j1 j1Var, y1 y1Var);

    public void k(j1 j1Var) {
    }

    public abstract void l(Object obj);

    public void m() {
    }

    public abstract void n();

    public abstract void o();

    public abstract void p();

    public abstract void q(g0 g0Var);

    public abstract void r(v0 v0Var);

    public abstract void s(List list);
}
