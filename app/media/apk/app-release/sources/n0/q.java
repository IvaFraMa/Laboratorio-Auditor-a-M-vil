package n0;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
/* loaded from: classes.dex */
public final class q implements m0.f, m0.g {

    /* renamed from: b  reason: collision with root package name */
    public final com.google.android.gms.common.internal.a f2083b;
    public final a c;

    /* renamed from: d  reason: collision with root package name */
    public final k f2084d;

    /* renamed from: g  reason: collision with root package name */
    public final int f2087g;

    /* renamed from: h  reason: collision with root package name */
    public final a0 f2088h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2089i;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ e f2092l;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f2082a = new LinkedList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f2085e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f2086f = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f2090j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public l0.a f2091k = null;

    public q(e eVar, m0.e eVar2) {
        this.f2092l = eVar;
        Looper looper = eVar.f2065m.getLooper();
        o0.e a6 = eVar2.a().a();
        z0.o oVar = (z0.o) eVar2.c.f280a;
        t0.a.k(oVar);
        com.google.android.gms.common.internal.a a7 = oVar.a(eVar2.f1959a, looper, a6, eVar2.f1961d, this, this);
        String str = eVar2.f1960b;
        if (str != null) {
            a7.f602r = str;
        }
        this.f2083b = a7;
        this.c = eVar2.f1962e;
        this.f2084d = new k(0);
        this.f2087g = eVar2.f1963f;
        if (a7.e()) {
            this.f2088h = new a0(eVar.f2057e, eVar.f2065m, eVar2.a().a());
        } else {
            this.f2088h = null;
        }
    }

    @Override // n0.i
    public final void a(l0.a aVar) {
        o(aVar, null);
    }

    @Override // n0.d
    public final void b(int i5) {
        Looper myLooper = Looper.myLooper();
        e eVar = this.f2092l;
        if (myLooper == eVar.f2065m.getLooper()) {
            i(i5);
        } else {
            eVar.f2065m.post(new o(i5, 0, this));
        }
    }

    @Override // n0.d
    public final void c() {
        Looper myLooper = Looper.myLooper();
        e eVar = this.f2092l;
        if (myLooper == eVar.f2065m.getLooper()) {
            h();
        } else {
            eVar.f2065m.post(new z(1, this));
        }
    }

