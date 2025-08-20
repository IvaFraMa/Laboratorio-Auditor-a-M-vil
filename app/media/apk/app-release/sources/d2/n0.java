package d2;

import com.google.protobuf.f2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m2.k2;
import m2.l2;
import m2.n2;
import m2.o2;
/* loaded from: classes.dex */
public final class n0 extends c {

    /* renamed from: w  reason: collision with root package name */
    public static final com.google.protobuf.m f960w = com.google.protobuf.n.f712d;

    /* renamed from: t  reason: collision with root package name */
    public final x f961t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f962u;

    /* renamed from: v  reason: collision with root package name */
    public com.google.protobuf.n f963v;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n0(d2.r r10, e2.g r11, d2.x r12, d2.z r13) {
        /*
            r9 = this;
            v3.n1 r0 = m2.d0.f1976d
            if (r0 != 0) goto L42
            java.lang.Class<m2.d0> r1 = m2.d0.class
            monitor-enter(r1)
            v3.n1 r0 = m2.d0.f1976d     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L41
            v3.k1 r0 = v3.n1.b()     // Catch: java.lang.Throwable -> L3f
            v3.m1 r2 = v3.m1.f3227e     // Catch: java.lang.Throwable -> L3f
            r0.c = r2     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "google.firestore.v1.Firestore"
            java.lang.String r3 = "Write"
            java.lang.String r2 = v3.n1.a(r2, r3)     // Catch: java.lang.Throwable -> L3f
            r0.f3222d = r2     // Catch: java.lang.Throwable -> L3f
            r2 = 1
            r0.f3223e = r2     // Catch: java.lang.Throwable -> L3f
            m2.n2 r2 = m2.n2.y()     // Catch: java.lang.Throwable -> L3f
            com.google.protobuf.x r3 = c4.c.f518a     // Catch: java.lang.Throwable -> L3f
            c4.b r3 = new c4.b     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3f
            r0.f3220a = r3     // Catch: java.lang.Throwable -> L3f
            m2.o2 r2 = m2.o2.x()     // Catch: java.lang.Throwable -> L3f
            c4.b r3 = new c4.b     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3f
            r0.f3221b = r3     // Catch: java.lang.Throwable -> L3f
            v3.n1 r0 = r0.a()     // Catch: java.lang.Throwable -> L3f
            m2.d0.f1976d = r0     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r10 = move-exception
            goto L44
        L41:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
        L42:
            r4 = r0
            goto L46
        L44:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
            throw r10
        L46:
            e2.f r6 = e2.f.f1067f
            e2.f r7 = e2.f.f1066e
            r2 = r9
            r3 = r10
            r5 = r11
            r8 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10 = 0
            r9.f962u = r10
            com.google.protobuf.m r10 = d2.n0.f960w
            r9.f963v = r10
            r9.f961t = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.n0.<init>(d2.r, e2.g, d2.x, d2.z):void");
    }

    @Override // d2.c
    public final void e(Object obj) {
        this.f963v = ((o2) obj).y();
        this.f962u = true;
        b0 b0Var = ((z) this.f896m).f999a;
        n0 n0Var = b0Var.f877j;
        com.google.protobuf.n nVar = n0Var.f963v;
        z1.r rVar = b0Var.c;
        rVar.getClass();
        rVar.f4534a.o("Set stream token", new q.b(rVar, 18, nVar));
        Iterator it = b0Var.f879l.iterator();
        while (it.hasNext()) {
            n0Var.j(((b2.i) it.next()).f413d);
        }
    }

    @Override // d2.c
    public final void f(Object obj) {
        boolean z5;
        o2 o2Var = (o2) obj;
        this.f963v = o2Var.y();
        this.f895l.f1094f = 0L;
        f2 w5 = o2Var.w();
        this.f961t.getClass();
        a2.q f6 = x.f(w5);
        int A = o2Var.A();
        ArrayList arrayList = new ArrayList(A);
        for (int i5 = 0; i5 < A; i5++) {
            arrayList.add(x.d(o2Var.z(i5), f6));
        }
        b0 b0Var = ((z) this.f896m).f999a;
        b2.i iVar = (b2.i) b0Var.f879l.poll();
        com.google.protobuf.n nVar = b0Var.f877j.f963v;
        if (iVar.f413d.size() == arrayList.size()) {
            z5 = true;
        } else {
            z5 = false;
        }
        List list = iVar.f413d;
        z3.d.x("Mutations sent %d must equal results received %d", z5, Integer.valueOf(list.size()), Integer.valueOf(arrayList.size()));
        r1.d dVar = a2.h.f37a;
        for (int i6 = 0; i6 < list.size(); i6++) {
            dVar = dVar.l(((b2.h) list.get(i6)).f409a, ((b2.j) arrayList.get(i6)).f414a);
        }
        b0Var.f870b.c(new o0.d(iVar, f6, arrayList, nVar, dVar, 2));
        b0Var.c();
    }

    @Override // d2.c
    public final void g() {
        this.f962u = false;
        super.g();
    }

    @Override // d2.c
    public final void h() {
        if (this.f962u) {
            j(Collections.emptyList());
        }
    }

    public final void j(List list) {
        z3.d.x("Writing mutations requires an opened stream", c(), new Object[0]);
        z3.d.x("Handshake must be complete before writing mutations", this.f962u, new Object[0]);
        l2 z5 = n2.z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k2 i5 = this.f961t.i((b2.h) it.next());
            z5.d();
            n2.x((n2) z5.f671d, i5);
        }
        com.google.protobuf.n nVar = this.f963v;
        z5.d();
        n2.w((n2) z5.f671d, nVar);
        i((n2) z5.b());
    }
}
