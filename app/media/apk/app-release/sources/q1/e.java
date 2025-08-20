package q1;

import com.google.firebase.firestore.FirebaseFirestore;
import e2.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import o.a0;
import o3.c0;
import o3.v;
import p1.r;
import u1.i0;
import u1.i1;
import u1.j0;
import u1.l1;
import u1.m1;
import u1.o;
import x1.n0;
import x1.q0;
import x1.s0;
import x4.x;
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2529a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2530b;
    public final /* synthetic */ Object c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2531d;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i5) {
        this.f2529a = i5;
        this.f2530b = obj;
        this.c = obj2;
        this.f2531d = obj3;
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [x1.r0, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        i1 i1Var;
        int i5 = this.f2529a;
        Object obj = this.f2531d;
        Object obj2 = this.c;
        Object obj3 = this.f2530b;
        switch (i5) {
            case 0:
                g gVar = (g) obj3;
                gVar.getClass();
                return gVar.c.submit(new q.b((Callable) obj2, 10, (a0) obj));
            case 1:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj3;
                p3.e eVar = (p3.e) obj2;
                firebaseFirestore.getClass();
                l1 l1Var = new l1((q0) obj, firebaseFirestore);
                p3.f fVar = eVar.f2446a;
                r rVar = fVar.f2448a;
                ((o3.g) rVar.f2415b).f2330d.put((String) rVar.c, l1Var);
                HashMap hashMap = new HashMap();
                FirebaseFirestore firebaseFirestore2 = fVar.f2449b;
                l1.h hVar = firebaseFirestore2.f639g;
                hVar.a();
                hashMap.put("appName", hVar.f1917b);
                fVar.f2454h.post(new n3.e(eVar.f2447b, 4, hashMap));
                try {
                    if (!fVar.f2451e.tryAcquire(fVar.c.longValue(), TimeUnit.MILLISECONDS)) {
                        return new o3.h(new j0("timed out", i0.f3035h));
                    }
                    if (fVar.f2453g.isEmpty()) {
                        return new o3.h();
                    }
                    if (fVar.f2452f == 2) {
                        return new o3.h();
                    }
                    for (c0 c0Var : fVar.f2453g) {
                        o d6 = firebaseFirestore2.d(c0Var.f2314b);
                        int d7 = q.c0.d(c0Var.f2313a);
                        q0 q0Var = l1Var.f3060a;
                        FirebaseFirestore firebaseFirestore3 = l1Var.f3061b;
                        a2.i iVar = d6.f3075a;
                        if (d7 != 1) {
                            if (d7 != 2) {
                                if (d7 == 3) {
                                    firebaseFirestore3.j(d6);
                                    List singletonList = Collections.singletonList(new b2.h(iVar, q0Var.a(iVar)));
                                    z3.d.x("A transaction object cannot be used after its update callback has been invoked.", !q0Var.f3509d, new Object[0]);
                                    q0Var.c.addAll(singletonList);
                                    q0Var.f3511f.add(iVar);
                                }
                            } else {
                                v vVar = c0Var.f2315d;
                                Objects.requireNonNull(vVar);
                                Boolean bool = vVar.f2360a;
                                if (bool != null && bool.booleanValue()) {
                                    i1Var = i1.f3043d;
                                } else {
                                    List list = vVar.f2361b;
                                    if (list != null) {
                                        i1Var = i1.a(x.v(list));
                                    } else {
                                        i1Var = null;
                                    }
                                }
                                Map map = c0Var.c;
                                Objects.requireNonNull(map);
                                if (i1Var == null) {
                                    l1Var.c(d6, map, i1.c);
                                } else {
                                    l1Var.c(d6, map, i1Var);
                                }
                            }
                        } else {
                            Map map2 = c0Var.c;
                            Objects.requireNonNull(map2);
                            s0 t5 = firebaseFirestore3.f640h.t(map2);
                            firebaseFirestore3.j(d6);
                            q0Var.getClass();
                            try {
                                List singletonList2 = Collections.singletonList(t5.a(iVar, q0Var.b(iVar)));
                                z3.d.x("A transaction object cannot be used after its update callback has been invoked.", !q0Var.f3509d, new Object[0]);
                                q0Var.c.addAll(singletonList2);
                            } catch (j0 e6) {
                                q0Var.f3510e = e6;
                            }
                            q0Var.f3511f.add(iVar);
                        }
                    }
                    return new o3.h();
                } catch (InterruptedException unused) {
                    return new o3.h(new j0("interrupted", i0.f3035h));
                }
            default:
                x1.a0 a0Var = (x1.a0) obj3;
                n0 n0Var = a0Var.f3393i;
                e2.g gVar2 = a0Var.f3388d;
                n0Var.getClass();
                ?? obj4 = new Object();
                obj4.f3521f = new f1.i();
                obj4.f3518b = gVar2;
                obj4.c = n0Var.f3472b;
                obj4.f3519d = (e2.o) obj;
                obj4.f3517a = ((m1) obj2).f3065a;
                n nVar = new n(gVar2, e2.f.f1071j, 1000L, 60000L);
                obj4.f3520e = nVar;
                obj4.f3517a--;
                nVar.a(new b.a(6, obj4));
                return ((f1.i) obj4.f3521f).f1234a;
        }
    }
}
