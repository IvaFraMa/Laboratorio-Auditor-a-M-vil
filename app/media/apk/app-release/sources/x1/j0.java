package x1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public final i0 f3452a;

    /* renamed from: b  reason: collision with root package name */
    public final l f3453b;
    public final u1.r c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3454d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f3455e = 1;

    /* renamed from: f  reason: collision with root package name */
    public w0 f3456f;

    public j0(i0 i0Var, l lVar, e eVar) {
        this.f3452a = i0Var;
        this.c = eVar;
        this.f3453b = lVar;
    }

    public final boolean a() {
        l lVar = this.f3453b;
        if (lVar != null) {
            return true ^ lVar.f3463d.equals(u1.q0.f3084d);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
        if (r3 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
        if (r0.f3462b == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(x1.w0 r15) {
        /*
            r14 = this;
            java.util.List r0 = r15.f3552d
            boolean r0 = r0.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            boolean r0 = r15.f3555g
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            java.lang.String r3 = "We got a new snapshot with no changes?"
            java.lang.Object[] r4 = new java.lang.Object[r2]
            z3.d.x(r3, r0, r4)
            x1.l r0 = r14.f3453b
            boolean r3 = r0.f3461a
            if (r3 != 0) goto L56
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r3 = r15.f3552d
            java.util.Iterator r3 = r3.iterator()
        L2a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L40
            java.lang.Object r4 = r3.next()
            x1.k r4 = (x1.k) r4
            x1.j r5 = r4.f3457a
            x1.j r6 = x1.j.f3450f
            if (r5 == r6) goto L2a
            r8.add(r4)
            goto L2a
        L40:
            x1.w0 r3 = new x1.w0
            x1.i0 r5 = r15.f3550a
            a2.k r6 = r15.f3551b
            a2.k r7 = r15.c
            boolean r9 = r15.f3553e
            r1.g r10 = r15.f3554f
            boolean r11 = r15.f3555g
            r12 = 1
            boolean r13 = r15.f3557i
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r15 = r3
        L56:
            boolean r3 = r14.f3454d
            if (r3 != 0) goto L66
            int r0 = r14.f3455e
            boolean r0 = r14.d(r15, r0)
            if (r0 == 0) goto L9b
            r14.c(r15)
            goto L9c
        L66:
            java.util.List r3 = r15.f3552d
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L6f
            goto L94
        L6f:
            x1.w0 r3 = r14.f3456f
            if (r3 == 0) goto L89
            r1.g r3 = r3.f3554f
            r1.d r3 = r3.c
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r1
            r1.g r4 = r15.f3554f
            r1.d r4 = r4.c
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ r1
            if (r3 == r4) goto L89
            r3 = 1
            goto L8a
        L89:
            r3 = 0
        L8a:
            boolean r4 = r15.f3555g
            if (r4 != 0) goto L90
            if (r3 == 0) goto L9b
        L90:
            boolean r0 = r0.f3462b
            if (r0 == 0) goto L9b
        L94:
            u1.r r0 = r14.c
            r2 = 0
            r0.a(r15, r2)
            goto L9c
        L9b:
            r1 = 0
        L9c:
            r14.f3456f = r15
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.j0.b(x1.w0):boolean");
    }

    public final void c(w0 w0Var) {
        z3.d.x("Trying to raise initial event for second time", !this.f3454d, new Object[0]);
        i0 i0Var = w0Var.f3550a;
        r1.g gVar = w0Var.f3554f;
        boolean z5 = w0Var.f3553e;
        boolean z6 = w0Var.f3556h;
        boolean z7 = w0Var.f3557i;
        ArrayList arrayList = new ArrayList();
        a2.k kVar = w0Var.f3551b;
        Iterator it = kVar.f42d.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                arrayList.add(new k(j.f3448d, (a2.g) fVar.next()));
            } else {
                w0 w0Var2 = new w0(i0Var, kVar, new a2.k(a2.h.f37a, new r1.g(Collections.emptyList(), new a2.j(0, i0Var.a()))), arrayList, z5, gVar, true, z6, z7);
                this.f3454d = true;
                this.c.a(w0Var2, null);
                return;
            }
        }
    }

    public final boolean d(w0 w0Var, int i5) {
        z3.d.x("Determining whether to raise first event but already had first event.", !this.f3454d, new Object[0]);
        if (!w0Var.f3553e || !a()) {
            return true;
        }
        boolean z5 = !q.c0.b(i5, 3);
        if (this.f3453b.c && z5) {
            z3.d.x("Waiting for sync, but snapshot is not from cache", w0Var.f3553e, new Object[0]);
            return false;
        } else if (!w0Var.f3551b.c.isEmpty() || w0Var.f3557i || q.c0.b(i5, 3)) {
            return true;
        } else {
            return false;
        }
    }
}
