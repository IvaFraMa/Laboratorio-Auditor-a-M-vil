package x4;
/* loaded from: classes.dex */
public abstract class h0 extends s {

    /* renamed from: e  reason: collision with root package name */
    public long f4189e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4190f;

    /* renamed from: g  reason: collision with root package name */
    public h4.g f4191g;

    public final void Q() {
        long j5 = this.f4189e - 4294967296L;
        this.f4189e = j5;
        if (j5 <= 0 && this.f4190f) {
            shutdown();
        }
    }

    public abstract Thread R();

    public final void S(boolean z5) {
        this.f4189e = (z5 ? 4294967296L : 1L) + this.f4189e;
        if (z5) {
            return;
        }
        this.f4190f = true;
    }

    public final boolean T() {
        Object removeFirst;
        h4.g gVar = this.f4191g;
        if (gVar == null) {
            return false;
        }
        if (gVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = gVar.removeFirst();
        }
        b0 b0Var = (b0) removeFirst;
        if (b0Var == null) {
            return false;
        }
        b0Var.run();
        return true;
    }

    public abstract void shutdown();
}
