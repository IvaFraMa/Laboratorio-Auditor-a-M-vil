package z1;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class r implements w1.a {

    /* renamed from: n  reason: collision with root package name */
    public static final long f4532n = TimeUnit.MINUTES.toSeconds(5);

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ int f4533o = 0;

    /* renamed from: a  reason: collision with root package name */
    public final v0.g f4534a;

    /* renamed from: b  reason: collision with root package name */
    public h f4535b;
    public g0 c;

    /* renamed from: d  reason: collision with root package name */
    public b f4536d;

    /* renamed from: e  reason: collision with root package name */
    public final m0 f4537e;

    /* renamed from: f  reason: collision with root package name */
    public j f4538f;

    /* renamed from: g  reason: collision with root package name */
    public final j0 f4539g;

    /* renamed from: h  reason: collision with root package name */
    public final f.e f4540h;

    /* renamed from: i  reason: collision with root package name */
    public final i1 f4541i;

    /* renamed from: j  reason: collision with root package name */
    public final a f4542j;

    /* renamed from: k  reason: collision with root package name */
    public final SparseArray f4543k;

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f4544l;

    /* renamed from: m  reason: collision with root package name */
    public final x1.p0 f4545m;

    public r(v0.g gVar, j0 j0Var, v1.f fVar) {
        z3.d.x("LocalStore was passed an unstarted persistence implementation", gVar.m(), new Object[0]);
        this.f4534a = gVar;
        this.f4539g = j0Var;
        gVar.f();
        i1 l5 = gVar.l();
        this.f4541i = l5;
        this.f4542j = gVar.d();
        x1.p0 p0Var = new x1.p0(0, l5.j(), 0);
        p0Var.f3504a += 2;
        this.f4545m = p0Var;
        this.f4537e = gVar.k();
        f.e eVar = new f.e(17);
        this.f4540h = eVar;
        this.f4543k = new SparseArray();
        this.f4544l = new HashMap();
        gVar.j().y(eVar);
        d(fVar);
    }

    public static boolean f(j1 j1Var, j1 j1Var2, d2.e0 e0Var) {
        if (j1Var.f4498g.isEmpty()) {
            return true;
        }
        long j5 = j1Var2.f4496e.c.c - j1Var.f4496e.c.c;
        long j6 = f4532n;
        if (j5 >= j6 || j1Var2.f4497f.c.c - j1Var.f4497f.c.c >= j6) {
            return true;
        }
        if (e0Var == null) {
            return false;
        }
        if (e0Var.f909e.c.size() + e0Var.f908d.c.size() + e0Var.c.c.size() > 0) {
            return true;
        }
        return false;
    }

    public final j1 a(x1.o0 o0Var) {
        int i5;
        j1 i6 = this.f4541i.i(o0Var);
        if (i6 != null) {
            i5 = i6.f4494b;
        } else {
            q qVar = new q(0);
            this.f4534a.o("Allocate target", new q.c(this, qVar, o0Var, 7));
            i5 = qVar.f4529b;
            i6 = (j1) qVar.c;
        }
        SparseArray sparseArray = this.f4543k;
        if (sparseArray.get(i5) == null) {
            sparseArray.put(i5, i6);
            this.f4544l.put(o0Var, Integer.valueOf(i5));
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f.e b(x1.i0 r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.r.b(x1.i0, boolean):f.e");
    }

    public final boolean c(w1.e eVar) {
        return ((Boolean) this.f4534a.n("Has newer bundle", new p1.r(this, 5, eVar))).booleanValue();
    }

    public final void d(v1.f fVar) {
        v0.g gVar = this.f4534a;
        h g5 = gVar.g(fVar);
        this.f4535b = g5;
        this.c = gVar.h(fVar, g5);
        b e6 = gVar.e(fVar);
        this.f4536d = e6;
        g0 g0Var = this.c;
        h hVar = this.f4535b;
        m0 m0Var = this.f4537e;
        this.f4538f = new j(m0Var, g0Var, e6, hVar);
        m0Var.d(hVar);
        j jVar = this.f4538f;
        h hVar2 = this.f4535b;
        j0 j0Var = this.f4539g;
        j0Var.f4490a = jVar;
        j0Var.f4491b = hVar2;
        j0Var.c = true;
    }

    public final f.e e(Map map) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Set keySet = map.keySet();
        m0 m0Var = this.f4537e;
        HashMap w5 = m0Var.w(keySet);
        for (Map.Entry entry : map.entrySet()) {
            a2.i iVar = (a2.i) entry.getKey();
            a2.n nVar = (a2.n) entry.getValue();
            a2.n nVar2 = (a2.n) w5.get(iVar);
            if (nVar.d() != nVar2.d()) {
                hashSet.add(iVar);
            }
            if (nVar.e() && nVar.f46d.equals(a2.q.f52d)) {
                arrayList.add(nVar.f45b);
            } else if ((!q.c0.b(nVar2.c, 1)) && nVar.f46d.compareTo(nVar2.f46d) <= 0 && (nVar.f46d.compareTo(nVar2.f46d) != 0 || (!nVar2.c() && !q.c0.b(nVar2.f49g, 2)))) {
                z3.d.p(1, "LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", iVar, nVar2.f46d, nVar.f46d);
            } else {
                z3.d.x("Cannot add a document when the remote version is zero", !a2.q.f52d.equals(nVar.f47e), new Object[0]);
                m0Var.s(nVar, nVar.f47e);
            }
            hashMap.put(iVar, nVar);
        }
        m0Var.b(arrayList);
        return new f.e(hashMap, hashSet);
    }
}
