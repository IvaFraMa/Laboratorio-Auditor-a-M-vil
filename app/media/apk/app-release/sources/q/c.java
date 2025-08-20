package q;

import a3.d0;
import android.graphics.Rect;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import m2.a2;
import m2.h2;
import o0.h0;
import u1.a1;
import u1.i0;
import u1.i1;
import u1.j0;
import u1.t0;
import u1.u0;
import u1.v0;
import x1.n0;
import x1.o0;
import x1.p0;
import x1.s0;
import z1.j1;
import z1.k0;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2461d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2462e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2463f;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i5) {
        this.c = i5;
        this.f2461d = obj;
        this.f2462e = obj2;
        this.f2463f = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [n3.m, java.lang.Object] */
    private final void a() {
        boolean z5;
        l1.h hVar = (l1.h) this.f2462e;
        f1.i iVar = (f1.i) this.f2463f;
        HashMap hashMap = n3.c.c;
        ((n3.c) this.f2461d).getClass();
        try {
            hVar.a();
            String str = hVar.f1917b;
            hVar.a();
            n3.l c = n3.c.c(hVar.c);
            hVar.a();
            h2.a aVar = (h2.a) hVar.f1921g.get();
            synchronized (aVar) {
                z5 = aVar.f1420d;
            }
            Boolean valueOf = Boolean.valueOf(z5);
            Map map = (Map) x4.x.a(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(hVar));
            ?? obj = new Object();
            if (str != null) {
                obj.f2155a = str;
                obj.f2156b = c;
                obj.c = valueOf;
                if (map != null) {
                    obj.f2157d = map;
                    iVar.b(obj);
                    return;
                }
                throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        } catch (Exception e6) {
            iVar.a(e6);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        f1.h q3;
        i1 a6;
        boolean z5;
        switch (this.c) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f2461d;
                d dVar = (d) this.f2463f;
                h4.i.g(viewGroup, "$container");
                h4.i.g(dVar, "this$0");
                viewGroup.endViewTransition((View) this.f2462e);
                dVar.getClass();
                throw null;
            case 1:
                d dVar2 = (d) this.f2463f;
                h4.i.g(dVar2, "this$0");
                ((t0.a) this.f2461d).getClass();
                ((t0.a) this.f2462e).getClass();
                dVar2.getClass();
                int i5 = y.f2509a;
                h4.i.g(null, "inFragment");
                h4.i.g(null, "outFragment");
                h4.i.g(null, "sharedElements");
                return;
            case 2:
                Rect rect = (Rect) this.f2463f;
                h4.i.g((a0) this.f2461d, "$impl");
                h4.i.g(rect, "$lastInEpicenterRect");
                a0.a((View) this.f2462e, rect);
                return;
            case 3:
                x1.e eVar = (x1.e) this.f2461d;
                Object obj = this.f2462e;
                j0 j0Var = (j0) this.f2463f;
                if (!eVar.c) {
                    eVar.f3405b.a(obj, j0Var);
                    return;
                }
                return;
            case 4:
                w1.f fVar = (w1.f) this.f2462e;
                t0 t0Var = (t0) this.f2463f;
                n0 n0Var = ((x1.a0) this.f2461d).f3393i;
                z1.r rVar = n0Var.f3471a;
                try {
                    try {
                        w1.e eVar2 = fVar.c;
                        long j5 = 0;
                        if (eVar2 == null) {
                            w1.c c = fVar.c();
                            if (c instanceof w1.e) {
                                eVar2 = (w1.e) c;
                                fVar.c = eVar2;
                                fVar.f3362e = 0L;
                            } else {
                                fVar.a("Expected first element in bundle to be a metadata object");
                                throw null;
                            }
                        }
                        if (rVar.c(eVar2)) {
                            int i6 = eVar2.f3356d;
                            long j6 = eVar2.f3357e;
                            t0Var.p(new u0(i6, i6, j6, j6, null, 3));
                            try {
                                fVar.f3360b.close();
                                return;
                            } catch (IOException e6) {
                                z3.d.p(2, "SyncEngine", "Exception while closing bundle", e6);
                                return;
                            }
                        }
                        t0Var.q(new u0(0, eVar2.f3356d, 0L, eVar2.f3357e, null, 2));
                        w1.d dVar3 = new w1.d(rVar, eVar2);
                        long j7 = 0;
                        while (true) {
                            if (fVar.c == null) {
                                w1.c c6 = fVar.c();
                                if (c6 instanceof w1.e) {
                                    fVar.c = (w1.e) c6;
                                    fVar.f3362e = j5;
                                } else {
                                    fVar.a("Expected first element in bundle to be a metadata object");
                                    throw null;
                                }
                            }
                            w1.c c7 = fVar.c();
                            if (c7 != null) {
                                long j8 = fVar.f3362e;
                                u0 g5 = dVar3.g(c7, j8 - j7);
                                if (g5 != null) {
                                    t0Var.q(g5);
                                }
                                j7 = j8;
                                j5 = 0;
                            } else {
                                n0Var.h(dVar3.h(), null);
                                rVar.f4534a.o("Save bundle", new b(rVar, 19, eVar2));
                                int i7 = eVar2.f3356d;
                                long j9 = eVar2.f3357e;
                                t0Var.p(new u0(i7, i7, j9, j9, null, 3));
                                try {
                                    fVar.f3360b.close();
                                    return;
                                } catch (IOException e7) {
                                    z3.d.p(2, "SyncEngine", "Exception while closing bundle", e7);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e8) {
                        z3.d.p(2, "Firestore", "Loading bundle failed : %s", e8);
                        t0Var.o(new j0("Bundle failed to load", i0.f3034g, e8));
                        try {
                            fVar.f3360b.close();
                            return;
                        } catch (IOException e9) {
                            z3.d.p(2, "SyncEngine", "Exception while closing bundle", e9);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        fVar.f3360b.close();
                    } catch (IOException e10) {
                        z3.d.p(2, "SyncEngine", "Exception while closing bundle", e10);
                    }
                    throw th;
                }
            case 5:
                f1.i iVar = (f1.i) this.f2463f;
                z1.r rVar2 = ((x1.a0) this.f2461d).f3391g;
                rVar2.getClass();
                w1.i iVar2 = (w1.i) rVar2.f4534a.n("Get named query", new p1.r(rVar2, 6, (String) this.f2462e));
                if (iVar2 != null) {
                    w1.h hVar = iVar2.f3369b;
                    o0 o0Var = hVar.f3366a;
                    iVar.b(new x1.i0(o0Var.f3497d, o0Var.f3498e, o0Var.c, o0Var.f3496b, o0Var.f3499f, hVar.f3367b, o0Var.f3500g, o0Var.f3501h));
                    return;
                }
                iVar.b(null);
                return;
            case 6:
                List<b2.h> list = (List) this.f2462e;
                f1.i iVar3 = (f1.i) this.f2463f;
                n0 n0Var2 = ((x1.a0) this.f2461d).f3393i;
                n0Var2.g("writeMutations");
                z1.r rVar3 = n0Var2.f3471a;
                rVar3.getClass();
                l1.p pVar = new l1.p(new Date());
                HashSet hashSet = new HashSet();
                for (b2.h hVar2 : list) {
                    hashSet.add(hVar2.f409a);
                }
                z1.i iVar4 = (z1.i) rVar3.f4534a.n("Locally write mutations", new x1.s(rVar3, hashSet, list, pVar));
                int i8 = iVar4.f4483a;
                HashMap hashMap = n0Var2.f3479j;
                Map map = (Map) hashMap.get(n0Var2.f3482m);
                if (map == null) {
                    map = new HashMap();
                    hashMap.put(n0Var2.f3482m, map);
                }
                map.put(Integer.valueOf(i8), iVar3);
                n0Var2.h(iVar4.f4484b, null);
                n0Var2.f3472b.c();
                return;
            case 7:
                z1.r rVar4 = (z1.r) this.f2461d;
                z1.q qVar = (z1.q) this.f2462e;
                o0 o0Var2 = (o0) this.f2463f;
                p0 p0Var = rVar4.f4545m;
                int i9 = p0Var.f3504a;
                p0Var.f3504a = i9 + 2;
                qVar.f4529b = i9;
                j1 j1Var = new j1(o0Var2, i9, rVar4.f4534a.j().n(), k0.c);
                qVar.c = j1Var;
                rVar4.f4541i.g(j1Var);
                return;
            case 8:
                Callable callable = (Callable) this.f2461d;
                Executor executor = (Executor) this.f2462e;
                f1.i iVar5 = (f1.i) this.f2463f;
                try {
                    ((f1.h) callable.call()).f(executor, new x1.y(iVar5));
                    return;
                } catch (Exception e11) {
                    iVar5.a(e11);
                    return;
                } catch (Throwable th2) {
                    iVar5.a(new IllegalStateException("Unhandled throwable in callTask.", th2));
                    return;
                }
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                d0 d0Var = (d0) this.f2461d;
                a3.i0 i0Var = (a3.i0) this.f2462e;
                d0Var.getClass();
                d0Var.c(false, Long.valueOf(i0Var.f107b), Long.valueOf(i0Var.f106a), ((KeyEvent) this.f2463f).getEventTime());
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                a();
                return;
            case 11:
                o3.r rVar5 = (o3.r) this.f2461d;
                List<o3.c0> list2 = (List) this.f2462e;
                o3.d0 d0Var2 = (o3.d0) this.f2463f;
                try {
                    FirebaseFirestore i10 = o3.g.i(rVar5);
                    i10.f643k.I();
                    h0 h0Var = new h0(i10);
                    Object obj2 = h0Var.f2251d;
                    for (o3.c0 c0Var : list2) {
                        int i11 = c0Var.f2313a;
                        if (i11 != 0) {
                            String str = c0Var.f2314b;
                            Objects.requireNonNull(str);
                            Map map2 = c0Var.c;
                            u1.o d6 = i10.d(str);
                            int d7 = c0.d(i11);
                            a2.i iVar6 = d6.f3075a;
                            if (d7 != 1) {
                                if (d7 != 2) {
                                    if (d7 == 3) {
                                        ((FirebaseFirestore) obj2).j(d6);
                                        h0Var.Q();
                                        ((ArrayList) h0Var.f2252e).add(new b2.h(iVar6, b2.m.c));
                                    }
                                } else {
                                    o3.v vVar = c0Var.f2315d;
                                    Objects.requireNonNull(vVar);
                                    Boolean bool = vVar.f2360a;
                                    if (bool != null && bool.booleanValue()) {
                                        Objects.requireNonNull(map2);
                                        a6 = i1.f3043d;
                                    } else {
                                        List list3 = vVar.f2361b;
                                        if (list3 != null) {
                                            ArrayList v5 = x4.x.v(list3);
                                            Objects.requireNonNull(map2);
                                            a6 = i1.a(v5);
                                        } else {
                                            Objects.requireNonNull(map2);
                                            h0Var.B(d6, map2, i1.c);
                                        }
                                    }
                                    h0Var.B(d6, map2, a6);
                                }
                            } else {
                                Objects.requireNonNull(map2);
                                s0 t5 = ((FirebaseFirestore) obj2).f640h.t(map2);
                                ((FirebaseFirestore) obj2).j(d6);
                                h0Var.Q();
                                ((ArrayList) h0Var.f2252e).add(t5.a(iVar6, b2.m.a(true)));
                            }
                        } else {
                            throw null;
                        }
                    }
                    h0Var.Q();
                    h0Var.c = true;
                    if (!((ArrayList) h0Var.f2252e).isEmpty()) {
                        q3 = (f1.h) ((FirebaseFirestore) obj2).f643k.F(new p1.a(3, h0Var));
                    } else {
                        q3 = x4.x.q(null);
                    }
                    x4.x.a(q3);
                    ((n3.g) d0Var2).a(null);
                    return;
                } catch (Exception e12) {
                    t0.a.O(d0Var2, e12);
                    return;
                }
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                o3.r rVar6 = (o3.r) this.f2461d;
                String str2 = (String) this.f2462e;
                o3.d0 d0Var3 = (o3.d0) this.f2463f;
                try {
                    x4.x.a(o3.g.i(rVar6).h(str2));
                    ((n3.g) d0Var3).a(null);
                    return;
                } catch (Exception e13) {
                    t0.a.O(d0Var3, e13);
                    return;
                }
            default:
                o3.t tVar = (o3.t) this.f2462e;
                o3.d0 d0Var4 = (o3.d0) this.f2463f;
                FirebaseFirestore i12 = o3.g.i((o3.r) this.f2461d);
                l0 l0Var = i12.f643k;
                l0Var.I();
                if (i12.f645m == null) {
                    u1.l0 l0Var2 = i12.f642j;
                    v0 v0Var = l0Var2.f3059e;
                    if (v0Var != null) {
                        z5 = v0Var instanceof a1;
                    } else {
                        z5 = l0Var2.c;
                    }
                    if (z5 || (v0Var instanceof a1)) {
                        i12.f645m = new o.k(6, l0Var);
                    }
                }
                o.k kVar = i12.f645m;
                if (kVar != null) {
                    int ordinal = tVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal == 2) {
                                l0 l0Var3 = (l0) kVar.f2173b;
                                synchronized (l0Var3) {
                                    l0Var3.I();
                                    x1.a0 a0Var = (x1.a0) l0Var3.f281b;
                                    a0Var.d();
                                    a0Var.f3388d.a(new x1.t(a0Var, 1));
                                }
                            }
                        } else {
                            kVar.p();
                        }
                    } else {
                        kVar.r();
                    }
                } else {
                    Log.d("FlutterFirestorePlugin", "`PersistentCacheIndexManager` is not available.");
                }
                ((n3.g) d0Var4).a(null);
                return;
        }
    }
}
