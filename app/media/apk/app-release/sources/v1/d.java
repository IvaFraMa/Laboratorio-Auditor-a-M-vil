package v1;

import a2.l;
import b2.i;
import e2.q;
import f1.h;
import f1.p;
import x4.x;
import z1.g0;
import z1.j;
import z1.r;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements f1.a, q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3137a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3138b;

    public /* synthetic */ d(int i5, r rVar) {
        this.f3138b = rVar;
        this.f3137a = i5;
    }

    @Override // e2.q
    public final Object b() {
        boolean z5;
        r rVar = (r) this.f3138b;
        g0 g0Var = rVar.c;
        int i5 = this.f3137a;
        i l5 = g0Var.l(i5);
        if (l5 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Attempt to reject nonexistent batch!", z5, new Object[0]);
        rVar.c.d(l5);
        rVar.c.c();
        rVar.f4536d.g(i5);
        j jVar = rVar.f4538f;
        jVar.g(jVar.f4487a.w(l5.b()));
        return rVar.f4538f.b(l5.b());
    }

    @Override // f1.a
    public final Object e(h hVar) {
        p p;
        e eVar = (e) this.f3138b;
        int i5 = this.f3137a;
        synchronized (eVar) {
            try {
                if (i5 != eVar.f3139d) {
                    z3.d.p(1, "FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);
                    p = eVar.n();
                } else if (!hVar.m()) {
                    p = x.p(hVar.i());
                } else {
                    l.u(hVar.j());
                    throw null;
                }
            } finally {
            }
        }
        return p;
    }
}
