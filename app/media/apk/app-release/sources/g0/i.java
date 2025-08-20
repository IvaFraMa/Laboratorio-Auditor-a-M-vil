package g0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import u1.t0;
import x1.a0;
/* loaded from: classes.dex */
public final /* synthetic */ class i implements n.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f1323a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1324b;

    public /* synthetic */ i(ByteArrayInputStream byteArrayInputStream, t0 t0Var) {
        this.f1323a = byteArrayInputStream;
        this.f1324b = t0Var;
    }

    @Override // n.a
    public final void accept(Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.d();
        a0Var.f3388d.a(new q.c(a0Var, new w1.f(a0Var.f3389e, (InputStream) this.f1323a), (t0) this.f1324b, 4));
    }
}
