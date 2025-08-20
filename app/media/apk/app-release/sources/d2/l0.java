package d2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import z1.j1;
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    public final b0 f944a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f945b = new HashMap();
    public HashMap c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public HashMap f946d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public HashMap f947e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final a2.f f948f;

    public l0(a2.f fVar, b0 b0Var) {
        this.f948f = fVar;
        this.f944a = b0Var;
    }

    public final f0 a(int i5) {
        HashMap hashMap = this.f945b;
        f0 f0Var = (f0) hashMap.get(Integer.valueOf(i5));
        if (f0Var == null) {
            f0 f0Var2 = new f0();
            hashMap.put(Integer.valueOf(i5), f0Var2);
            return f0Var2;
        }
        return f0Var;
    }

    public final boolean b(int i5) {
        return c(i5) != null;
    }

    public final j1 c(int i5) {
        f0 f0Var = (f0) this.f945b.get(Integer.valueOf(i5));
        if (f0Var != null && f0Var.f912a != 0) {
            return null;
        }
        return (j1) this.f944a.f873f.get(Integer.valueOf(i5));
    }

    public final void d(int i5, a2.i iVar, a2.n nVar) {
        if (!b(i5)) {
            return;
        }
        f0 a6 = a(i5);
        boolean f6 = this.f944a.f870b.e(i5).c.f(iVar);
        HashMap hashMap = a6.f913b;
        if (f6) {
            x1.j jVar = x1.j.c;
            a6.c = true;
            hashMap.put(iVar, jVar);
        } else {
            a6.c = true;
            hashMap.remove(iVar);
        }
        Set set = (Set) this.f946d.get(iVar);
        if (set == null) {
            set = new HashSet();
            this.f946d.put(iVar, set);
        }
        set.add(Integer.valueOf(i5));
        if (nVar != null) {
            this.c.put(iVar, nVar);
        }
    }

    public final void e(int i5) {
        boolean z5;
        HashMap hashMap = this.f945b;
        if (hashMap.get(Integer.valueOf(i5)) != null && ((f0) hashMap.get(Integer.valueOf(i5))).f912a == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Should only reset active targets", z5, new Object[0]);
        hashMap.put(Integer.valueOf(i5), new f0());
        Iterator it = this.f944a.f870b.e(i5).iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                d(i5, (a2.i) fVar.next(), null);
            } else {
                return;
            }
        }
    }
}