    public final void d(l0.a aVar) {
        HashSet hashSet = this.f2085e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            a2.l.u(it.next());
            if (x4.x.m(aVar, l0.a.f1883g)) {
                com.google.android.gms.common.internal.a aVar2 = this.f2083b;
                if (!aVar2.p() || aVar2.f588b == null) {
                    throw new RuntimeException("Failed to connect when checking package");
                }
            }
            throw null;
        }
        hashSet.clear();
    }

    public final void e(Status status) {
        t0.a.g(this.f2092l.f2065m);
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z5) {
        boolean z6;
        t0.a.g(this.f2092l.f2065m);
        boolean z7 = true;
        if (status != null) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (runtimeException != null) {
            z7 = false;
        }
        if (z6 != z7) {
            Iterator it = this.f2082a.iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (!z5 || vVar.f2102a == 2) {
                    if (status != null) {
                        vVar.c(status);
                    } else {
                        vVar.d(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void g() {
        LinkedList linkedList = this.f2082a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            v vVar = (v) arrayList.get(i5);
            if (!this.f2083b.p()) {
                return;
            }
            if (k(vVar)) {
                linkedList.remove(vVar);
            }
        }
    }

    public final void h() {
        e eVar = this.f2092l;
        t0.a.g(eVar.f2065m);
        this.f2091k = null;
        d(l0.a.f1883g);
        if (this.f2089i) {
            w0.e eVar2 = eVar.f2065m;
            a aVar = this.c;
            eVar2.removeMessages(11, aVar);
            eVar.f2065m.removeMessages(9, aVar);
            this.f2089i = false;
        }
        Iterator it = this.f2086f.values().iterator();
        if (!it.hasNext()) {
            g();
            j();
            return;
        }
        a2.l.u(it.next());
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r7) {
        /*
            r6 = this;
            n0.e r0 = r6.f2092l
            w0.e r0 = r0.f2065m
            t0.a.g(r0)
            r0 = 0
            r6.f2091k = r0
            r1 = 1
            r6.f2089i = r1
            n0.k r2 = r6.f2084d
            com.google.android.gms.common.internal.a r3 = r6.f2083b
            java.lang.String r3 = r3.f587a
            r2.getClass()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "The connection to Google Play services was lost"
            r4.<init>(r5)
            if (r7 != r1) goto L25
            java.lang.String r7 = " due to service disconnection."
        L21:
            r4.append(r7)
            goto L2b
        L25:
            r5 = 3
            if (r7 != r5) goto L2b
            java.lang.String r7 = " due to dead object exception."
            goto L21
        L2b:
            if (r3 == 0) goto L35
            java.lang.String r7 = " Last reason for disconnect: "
            r4.append(r7)
            r4.append(r3)
        L35:
            com.google.android.gms.common.api.Status r7 = new com.google.android.gms.common.api.Status
            java.lang.String r3 = r4.toString()
            r4 = 20
            r7.<init>(r4, r3, r0, r0)
            r2.c(r1, r7)
            n0.e r7 = r6.f2092l
            w0.e r7 = r7.f2065m
            r1 = 9
            n0.a r2 = r6.c
            android.os.Message r1 = android.os.Message.obtain(r7, r1, r2)
            n0.e r2 = r6.f2092l
            r2.getClass()
            r2 = 5000(0x1388, double:2.4703E-320)
            r7.sendMessageDelayed(r1, r2)
            n0.e r7 = r6.f2092l
            w0.e r7 = r7.f2065m
            r1 = 11
            n0.a r2 = r6.c
            android.os.Message r1 = android.os.Message.obtain(r7, r1, r2)
            n0.e r2 = r6.f2092l
            r2.getClass()
            r2 = 120000(0x1d4c0, double:5.9288E-319)
            r7.sendMessageDelayed(r1, r2)
            n0.e r7 = r6.f2092l
            f.e r7 = r7.f2059g
            java.lang.Object r7 = r7.f1222b
            android.util.SparseIntArray r7 = (android.util.SparseIntArray) r7
            r7.clear()
            java.util.HashMap r7 = r6.f2086f
            java.util.Collection r7 = r7.values()
            java.util.Iterator r7 = r7.iterator()
            boolean r1 = r7.hasNext()
            if (r1 != 0) goto L8c
            return
        L8c:
            java.lang.Object r7 = r7.next()
            a2.l.u(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.q.i(int):void");
    }

    public final void j() {
        e eVar = this.f2092l;
        w0.e eVar2 = eVar.f2065m;
        a aVar = this.c;
        eVar2.removeMessages(12, aVar);
        w0.e eVar3 = eVar.f2065m;
        eVar3.sendMessageDelayed(eVar3.obtainMessage(12, aVar), eVar.f2054a);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [g.l, java.lang.Object] */
    public final boolean k(v vVar) {
        l0.c cVar;
        l0.c[] cVarArr;
        if (!(vVar instanceof v)) {
            com.google.android.gms.common.internal.a aVar = this.f2083b;
            vVar.f(this.f2084d, aVar.e());
            try {
                vVar.e(this);
            } catch (DeadObjectException unused) {
                b(1);
                aVar.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        l0.c[] b6 = vVar.b(this);
        if (b6 != null && b6.length != 0) {
            o0.c0 c0Var = this.f2083b.f605u;
            if (c0Var == null) {
                cVarArr = null;
            } else {
                cVarArr = c0Var.f2199d;
            }
            if (cVarArr == null) {
                cVarArr = new l0.c[0];
            }
            int length = cVarArr.length;
            ?? obj = new Object();
            if (length == 0) {
                obj.c = g.d.f1291a;
                obj.f1313d = g.d.f1292b;
            } else {
                obj.a(length);
            }
            obj.f1314e = 0;
            for (l0.c cVar2 : cVarArr) {
                obj.put(cVar2.c, Long.valueOf(cVar2.a()));
            }
            int length2 = b6.length;
            for (int i5 = 0; i5 < length2; i5++) {
                cVar = b6[i5];
                Long l5 = (Long) obj.getOrDefault(cVar.c, null);
                if (l5 == null || l5.longValue() < cVar.a()) {
                    break;
                }
            }
        }
        cVar = null;
        if (cVar == null) {
            com.google.android.gms.common.internal.a aVar2 = this.f2083b;
            vVar.f(this.f2084d, aVar2.e());
            try {
                vVar.e(this);
            } catch (DeadObjectException unused2) {
                b(1);
                aVar2.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f2083b.getClass().getName() + " could not execute call because it requires feature (" + cVar.c + ", " + cVar.a() + ").");
        if (this.f2092l.f2066n && vVar.a(this)) {
            r rVar = new r(this.c, cVar);
            int indexOf = this.f2090j.indexOf(rVar);
            if (indexOf >= 0) {
                r rVar2 = (r) this.f2090j.get(indexOf);
                this.f2092l.f2065m.removeMessages(15, rVar2);
                w0.e eVar = this.f2092l.f2065m;
                Message obtain = Message.obtain(eVar, 15, rVar2);
                this.f2092l.getClass();
                eVar.sendMessageDelayed(obtain, 5000L);
            } else {
                this.f2090j.add(rVar);
                w0.e eVar2 = this.f2092l.f2065m;
                Message obtain2 = Message.obtain(eVar2, 15, rVar);
                this.f2092l.getClass();
                eVar2.sendMessageDelayed(obtain2, 5000L);
                w0.e eVar3 = this.f2092l.f2065m;
                Message obtain3 = Message.obtain(eVar3, 16, rVar);
                this.f2092l.getClass();
                eVar3.sendMessageDelayed(obtain3, 120000L);
                l0.a aVar3 = new l0.a(2, null);
                if (!l(aVar3)) {
                    this.f2092l.b(aVar3, this.f2087g);
                }
            }
            return false;
        }
        vVar.d(new m0.j(cVar));
        return true;
    }

    public final boolean l(l0.a aVar) {
        synchronized (e.f2052q) {
            this.f2092l.getClass();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.common.internal.a, d1.c] */
    public final void m() {
        l0.a aVar;
        e eVar = this.f2092l;
        t0.a.g(eVar.f2065m);
        com.google.android.gms.common.internal.a aVar2 = this.f2083b;
        if (!aVar2.p() && !aVar2.q()) {
            try {
                int J = eVar.f2059g.J(eVar.f2057e, aVar2);
                if (J != 0) {
                    l0.a aVar3 = new l0.a(J, null);
                    String name = aVar2.getClass().getName();
                    String aVar4 = aVar3.toString();
                    Log.w("GoogleApiManager", "The service for " + name + " is not available: " + aVar4);
                    o(aVar3, null);
                    return;
                }
                s sVar = new s(eVar, aVar2, this.c);
                if (aVar2.e()) {
                    a0 a0Var = this.f2088h;
                    t0.a.k(a0Var);
                    d1.c cVar = a0Var.f2040f;
                    if (cVar != null) {
                        cVar.c();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(a0Var));
                    o0.e eVar2 = a0Var.f2039e;
                    eVar2.f2215g = valueOf;
                    q0.b bVar = a0Var.c;
                    Context context = a0Var.f2036a;
                    Handler handler = a0Var.f2037b;
                    a0Var.f2040f = bVar.a(context, handler.getLooper(), eVar2, eVar2.f2214f, a0Var, a0Var);
                    a0Var.f2041g = sVar;
                    Set set = a0Var.f2038d;
                    if (set != null && !set.isEmpty()) {
                        a0Var.f2040f.a();
                    } else {
                        handler.post(new z(0, a0Var));
                    }
                }
                try {
                    aVar2.f594i = sVar;
                    aVar2.t(2, null);
                } catch (SecurityException e6) {
                    e = e6;
                    aVar = new l0.a(10);
                    o(aVar, e);
                }
            } catch (IllegalStateException e7) {
                e = e7;
                aVar = new l0.a(10);
            }
        }
    }

    public final void n(v vVar) {
        t0.a.g(this.f2092l.f2065m);
        boolean p = this.f2083b.p();
        LinkedList linkedList = this.f2082a;
        if (p) {
            if (k(vVar)) {
                j();
                return;
            } else {
                linkedList.add(vVar);
                return;
            }
        }
        linkedList.add(vVar);
        l0.a aVar = this.f2091k;
        if (aVar != null && aVar.f1884d != 0 && aVar.f1885e != null) {
            o(aVar, null);
        } else {
            m();
        }
    }

    public final void o(l0.a aVar, RuntimeException runtimeException) {
        d1.c cVar;
        t0.a.g(this.f2092l.f2065m);
        a0 a0Var = this.f2088h;
        if (a0Var != null && (cVar = a0Var.f2040f) != null) {
            cVar.c();
        }
        t0.a.g(this.f2092l.f2065m);
        this.f2091k = null;
        ((SparseIntArray) this.f2092l.f2059g.f1222b).clear();
        d(aVar);
        if ((this.f2083b instanceof q0.d) && aVar.f1884d != 24) {
            e eVar = this.f2092l;
            eVar.f2055b = true;
            w0.e eVar2 = eVar.f2065m;
            eVar2.sendMessageDelayed(eVar2.obtainMessage(19), 300000L);
        }
        if (aVar.f1884d == 4) {
            e(e.p);
        } else if (this.f2082a.isEmpty()) {
            this.f2091k = aVar;
        } else if (runtimeException != null) {
            t0.a.g(this.f2092l.f2065m);
            f(null, runtimeException, false);
        } else if (this.f2092l.f2066n) {
            f(e.c(this.c, aVar), null, true);
            if (!this.f2082a.isEmpty() && !l(aVar) && !this.f2092l.b(aVar, this.f2087g)) {
                if (aVar.f1884d == 18) {
                    this.f2089i = true;
                }
                if (this.f2089i) {
                    w0.e eVar3 = this.f2092l.f2065m;
                    Message obtain = Message.obtain(eVar3, 9, this.c);
                    this.f2092l.getClass();
                    eVar3.sendMessageDelayed(obtain, 5000L);
                    return;
                }
                e(e.c(this.c, aVar));
            }
        } else {
            e(e.c(this.c, aVar));
        }
    }

    public final void p() {
        h[] hVarArr;
        e eVar = this.f2092l;
        t0.a.g(eVar.f2065m);
        Status status = e.f2051o;
        e(status);
        k kVar = this.f2084d;
        kVar.getClass();
        kVar.c(false, status);
        for (h hVar : (h[]) this.f2086f.keySet().toArray(new h[0])) {
            n(new c0(new f1.i()));
        }
        d(new l0.a(4));
        com.google.android.gms.common.internal.a aVar = this.f2083b;
        if (aVar.p()) {
            p pVar = new p(this);
            aVar.getClass();
            eVar.f2065m.post(new z(2, pVar));
        }
    }
}
