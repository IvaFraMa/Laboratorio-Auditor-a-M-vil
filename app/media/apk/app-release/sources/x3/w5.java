package x3;
/* loaded from: classes.dex */
public final class w5 extends n {
    @Override // x3.n
    public final boolean t(x5 x5Var) {
        synchronized (x5Var) {
            try {
                if (x5Var.f4120e == 0) {
                    x5Var.f4120e = -1;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.n
    public final void u(x5 x5Var) {
        synchronized (x5Var) {
            x5Var.f4120e = 0;
        }
    }
}
