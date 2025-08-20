package f1;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class m implements n {

    /* renamed from: b  reason: collision with root package name */
    public final Executor f1248b;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1249d;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1247a = 0;
    public final Object c = new Object();

    public m(o oVar, c cVar) {
        this.f1248b = oVar;
        this.f1249d = cVar;
    }

    private final void b(h hVar) {
        if (hVar.k()) {
            synchronized (this.c) {
                try {
                    if (((c) this.f1249d) == null) {
                        return;
                    }
                    this.f1248b.execute(new q.i(3, this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void c(h hVar) {
        synchronized (this.c) {
            try {
                if (((d) this.f1249d) == null) {
                    return;
                }
                this.f1248b.execute(new q.o(this, 6, hVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d(h hVar) {
        if (hVar.m() || hVar.k()) {
            return;
        }
        synchronized (this.c) {
            try {
                if (((e) this.f1249d) == null) {
                    return;
                }
                this.f1248b.execute(new q.o(this, 7, hVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f1.n
    public final void a(h hVar) {
        switch (this.f1247a) {
            case 0:
                b(hVar);
                return;
            case 1:
                c(hVar);
                return;
            case 2:
                d(hVar);
                return;
            default:
                if (hVar.m()) {
                    synchronized (this.c) {
                        try {
                            if (((f) this.f1249d) != null) {
                                this.f1248b.execute(new q.o(this, 8, hVar));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
        }
    }

    public m(Executor executor, d dVar) {
        this.f1248b = executor;
        this.f1249d = dVar;
    }

    public m(Executor executor, e eVar) {
        this.f1248b = executor;
        this.f1249d = eVar;
    }

    public m(Executor executor, f fVar) {
        this.f1248b = executor;
        this.f1249d = fVar;
    }
}
