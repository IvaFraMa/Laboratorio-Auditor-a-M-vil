package x1;

import android.os.Looper;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import m2.j1;
import m2.k1;
import m2.u1;
import m2.x0;
import m2.y0;
import m2.z1;
import u1.d1;
import u1.g1;
import v3.n1;
/* loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3534d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3535e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3536f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f3537g;

    public /* synthetic */ u(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.c = i5;
        this.f3535e = obj;
        this.f3536f = obj2;
        this.f3537g = obj3;
        this.f3534d = obj4;
    }

    /* JADX WARN: Type inference failed for: r8v10, types: [o3.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [o3.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [o3.j, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        f1.h p;
        o0 o0Var;
        boolean z5;
        int i5 = 1;
        switch (this.c) {
            case 0:
                i0 i0Var = (i0) this.f3536f;
                List<u1.d> list = (List) this.f3537g;
                f1.i iVar = (f1.i) this.f3534d;
                d2.b0 b0Var = ((a0) this.f3535e).f3393i.f3472b;
                if (b0Var.f875h) {
                    d2.l lVar = b0Var.f871d;
                    d2.x xVar = lVar.f942a;
                    synchronized (i0Var) {
                        try {
                            if (i0Var.f3440d == null) {
                                i0Var.f3440d = i0Var.j(i0Var.f3438a);
                            }
                            o0Var = i0Var.f3440d;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    z1 j5 = xVar.j(o0Var);
                    HashMap hashMap = new HashMap();
                    lVar.f942a.getClass();
                    x0 x5 = y0.x();
                    u1 z6 = j5.z();
                    x5.d();
                    y0.v((y0) x5.f671d, z6);
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    for (u1.d dVar : list) {
                        if (!hashSet.contains(dVar.c)) {
                            String str = dVar.c;
                            hashSet.add(str);
                            StringBuilder sb = new StringBuilder("aggregate_");
                            int i6 = i5 + 1;
                            sb.append(i5);
                            String sb2 = sb.toString();
                            hashMap.put(sb2, str);
                            m2.s0 z7 = m2.w0.z();
                            j1 y5 = k1.y();
                            String a6 = dVar.a();
                            y5.d();
                            k1.v((k1) y5.f671d, a6);
                            k1 k1Var = (k1) y5.b();
                            if (dVar instanceof u1.b) {
                                m2.t0 w5 = m2.t0.w();
                                z7.d();
                                m2.w0.v((m2.w0) z7.f671d, w5);
                            } else if (dVar instanceof u1.c) {
                                m2.u0 w6 = m2.v0.w();
                                w6.d();
                                m2.v0.v((m2.v0) w6.f671d, k1Var);
                                z7.d();
                                m2.w0.w((m2.w0) z7.f671d, (m2.v0) w6.b());
                            } else if (dVar instanceof u1.a) {
                                m2.q0 w7 = m2.r0.w();
                                w7.d();
                                m2.r0.v((m2.r0) w7.f671d, k1Var);
                                z7.d();
                                m2.w0.x((m2.w0) z7.f671d, (m2.r0) w7.b());
                            } else {
                                throw new RuntimeException("Unsupported aggregation");
                            }
                            z7.d();
                            m2.w0.y((m2.w0) z7.f671d, sb2);
                            arrayList.add((m2.w0) z7.b());
                            i5 = i6;
                        }
                    }
                    x5.d();
                    y0.w((y0) x5.f671d, arrayList);
                    m2.n0 y6 = m2.o0.y();
                    String y7 = j5.y();
                    y6.d();
                    m2.o0.v((m2.o0) y6.f671d, y7);
                    y6.d();
                    m2.o0.w((m2.o0) y6.f671d, (y0) x5.b());
                    d2.r rVar = lVar.c;
                    n1 p5 = m2.d0.p();
                    rVar.getClass();
                    f1.i iVar2 = new f1.i();
                    rVar.f978d.a(p5).c(rVar.f976a.f1075a, new z1.m(rVar, iVar2, (m2.o0) y6.b(), 5));
                    p = iVar2.f1234a.f(lVar.f943b.f1075a, new p1.r(lVar, 8, hashMap));
                } else {
                    p = x4.x.p(new u1.j0("Failed to get result from server.", u1.i0.f3040m));
                }
                f1.p pVar = (f1.p) p;
                pVar.e(f1.j.f1235a, new y(iVar));
                pVar.n(new y(iVar));
                return;
            case 1:
                n3.c cVar = (n3.c) this.f3535e;
                n3.l lVar2 = (n3.l) this.f3536f;
                String str2 = (String) this.f3537g;
                f1.i iVar3 = (f1.i) this.f3534d;
                HashMap hashMap2 = n3.c.c;
                cVar.getClass();
                try {
                    String str3 = lVar2.f2142a;
                    t0.a.i("ApiKey must be set.", str3);
                    String str4 = lVar2.f2143b;
                    t0.a.i("ApplicationId must be set.", str4);
                    String str5 = lVar2.f2146f;
                    String str6 = lVar2.c;
                    String str7 = lVar2.f2144d;
                    l1.l lVar3 = new l1.l(str4, str3, str5, lVar2.f2149i, str6, lVar2.f2147g, str7);
                    try {
                        Looper.prepare();
                    } catch (Exception unused) {
                    }
                    String str8 = lVar2.f2145e;
                    if (str8 != null) {
                        n3.c.c.put(str2, str8);
                    }
                    l1.h i7 = l1.h.i(cVar.f2130a, lVar3, str2);
                    f1.i iVar4 = new f1.i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar, i7, iVar4, 10));
                    iVar3.b((n3.m) x4.x.a(iVar4.f1234a));
                    return;
                } catch (Exception e6) {
                    iVar3.a(e6);
                    return;
                }
            case 2:
                o3.r rVar2 = (o3.r) this.f3535e;
                String str9 = (String) this.f3536f;
                o3.d0 d0Var = (o3.d0) this.f3537g;
                o3.y yVar = (o3.y) this.f3534d;
                try {
                    FirebaseFirestore i8 = o3.g.i(rVar2);
                    d1 d1Var = (d1) x4.x.a(((f1.h) i8.f643k.F(new u1.f0(str9, 0))).g(new p1.a(1, i8)));
                    if (d1Var == null) {
                        ((n3.g) d0Var).e(new NullPointerException("Named query has not been found. Please check it has been loaded properly via loadBundle()."));
                    } else {
                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(d1Var.c(x4.x.y(yVar.f2368a))), x4.x.x(yVar.f2369b)));
                    }
                    return;
                } catch (Exception e7) {
                    t0.a.O(d0Var, e7);
                    return;
                }
            default:
                u1.e eVar = (u1.e) this.f3535e;
                o3.k kVar = (o3.k) this.f3536f;
                List<o3.i> list2 = (List) this.f3537g;
                o3.d0 d0Var2 = (o3.d0) this.f3534d;
                HashMap hashMap3 = o3.g.f2326h;
                try {
                    if (kVar.ordinal() == 0) {
                        u1.f fVar = (u1.f) x4.x.a(eVar.a());
                        ArrayList arrayList2 = new ArrayList();
                        for (o3.i iVar5 : list2) {
                            int ordinal = iVar5.f2335a.ordinal();
                            Double d6 = null;
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        o3.l lVar4 = o3.l.f2341f;
                                        Number number = (Number) fVar.c(new u1.d(u1.t.a(iVar5.f2336b), "average"));
                                        if (number != null) {
                                            d6 = Double.valueOf(number.doubleValue());
                                        }
                                        String str10 = iVar5.f2336b;
                                        ?? obj = new Object();
                                        obj.a(lVar4);
                                        obj.f2338b = str10;
                                        obj.c = d6;
                                        z5 = obj;
                                    }
                                } else {
                                    o3.l lVar5 = o3.l.f2340e;
                                    Object b6 = fVar.b(new u1.d(u1.t.a(iVar5.f2336b), "sum"));
                                    Objects.requireNonNull(b6);
                                    Double valueOf = Double.valueOf(((Number) b6).doubleValue());
                                    String str11 = iVar5.f2336b;
                                    ?? obj2 = new Object();
                                    obj2.a(lVar5);
                                    obj2.f2338b = str11;
                                    obj2.c = valueOf;
                                    z5 = obj2;
                                }
                            } else {
                                o3.l lVar6 = o3.l.f2339d;
                                Double valueOf2 = Double.valueOf(fVar.a());
                                ?? obj3 = new Object();
                                obj3.a(lVar6);
                                obj3.f2338b = null;
                                obj3.c = valueOf2;
                                z5 = obj3;
                            }
                            arrayList2.add(z5);
                        }
                        ((n3.g) d0Var2).a(arrayList2);
                        return;
                    }
                    throw new IllegalArgumentException("Unknown AggregateSource value: " + kVar);
                } catch (Exception e8) {
                    t0.a.O(d0Var2, e8);
                    return;
                }
        }
    }
}
