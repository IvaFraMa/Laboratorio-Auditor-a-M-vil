package x3;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class w0 extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final v3.f f4083d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f4084e;

    /* renamed from: f  reason: collision with root package name */
    public List f4085f = new ArrayList();

    public w0(v3.f fVar) {
        this.f4083d = fVar;
    }

    @Override // v3.f
    public final void j(v3.j1 j1Var, v3.y1 y1Var) {
        t(new n0.e0(this, y1Var, j1Var, 4));
    }

    @Override // v3.f
    public final void k(v3.j1 j1Var) {
        if (this.f4084e) {
            this.f4083d.k(j1Var);
        } else {
            t(new y1(this, 6, j1Var));
        }
    }

    @Override // v3.f
    public final void l(Object obj) {
        if (this.f4084e) {
            this.f4083d.l(obj);
        } else {
            t(new y1(this, 7, obj));
        }
    }

    @Override // v3.f
    public final void m() {
        if (this.f4084e) {
            this.f4083d.m();
        } else {
            t(new v0(1, this));
        }
    }

    public final void t(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f4084e) {
                    runnable.run();
                } else {
                    this.f4085f.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
