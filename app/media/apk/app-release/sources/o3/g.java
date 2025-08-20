package o3;

import android.app.Activity;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import m2.a2;
import m2.h2;
import u1.a1;
import u1.c1;
import u1.d1;
import u1.g1;
import u1.k0;
import u1.l0;
import u1.q0;
import u1.y0;
/* loaded from: classes.dex */
public class g implements FlutterFirebasePlugin, g3.a, h3.a, p {

    /* renamed from: h  reason: collision with root package name */
    public static final HashMap f2326h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap f2327i = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public j3.f f2329b;

    /* renamed from: a  reason: collision with root package name */
    public final j3.s f2328a = new j3.s(c.f2312d);
    public final AtomicReference c = new AtomicReference(null);

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f2330d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f2331e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f2332f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f2333g = new HashMap();

    public static void g(FirebaseFirestore firebaseFirestore) {
        HashMap hashMap = f2326h;
        synchronized (hashMap) {
            try {
                if (((b) hashMap.get(firebaseFirestore)) != null) {
                    hashMap.remove(firebaseFirestore);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static b h(FirebaseFirestore firebaseFirestore) {
        b bVar;
        HashMap hashMap = f2326h;
        synchronized (hashMap) {
            bVar = (b) hashMap.get(firebaseFirestore);
        }
        return bVar;
    }

    public static FirebaseFirestore i(r rVar) {
        synchronized (f2326h) {
            try {
                FirebaseFirestore j5 = j(rVar.f2354a, rVar.c);
                if (j5 != null) {
                    return j5;
                }
                FirebaseFirestore e6 = FirebaseFirestore.e(l1.h.e(rVar.f2354a), rVar.c);
                e6.g(k(rVar));
                o(e6, rVar.c);
                return e6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseFirestore j(String str, String str2) {
        HashMap hashMap = f2326h;
        synchronized (hashMap) {
            try {
                for (Map.Entry entry : hashMap.entrySet()) {
                    l1.h hVar = ((b) entry.getValue()).f2308a.f639g;
                    hVar.a();
                    if (hVar.f1917b.equals(str) && ((b) entry.getValue()).f2309b.equals(str2)) {
                        return (FirebaseFirestore) entry.getKey();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, u1.v0, u1.w0] */
    public static l0 k(r rVar) {
        long j5;
        k0 k0Var = new k0();
        x xVar = rVar.f2355b;
        String str = xVar.f2365b;
        if (str != null) {
            k0Var.f3050a = str;
        }
        Boolean bool = xVar.c;
        if (bool != null) {
            k0Var.f3051b = bool.booleanValue();
        }
        Boolean bool2 = rVar.f2355b.f2364a;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                Long l5 = rVar.f2355b.f2366d;
                if (l5 != null && l5.longValue() != -1) {
                    j5 = l5.longValue();
                } else {
                    j5 = 104857600;
                }
                k0Var.b(new a1(j5));
            } else {
                ?? obj = new Object();
                obj.f3100a = new v0.j(10);
                k0Var.b(obj);
            }
        }
        return k0Var.a();
    }

    public static void o(FirebaseFirestore firebaseFirestore, String str) {
        HashMap hashMap = f2326h;
        synchronized (hashMap) {
            try {
                if (((b) hashMap.get(firebaseFirestore)) == null) {
                    hashMap.put(firebaseFirestore, new b(firebaseFirestore, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g3.a
    public final void a(l1.k kVar) {
        this.f2329b = (j3.f) kVar.c;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_firestore", this);
        j3.f fVar = this.f2329b;
        q qVar = q.f2353e;
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.loadBundle", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar5 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar5).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar5).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar5).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar5);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar5).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.namedQueryGet", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.clearPersistence", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.disableNetwork", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.enableNetwork", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.terminate", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.waitForPendingWrites", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setIndexConfiguration", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setLoggingEnabled", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.snapshotsInSyncSetup", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionCreate", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionStoreResult", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionGet", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSet", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceUpdate", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceGet", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceDelete", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.queryGet", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.aggregateQuery", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.writeBatchCommit", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.querySnapshot", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSnapshot", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
        new q.w(fVar, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.persistenceCacheIndexManagerRequest", qVar, null).i(new j3.b() { // from class: o3.o
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v54, types: [j3.h, java.lang.Object, p3.d] */
            /* JADX WARN: Type inference failed for: r4v43, types: [j3.h, java.lang.Object, p3.c] */
            /* JADX WARN: Type inference failed for: r4v46, types: [j3.h, p3.a, java.lang.Object] */
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                Long valueOf;
                u1.d dVar;
                y0 y0Var = y0.c;
                y0 y0Var2 = y0.f3101d;
                int i5 = r2;
                Long l5 = null;
                p pVar = this;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 16);
                        g gVar2 = (g) pVar;
                        gVar2.getClass();
                        gVar.a(gVar2.l("plugins.flutter.io/firebase_firestore/loadBundle", new p3.b(g.i((r) arrayList.get(0)), (byte[]) arrayList.get(1))));
                        return;
                    case 1:
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) obj;
                        r rVar = (r) arrayList3.get(0);
                        Number number = (Number) arrayList3.get(1);
                        Number number2 = (Number) arrayList3.get(2);
                        n3.g gVar3 = new n3.g(arrayList2, eVar, 7);
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l5 = Long.valueOf(number2.longValue());
                        }
                        g gVar4 = (g) pVar;
                        gVar4.getClass();
                        FirebaseFirestore i6 = g.i(rVar);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        p3.f fVar2 = new p3.f(new p1.r(gVar4, 10, lowerCase), i6, valueOf, l5);
                        gVar4.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, fVar2);
                        gVar4.f2333g.put(lowerCase, fVar2);
                        gVar3.a(lowerCase);
                        return;
                    case 2:
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = (ArrayList) obj;
                        int i7 = q.c0.e(2)[((Integer) arrayList5.get(1)).intValue()];
                        n3.g gVar5 = new n3.g(arrayList4, eVar, 8);
                        p3.f fVar3 = (p3.f) ((g) pVar).f2333g.get((String) arrayList5.get(0));
                        Objects.requireNonNull(fVar3);
                        fVar3.f2452f = i7;
                        fVar3.f2453g = (List) arrayList5.get(2);
                        fVar3.f2451e.release();
                        gVar5.a(null);
                        return;
                    case 3:
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = (ArrayList) obj;
                        String str = (String) arrayList7.get(2);
                        n3.g gVar6 = new n3.g(arrayList6, eVar, 9);
                        g gVar7 = (g) pVar;
                        gVar7.getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.r(gVar7, (r) arrayList7.get(0), str, (String) arrayList7.get(1), gVar6, 1));
                        return;
                    case 4:
                        ArrayList arrayList8 = (ArrayList) obj;
                        n3.g gVar8 = new n3.g(new ArrayList(), eVar, 10);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList8.get(0), (n) arrayList8.get(1), gVar8, 2));
                        return;
                    case 5:
                        ArrayList arrayList9 = (ArrayList) obj;
                        n3.g gVar9 = new n3.g(new ArrayList(), eVar, 11);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList9.get(0), (n) arrayList9.get(1), gVar9, 1));
                        return;
                    case 6:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        n nVar = (n) arrayList11.get(1);
                        n3.g gVar10 = new n3.g(arrayList10, eVar, 12);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f(nVar, (r) arrayList11.get(0), gVar10));
                        return;
                    case 7:
                        ArrayList arrayList12 = (ArrayList) obj;
                        n3.g gVar11 = new n3.g(new ArrayList(), eVar, 13);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new f((r) arrayList12.get(0), (n) arrayList12.get(1), gVar11, 3));
                        return;
                    case 8:
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = (ArrayList) obj;
                        final r rVar2 = (r) arrayList14.get(0);
                        final String str2 = (String) arrayList14.get(1);
                        final Boolean bool = (Boolean) arrayList14.get(2);
                        final z zVar = (z) arrayList14.get(3);
                        final y yVar = (y) arrayList14.get(4);
                        final n3.g gVar12 = new n3.g(arrayList13, eVar, 14);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                y yVar2 = yVar;
                                r rVar3 = rVar2;
                                String str3 = str2;
                                Boolean bool2 = bool;
                                z zVar2 = zVar;
                                d0 d0Var = gVar12;
                                HashMap hashMap = g.f2326h;
                                try {
                                    int y5 = x4.x.y(yVar2.f2368a);
                                    d1 z5 = x4.x.z(g.i(rVar3), str3, bool2.booleanValue(), zVar2);
                                    if (z5 == null) {
                                        ((n3.g) d0Var).e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                                    } else {
                                        ((n3.g) d0Var).a(x4.x.N((g1) x4.x.a(z5.c(y5)), x4.x.x(yVar2.f2369b)));
                                    }
                                } catch (Exception e6) {
                                    t0.a.O(d0Var, e6);
                                }
                            }
                        });
                        return;
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        k kVar2 = k.values()[((Integer) arrayList16.get(3)).intValue()];
                        List<i> list = (List) arrayList16.get(4);
                        n3.g gVar13 = new n3.g(arrayList15, eVar, 15);
                        ((g) pVar).getClass();
                        d1 z5 = x4.x.z(g.i((r) arrayList16.get(0)), (String) arrayList16.get(1), ((Boolean) arrayList16.get(5)).booleanValue(), (z) arrayList16.get(2));
                        ArrayList arrayList17 = new ArrayList();
                        for (i iVar : list) {
                            int ordinal = iVar.f2335a.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        dVar = new u1.d(u1.t.a(iVar.f2336b), "average");
                                    }
                                } else {
                                    dVar = new u1.d(u1.t.a(iVar.f2336b), "sum");
                                }
                                arrayList17.add(dVar);
                            } else {
                                arrayList17.add(new u1.d(null, "count"));
                            }
                        }
                        z5.getClass();
                        c1 c1Var = new c1((u1.d) arrayList17.get(0));
                        c1Var.addAll(Arrays.asList((u1.d[]) arrayList17.subList(1, arrayList17.size()).toArray(new u1.d[0])));
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u(new u1.e(z5, c1Var), kVar2, list, gVar13, 3));
                        return;
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList18 = (ArrayList) obj;
                        n3.g gVar14 = new n3.g(new ArrayList(), eVar, 17);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList18.get(0), (List) arrayList18.get(1), gVar14, 11));
                        return;
                    case 11:
                        ArrayList arrayList19 = (ArrayList) obj;
                        n3.g gVar15 = new n3.g(new ArrayList(), eVar, 21);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new x1.u((r) arrayList19.get(0), (String) arrayList19.get(1), gVar15, (y) arrayList19.get(2), 2));
                        return;
                    case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList20 = new ArrayList();
                        ArrayList arrayList21 = (ArrayList) obj;
                        y yVar2 = (y) arrayList21.get(4);
                        Boolean bool2 = (Boolean) arrayList21.get(5);
                        int i8 = q.c0.e(2)[((Integer) arrayList21.get(6)).intValue()];
                        n3.g gVar16 = new n3.g(arrayList20, eVar, 18);
                        g gVar17 = (g) pVar;
                        gVar17.getClass();
                        d1 z6 = x4.x.z(g.i((r) arrayList21.get(0)), (String) arrayList21.get(1), ((Boolean) arrayList21.get(2)).booleanValue(), (z) arrayList21.get(3));
                        if (z6 == null) {
                            gVar16.e(new s("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            return;
                        }
                        u1.p x5 = x4.x.x(yVar2.f2369b);
                        q0 w5 = x4.x.w(i8);
                        ?? obj2 = new Object();
                        obj2.f2441b = z6;
                        if (bool2.booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj2.c = y0Var;
                        obj2.f2442d = x5;
                        obj2.f2443e = w5;
                        gVar16.a(gVar17.l("plugins.flutter.io/firebase_firestore/query", obj2));
                        return;
                    case 13:
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = (ArrayList) obj;
                        r rVar3 = (r) arrayList23.get(0);
                        n nVar2 = (n) arrayList23.get(1);
                        int i9 = q.c0.e(2)[((Integer) arrayList23.get(3)).intValue()];
                        n3.g gVar18 = new n3.g(arrayList22, eVar, 19);
                        g gVar19 = (g) pVar;
                        gVar19.getClass();
                        g.i(rVar3);
                        u1.o d6 = g.i(rVar3).d(nVar2.f2347a);
                        u1.p x6 = x4.x.x(nVar2.f2350e);
                        q0 w6 = x4.x.w(i9);
                        ?? obj3 = new Object();
                        obj3.f2435b = d6;
                        if (((Boolean) arrayList23.get(2)).booleanValue()) {
                            y0Var = y0Var2;
                        }
                        obj3.c = y0Var;
                        obj3.f2436d = x6;
                        obj3.f2437e = w6;
                        gVar18.a(gVar19.l("plugins.flutter.io/firebase_firestore/document", obj3));
                        return;
                    case 14:
                        ArrayList arrayList24 = new ArrayList();
                        ArrayList arrayList25 = (ArrayList) obj;
                        t tVar = t.values()[((Integer) arrayList25.get(1)).intValue()];
                        n3.g gVar20 = new n3.g(arrayList24, eVar, 20);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList25.get(0), tVar, gVar20, 13));
                        return;
                    case 15:
                        ArrayList arrayList26 = new ArrayList();
                        final r rVar4 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar21 = new n3.g(arrayList26, eVar, 22);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar21;
                                r rVar52 = rVar4;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 16:
                        ArrayList arrayList27 = new ArrayList();
                        final r rVar5 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar22 = new n3.g(arrayList27, eVar, 23);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar22;
                                r rVar52 = rVar5;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList28 = new ArrayList();
                        final r rVar6 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar23 = new n3.g(arrayList28, eVar, 24);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar23;
                                r rVar52 = rVar6;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList29 = new ArrayList();
                        final r rVar7 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar24 = new n3.g(arrayList29, eVar, 25);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar24;
                                r rVar52 = rVar7;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 19:
                        ArrayList arrayList30 = new ArrayList();
                        final r rVar8 = (r) ((ArrayList) obj).get(0);
                        final n3.g gVar25 = new n3.g(arrayList30, eVar, 26);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: o3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = r3;
                                d0 d0Var = gVar25;
                                r rVar52 = rVar8;
                                switch (i10) {
                                    case 0:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(2)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e6) {
                                            t0.a.O(d0Var, e6);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            x4.x.a(g.i(rVar52).a());
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e7) {
                                            t0.a.O(d0Var, e7);
                                            return;
                                        }
                                    case 2:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(1)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e8) {
                                            t0.a.O(d0Var, e8);
                                            return;
                                        }
                                    case 3:
                                        try {
                                            FirebaseFirestore i11 = g.i(rVar52);
                                            x4.x.a(i11.i());
                                            g.g(i11);
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e9) {
                                            t0.a.O(d0Var, e9);
                                            return;
                                        }
                                    default:
                                        try {
                                            x4.x.a((f1.h) g.i(rVar52).f643k.F(new o.c(3)));
                                            ((n3.g) d0Var).a(null);
                                            return;
                                        } catch (Exception e10) {
                                            t0.a.O(d0Var, e10);
                                            return;
                                        }
                                }
                            }
                        });
                        return;
                    case 20:
                        ArrayList arrayList31 = (ArrayList) obj;
                        n3.g gVar26 = new n3.g(new ArrayList(), eVar, 27);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new q.c((r) arrayList31.get(0), (String) arrayList31.get(1), gVar26, 12));
                        return;
                    case 21:
                        n3.g gVar27 = new n3.g(new ArrayList(), eVar, 28);
                        ((g) pVar).getClass();
                        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e((Boolean) ((ArrayList) obj).get(0), 2, gVar27));
                        return;
                    default:
                        n3.g gVar28 = new n3.g(new ArrayList(), eVar, 6);
                        g gVar29 = (g) pVar;
                        gVar29.getClass();
                        FirebaseFirestore i10 = g.i((r) ((ArrayList) obj).get(0));
                        ?? obj4 = new Object();
                        obj4.f2445b = i10;
                        gVar28.a(gVar29.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", obj4));
                        return;
                }
            }
        });
    }

    @Override // g3.a
    public final void b(l1.k kVar) {
        n();
        this.f2329b = null;
    }

    @Override // h3.a
    public final void c() {
        this.c.set(null);
    }

    @Override // h3.a
    public final void d(b3.d dVar) {
        this.c.set((Activity) dVar.f442a);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final f1.h didReinitializeFirebaseCore() {
        f1.i iVar = new f1.i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.e(this, 1, iVar));
        return iVar.f1234a;
    }

    @Override // h3.a
    public final void e() {
        this.c.set(null);
    }

    @Override // h3.a
    public final void f(b3.d dVar) {
        this.c.set((Activity) dVar.f442a);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final f1.h getPluginConstantsForFirebaseApp(l1.h hVar) {
        f1.i iVar = new f1.i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new n3.d(1, iVar));
        return iVar.f1234a;
    }

    public final String l(String str, j3.h hVar) {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        m(str, lowerCase, hVar);
        return lowerCase;
    }

    public final void m(String str, String str2, j3.h hVar) {
        String str3 = str + "/" + str2;
        j3.f fVar = this.f2329b;
        j3.i iVar = new j3.i(fVar, str3, this.f2328a);
        fVar.f(str3, new androidx.lifecycle.l0(iVar, hVar));
        this.f2331e.put(str2, iVar);
        this.f2332f.put(str2, hVar);
    }

    public final void n() {
        synchronized (this.f2331e) {
            try {
                for (String str : this.f2331e.keySet()) {
                    j3.i iVar = (j3.i) this.f2331e.get(str);
                    Objects.requireNonNull(iVar);
                    iVar.f1838a.f(iVar.f1839b, null);
                }
                this.f2331e.clear();
            } finally {
            }
        }
        synchronized (this.f2332f) {
            try {
                for (String str2 : this.f2332f.keySet()) {
                    j3.h hVar = (j3.h) this.f2332f.get(str2);
                    Objects.requireNonNull(hVar);
                    hVar.b();
                }
                this.f2332f.clear();
            } finally {
            }
        }
        this.f2333g.clear();
    }
}
