package x4;

import java.util.concurrent.CancellationException;
/* loaded from: classes.dex */
public final class j extends r0 implements i {

    /* renamed from: g  reason: collision with root package name */
    public final k f4194g;

    public j(x0 x0Var) {
        this.f4194g = x0Var;
    }

    @Override // x4.i
    public final boolean e(Throwable th) {
        x0 n5 = n();
        if (th instanceof CancellationException) {
            return true;
        }
        if (n5.o(th) && n5.y()) {
            return true;
        }
        return false;
    }

    @Override // p4.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return g4.i.f1357a;
    }

    @Override // x4.t0
    public final void o(Throwable th) {
        ((x0) this.f4194g).o(n());
    }
}
