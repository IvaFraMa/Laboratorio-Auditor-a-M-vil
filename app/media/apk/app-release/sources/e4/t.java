package e4;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import m2.d0;
import v3.g0;
import v3.r0;
import v3.v0;
import v3.w0;
import v3.y1;
/* loaded from: classes.dex */
public final class t extends c {

    /* renamed from: d  reason: collision with root package name */
    public final v3.f f1160d;

    /* renamed from: e  reason: collision with root package name */
    public l f1161e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1162f;

    /* renamed from: g  reason: collision with root package name */
    public v3.u f1163g;

    /* renamed from: h  reason: collision with root package name */
    public v0 f1164h;

    /* renamed from: i  reason: collision with root package name */
    public final v3.f f1165i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ v f1166j;

    public t(v vVar, r0 r0Var, g0 g0Var) {
        this.f1166j = vVar;
        v0 v0Var = (v0) r0Var.a();
        if (v0Var != null) {
            this.f1164h = v0Var;
            g gVar = new g(this, v0Var, 1);
            v3.c cVar = v3.c.f3155b;
            Object[][] objArr = (Object[][]) Array.newInstance(Object.class, 0, 2);
            List list = r0Var.f3258b;
            d0.d("addrs is empty", !list.isEmpty());
            List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
            v3.c cVar2 = r0Var.c;
            d0.j(cVar2, "attrs");
            Object[][] objArr2 = r0Var.f3259d;
            Object[][] objArr3 = (Object[][]) Array.newInstance(Object.class, objArr2.length, 2);
            System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
            j3.m mVar = w0.c;
            int i5 = 0;
            while (true) {
                if (i5 < objArr3.length) {
                    if (mVar.equals(objArr3[i5][0])) {
                        break;
                    }
                    i5++;
                } else {
                    i5 = -1;
                    break;
                }
            }
            if (i5 == -1) {
                Object[][] objArr4 = (Object[][]) Array.newInstance(Object.class, objArr3.length + 1, 2);
                System.arraycopy(objArr3, 0, objArr4, 0, objArr3.length);
                i5 = objArr4.length - 1;
                objArr3 = objArr4;
            }
            Object[] objArr5 = new Object[2];
            objArr5[0] = mVar;
            objArr5[1] = gVar;
            objArr3[i5] = objArr5;
            r0Var = new r0(unmodifiableList, cVar2, objArr3, 0);
        }
        this.f1160d = g0Var.j(r0Var);
        this.f1165i = this.f1160d.e();
    }

    @Override // v3.f
    public final v3.c d() {
        l lVar = this.f1161e;
        v3.f fVar = this.f1160d;
        if (lVar != null) {
            v3.c d6 = fVar.d();
            d6.getClass();
            v3.b bVar = v.f1167n;
            l lVar2 = this.f1161e;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(bVar, lVar2);
            for (Map.Entry entry : d6.f3156a.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put((v3.b) entry.getKey(), entry.getValue());
                }
            }
            return new v3.c(identityHashMap);
        }
        return fVar.d();
    }

    @Override // e4.c, v3.f
    public final void p() {
        l lVar = this.f1161e;
        if (lVar != null) {
            this.f1161e = null;
            lVar.f1145f.remove(this);
        }
        super.p();
    }

    @Override // v3.f
    public final void r(v0 v0Var) {
        if (this.f1164h != null) {
            t().r(v0Var);
            return;
        }
        this.f1164h = v0Var;
        t().r(new g(this, v0Var, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
        if (r1.f1168f.containsKey(r0) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
        if (r1.f1168f.containsKey(r0) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b0, code lost:
        ((e4.l) r1.f1168f.get(r0)).a(r5);
     */
    @Override // e4.c, v3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.util.List r6) {
        /*
            r5 = this;
            java.util.List r0 = r5.c()
            boolean r0 = e4.v.g(r0)
            e4.v r1 = r5.f1166j
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L41
            boolean r0 = e4.v.g(r6)
            if (r0 == 0) goto L41
            e4.m r0 = r1.f1168f
            e4.l r4 = r5.f1161e
            boolean r0 = r0.containsValue(r4)
            if (r0 == 0) goto L2a
            e4.l r0 = r5.f1161e
            r0.getClass()
            r5.f1161e = r2
            java.util.HashSet r0 = r0.f1145f
            r0.remove(r5)
        L2a:
            java.lang.Object r0 = r6.get(r3)
            v3.c0 r0 = (v3.c0) r0
            java.util.List r0 = r0.f3158a
            java.lang.Object r0 = r0.get(r3)
            java.net.SocketAddress r0 = (java.net.SocketAddress) r0
            e4.m r2 = r1.f1168f
            boolean r2 = r2.containsKey(r0)
            if (r2 == 0) goto Lbb
            goto Lb0
        L41:
            java.util.List r0 = r5.c()
            boolean r0 = e4.v.g(r0)
            if (r0 == 0) goto L8a
            boolean r0 = e4.v.g(r6)
            if (r0 != 0) goto L8a
            e4.m r0 = r1.f1168f
            v3.c0 r4 = r5.b()
            java.util.List r4 = r4.f3158a
            java.lang.Object r4 = r4.get(r3)
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto Lbb
            e4.m r0 = r1.f1168f
            v3.c0 r1 = r5.b()
            java.util.List r1 = r1.f3158a
            java.lang.Object r1 = r1.get(r3)
            java.lang.Object r0 = r0.get(r1)
            e4.l r0 = (e4.l) r0
            r0.getClass()
            r5.f1161e = r2
            java.util.HashSet r1 = r0.f1145f
            r1.remove(r5)
            s3.h1 r1 = r0.f1142b
            r1.k()
            s3.h1 r0 = r0.c
            r0.k()
            goto Lbb
        L8a:
            java.util.List r0 = r5.c()
            boolean r0 = e4.v.g(r0)
            if (r0 != 0) goto Lbb
            boolean r0 = e4.v.g(r6)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r6.get(r3)
            v3.c0 r0 = (v3.c0) r0
            java.util.List r0 = r0.f3158a
            java.lang.Object r0 = r0.get(r3)
            java.net.SocketAddress r0 = (java.net.SocketAddress) r0
            e4.m r2 = r1.f1168f
            boolean r2 = r2.containsKey(r0)
            if (r2 == 0) goto Lbb
        Lb0:
            e4.m r1 = r1.f1168f
            java.lang.Object r0 = r1.get(r0)
            e4.l r0 = (e4.l) r0
            r0.a(r5)
        Lbb:
            v3.f r0 = r5.f1160d
            r0.s(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.t.s(java.util.List):void");
    }

    @Override // e4.c
    public final v3.f t() {
        return this.f1160d;
    }

    @Override // e4.c
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f1160d.c() + '}';
    }

    public final void u() {
        this.f1162f = true;
        v0 v0Var = this.f1164h;
        y1 y1Var = y1.f3324n;
        d0.d("The error status must not be OK", !y1Var.e());
        v0Var.a(new v3.u(v3.t.f3271e, y1Var));
        this.f1165i.i(2, "Subchannel ejected: {0}", this);
    }
}
