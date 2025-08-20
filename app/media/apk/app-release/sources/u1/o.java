package u1;

import android.app.Activity;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import m2.h2;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final a2.i f3075a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3076b;

    public o(a2.i iVar, FirebaseFirestore firebaseFirestore) {
        iVar.getClass();
        this.f3075a = iVar;
        this.f3076b = firebaseFirestore;
    }

    public final r0 a(Executor executor, x1.l lVar, Activity activity, r rVar) {
        return (r0) this.f3076b.f643k.F(new l(new x1.i0(this.f3075a.c, null), lVar, new x1.e(executor, new k(this, 0, rVar)), activity, 0));
    }

    public final f1.h b() {
        f1.p e6;
        List singletonList = Collections.singletonList(new b2.h(this.f3075a, b2.m.c));
        androidx.lifecycle.l0 l0Var = this.f3076b.f643k;
        synchronized (l0Var) {
            l0Var.I();
            e6 = ((x1.a0) l0Var.f281b).e(singletonList);
        }
        return e6.f(e2.m.f1089b, e2.s.f1098a);
    }

    public final f1.h c(int i5) {
        if (i5 == 3) {
            return ((f1.h) this.f3076b.f643k.F(new p1.a(1, this))).f(e2.m.f1089b, new p1.a(0, this));
        }
        f1.i iVar = new f1.i();
        f1.i iVar2 = new f1.i();
        x1.l lVar = new x1.l();
        lVar.f3461a = true;
        lVar.f3462b = true;
        lVar.c = true;
        iVar2.b(a(e2.m.f1089b, lVar, null, new n(iVar, iVar2, i5, 0)));
        return iVar.f1234a;
    }

    public final String d() {
        return this.f3075a.c.c();
    }

    public final f1.h e(Map map, i1 i1Var) {
        x1.s0 r5;
        f1.p e6;
        if (i1Var != null) {
            if (i1Var.f3044a) {
                r5 = this.f3076b.f640h.p(map, i1Var.f3045b);
            } else {
                r5 = this.f3076b.f640h.r(map);
            }
            List singletonList = Collections.singletonList(r5.a(this.f3075a, b2.m.c));
            androidx.lifecycle.l0 l0Var = this.f3076b.f643k;
            synchronized (l0Var) {
                l0Var.I();
                e6 = ((x1.a0) l0Var.f281b).e(singletonList);
            }
            return e6.f(e2.m.f1089b, e2.s.f1098a);
        }
        throw new NullPointerException("Provided options must not be null.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return this.f3075a.equals(oVar.f3075a) && this.f3076b.equals(oVar.f3076b);
        }
        return false;
    }

    public final f1.h f(t tVar, Object obj, Object... objArr) {
        boolean z5;
        f1.p e6;
        boolean z6;
        a2.m mVar;
        o.a0 a0Var = this.f3076b.f640h;
        o.c cVar = e2.s.f1098a;
        if (objArr.length % 2 != 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(tVar);
            arrayList.add(obj);
            Collections.addAll(arrayList, objArr);
            for (int i5 = 0; i5 < arrayList.size(); i5 += 2) {
                Object obj2 = arrayList.get(i5);
                if (!(obj2 instanceof String) && !(obj2 instanceof t)) {
                    throw new IllegalArgumentException("Excepted field name at argument position " + (i5 + 2) + " but got " + obj2 + " in call to update.  The arguments to update should alternate between field names and values");
                }
            }
            a0Var.getClass();
            if (arrayList.size() % 2 == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z3.d.x("Expected fieldAndValues to contain an even number of elements", z5, new Object[0]);
            androidx.lifecycle.l0 l0Var = new androidx.lifecycle.l0(x1.t0.f3530e);
            o0.h0 W = l0Var.W();
            a2.o oVar = new a2.o();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Object next2 = it.next();
                boolean z7 = next instanceof String;
                if (!z7 && !(next instanceof t)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                z3.d.x("Expected argument to be String or FieldPath.", z6, new Object[0]);
                if (z7) {
                    mVar = t.a((String) next).f3089a;
                } else {
                    mVar = ((t) next).f3089a;
                }
                if (next2 instanceof w) {
                    W.a(mVar);
                } else {
                    h2 j5 = a0Var.j(next2, W.d(mVar));
                    if (j5 != null) {
                        W.a(mVar);
                        oVar.g(mVar, j5);
                    }
                }
            }
            List singletonList = Collections.singletonList(new b2.l(this.f3075a, oVar, new b2.f((Set) l0Var.f281b), b2.m.a(true), Collections.unmodifiableList((ArrayList) l0Var.c)));
            androidx.lifecycle.l0 l0Var2 = this.f3076b.f643k;
            synchronized (l0Var2) {
                l0Var2.I();
                e6 = ((x1.a0) l0Var2.f281b).e(singletonList);
            }
            return e6.f(e2.m.f1089b, e2.s.f1098a);
        }
        throw new IllegalArgumentException("Missing value in call to update().  There must be an even number of arguments that alternate between field names and values");
    }

    public final int hashCode() {
        return this.f3076b.hashCode() + (this.f3075a.c.hashCode() * 31);
    }
}
