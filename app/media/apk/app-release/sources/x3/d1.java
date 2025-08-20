package x3;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class d1 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    public final k0 f3650a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f3651b;
    public List c = new ArrayList();

    public d1(k0 k0Var) {
        this.f3650a = k0Var;
    }

    @Override // x3.i6
    public final void a(h6 h6Var) {
        if (this.f3651b) {
            this.f3650a.a(h6Var);
        } else {
            e(new y1(this, 15, h6Var));
        }
    }

    @Override // x3.i6
    public final void b() {
        if (this.f3651b) {
            this.f3650a.b();
        } else {
            e(new v0(2, this));
        }
    }

    @Override // x3.k0
    public final void c(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        e(new a(this, y1Var, j0Var, j1Var, 1));
    }

    @Override // x3.k0
    public final void d(v3.j1 j1Var) {
        e(new y1(this, 16, j1Var));
    }

    public final void e(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f3651b) {
                    runnable.run();
                } else {
                    this.c.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        List<Runnable> list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.c.isEmpty()) {
                        this.c = null;
                        this.f3651b = true;
                        return;
                    }
                    list = this.c;
                    this.c = arrayList;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
            list.clear();
            arrayList = list;
        }
    }
}
