package v1;

import a2.l;
import f1.p;
import h4.i;
import l1.j;
import p1.s;
import x4.x;
/* loaded from: classes.dex */
public final class b extends i {
    public b(g2.b bVar) {
        ((s) bVar).a(new g2.a() { // from class: v1.a
            @Override // g2.a
            public final void g(g2.c cVar) {
                synchronized (b.this) {
                    l.u(cVar.get());
                }
            }
        });
    }

    @Override // h4.i
    public final synchronized p n() {
        return x.p(new j("AppCheck is not available"));
    }

    @Override // h4.i
    public final synchronized void o() {
    }

    @Override // h4.i
    public final synchronized void u() {
    }

    @Override // h4.i
    public final synchronized void x(e2.p pVar) {
    }
}
