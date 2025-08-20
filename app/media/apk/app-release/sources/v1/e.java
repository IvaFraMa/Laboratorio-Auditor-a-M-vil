package v1;

import a2.l;
import e2.p;
import h4.i;
import l1.j;
import p1.s;
import x4.x;
/* loaded from: classes.dex */
public final class e extends i {
    public p c;

    /* renamed from: d  reason: collision with root package name */
    public int f3139d;

    public e(g2.b bVar) {
        ((s) bVar).a(new g2.a() { // from class: v1.c
            @Override // g2.a
            public final void g(g2.c cVar) {
                e eVar = e.this;
                synchronized (eVar) {
                    l.u(cVar.get());
                    eVar.I();
                    throw null;
                }
            }
        });
    }

    public final synchronized void H() {
    }

    public final synchronized void I() {
        this.f3139d++;
        p pVar = this.c;
        if (pVar != null) {
            H();
            pVar.a();
        }
    }

    @Override // h4.i
    public final synchronized f1.p n() {
        return x.p(new j("auth is not available"));
    }

    @Override // h4.i
    public final synchronized void o() {
    }

    @Override // h4.i
    public final synchronized void u() {
        this.c = null;
    }

    @Override // h4.i
    public final synchronized void x(p pVar) {
        this.c = pVar;
        H();
        pVar.a();
    }
}
