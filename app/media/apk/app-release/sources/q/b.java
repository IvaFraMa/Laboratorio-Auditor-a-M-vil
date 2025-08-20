package q;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import m2.a2;
import m2.h2;
import u1.i0;
import u1.j0;
import u1.s0;
import u1.u0;
import v3.e1;
import v3.g1;
import v3.j1;
import v3.y1;
import x1.n0;
import z1.b1;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2458d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2459e;

    public /* synthetic */ b(Object obj, int i5, Object obj2) {
        this.c = i5;
        this.f2458d = obj;
        this.f2459e = obj2;
    }

    private final void a() {
        g2.a aVar;
        p1.s sVar = (p1.s) this.f2458d;
        g2.c cVar = (g2.c) this.f2459e;
        if (sVar.f2418b == p1.s.f2416d) {
            synchronized (sVar) {
                aVar = sVar.f2417a;
                sVar.f2417a = null;
                sVar.f2418b = cVar;
            }
            aVar.g(cVar);
            return;
        }
        throw new IllegalStateException("provide() can be called only once.");
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        Set set;
        Object obj;
        boolean z5;
        Set<String> unmodifiableSet;
        Object obj2 = null;
        switch (this.c) {
            case 0:
                h hVar = (h) this.f2458d;
                t0.a aVar = (t0.a) this.f2459e;
                h4.i.g(hVar, "this$0");
                h4.i.g(aVar, "$operation");
                hVar.a(aVar);
                return;
            case 1:
            case 2:
            case 14:
            default:
                String str = (String) this.f2458d;
                f1.i iVar = (f1.i) this.f2459e;
                HashMap hashMap = n3.c.c;
                try {
                    try {
                        l1.h.e(str).b();
                    } catch (IllegalStateException unused) {
                    }
                    iVar.b(null);
                    return;
                } catch (Exception e6) {
                    iVar.a(e6);
                    return;
                }
            case 3:
                r.c cVar = (r.c) this.f2459e;
                int i5 = r.b.f2600a;
                h4.i.g(cVar, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + ((String) this.f2458d), cVar);
                throw cVar;
            case 4:
                Context context = (Context) this.f2459e;
                ((ProfileInstallerInitializer) this.f2458d).getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = u.i.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new u.f(context, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 5:
                g0.n nVar = (g0.n) this.f2458d;
                d0.o oVar = (d0.o) this.f2459e;
                h4.i.g(nVar, "this$0");
                h4.i.g(oVar, "$newLayoutInfo");
                nVar.c.accept(oVar);
                return;
            case 6:
                a();
                return;
            case 7:
                p1.q qVar = (p1.q) this.f2458d;
                g2.c cVar2 = (g2.c) this.f2459e;
                synchronized (qVar) {
                    try {
                        if (qVar.f2413b == null) {
                            set = qVar.f2412a;
                            obj = cVar2;
                        } else {
                            set = qVar.f2413b;
                            obj = cVar2.get();
                        }
                        set.add(obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 8:
                a2.l.u(((Map.Entry) this.f2458d).getKey());
                throw null;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                q1.a aVar2 = (q1.a) this.f2458d;
                Runnable runnable = (Runnable) this.f2459e;
                Process.setThreadPriority(aVar2.f2515e);
                StrictMode.ThreadPolicy threadPolicy = aVar2.f2516f;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                Callable callable = (Callable) this.f2458d;
                o.a0 a0Var = (o.a0) this.f2459e;
                try {
                    Object call = callable.call();
                    q1.i iVar2 = (q1.i) a0Var.f2161b;
                    int i6 = q1.i.f2535k;
                    iVar2.getClass();
                    if (call == null) {
                        call = h.h.f1373i;
                    }
                    if (h.h.f1372h.d(iVar2, null, call)) {
                        h.h.c(iVar2);
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    a0Var.u(e7);
                    return;
                }
            case 11:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f2458d;
                f1.i iVar3 = (f1.i) this.f2459e;
                firebaseFirestore.getClass();
                try {
                    b1.u(firebaseFirestore.f635b, firebaseFirestore.c, firebaseFirestore.f636d);
                    iVar3.b(null);
                    return;
                } catch (j0 e8) {
                    iVar3.a(e8);
                    return;
                }
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                ((j3.g) ((s0) this.f2458d).f3087b.f2380b).c((u0) this.f2459e);
                return;
            case 13:
                Activity activity = (Activity) this.f2458d;
                Runnable runnable2 = (Runnable) this.f2459e;
                Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("FirestoreOnStopObserverFragment");
                if (findFragmentByTag != null) {
                    try {
                        obj2 = x1.c.class.cast(findFragmentByTag);
                    } catch (ClassCastException unused2) {
                        throw new IllegalStateException("Fragment with tag 'FirestoreOnStopObserverFragment' is a " + findFragmentByTag.getClass().getName() + " but should be a " + x1.c.class.getName());
                    }
                }
                x1.c cVar3 = (x1.c) obj2;
                if (cVar3 == null || cVar3.isRemoving()) {
                    cVar3 = new x1.c();
                    activity.getFragmentManager().beginTransaction().add(cVar3, "FirestoreOnStopObserverFragment").commitAllowingStateLoss();
                    activity.getFragmentManager().executePendingTransactions();
                }
                cVar3.f3398a.a(runnable2);
                return;
            case 15:
                x1.a0 a0Var2 = (x1.a0) this.f2458d;
                v1.f fVar = (v1.f) this.f2459e;
                if (a0Var2.f3393i != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("SyncEngine not yet initialized", z5, new Object[0]);
                z3.d.p(1, "FirestoreClient", "Credential changed. Current user: %s", fVar.f3141a);
                n0 n0Var = a0Var2.f3393i;
                boolean z6 = !n0Var.f3482m.equals(fVar);
                n0Var.f3482m = fVar;
                if (z6) {
                    HashMap hashMap2 = n0Var.f3480k;
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        for (f1.i iVar4 : (List) entry.getValue()) {
                            iVar4.a(new j0("'waitForPendingWrites' task is cancelled due to User change.", i0.f3032e));
                        }
                    }
                    hashMap2.clear();
                    z1.r rVar = n0Var.f3471a;
                    List i7 = rVar.c.i();
                    rVar.d(fVar);
                    rVar.f4534a.o("Start IndexManager", new z1.k(rVar, 0));
                    rVar.f4534a.o("Start MutationQueue", new z1.k(rVar, 1));
                    List i8 = rVar.c.i();
                    r1.g gVar = a2.i.f39e;
                    for (List<b2.i> list : Arrays.asList(i7, i8)) {
                        for (b2.i iVar5 : list) {
                            for (b2.h hVar2 : iVar5.f413d) {
                                gVar = gVar.f(hVar2.f409a);
                            }
                        }
                    }
                    n0Var.h(rVar.f4538f.b(gVar), null);
                }
                d2.b0 b0Var = n0Var.f3472b;
                if (b0Var.f875h) {
                    z3.d.p(1, "RemoteStore", "Restarting streams for new credential.", new Object[0]);
                    b0Var.f875h = false;
                    b0Var.a();
                    b0Var.f874g.c(1);
                    b0Var.f877j.b();
                    b0Var.f876i.b();
                    b0Var.b();
                    return;
                }
                return;
            case 16:
                f1.i iVar6 = (f1.i) this.f2459e;
                n0 n0Var2 = ((x1.a0) this.f2458d).f3393i;
                if (!n0Var2.f3472b.f875h) {
                    z3.d.p(1, "n0", "The network is disabled. The task returned by 'awaitPendingWrites()' will not complete until the network is enabled.", new Object[0]);
                }
                int f6 = n0Var2.f3471a.c.f();
                if (f6 == -1) {
                    iVar6.b(null);
                    return;
                }
                HashMap hashMap3 = n0Var2.f3480k;
                if (!hashMap3.containsKey(Integer.valueOf(f6))) {
                    hashMap3.put(Integer.valueOf(f6), new ArrayList());
                }
                ((List) hashMap3.get(Integer.valueOf(f6))).add(iVar6);
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                z1.r rVar2 = ((x1.a0) this.f2458d).f3391g;
                rVar2.getClass();
                rVar2.f4534a.o("Configure indexes", new z1.l(rVar2, (List) this.f2459e, 1));
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((z1.r) this.f2458d).c.g((com.google.protobuf.n) this.f2459e);
                return;
            case 19:
                ((z1.r) this.f2458d).f4542j.a((w1.e) this.f2459e);
                return;
            case 20:
                d2.b bVar = (d2.b) this.f2458d;
                y1 y1Var = (y1) this.f2459e;
                bVar.getClass();
                if (y1Var.e()) {
                    z3.d.p(1, ((d2.c) bVar.f868d).getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode((d2.c) bVar.f868d)));
                } else {
                    z3.d.p(2, ((d2.c) bVar.f868d).getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode((d2.c) bVar.f868d)), y1Var);
                }
                d2.c cVar4 = (d2.c) bVar.f868d;
                z3.d.x("Can't handle server close on non-started stream!", cVar4.d(), new Object[0]);
                cVar4.a(d2.c0.f900g, y1Var);
                return;
            case 21:
                d2.b bVar2 = (d2.b) this.f2458d;
                j1 j1Var = (j1) this.f2459e;
                bVar2.getClass();
                if (z3.d.I()) {
                    HashMap hashMap4 = new HashMap();
                    if (j1Var.f3212b == 0) {
                        unmodifiableSet = Collections.emptySet();
                    } else {
                        HashSet hashSet = new HashSet(j1Var.f3212b);
                        for (int i9 = 0; i9 < j1Var.f3212b; i9++) {
                            hashSet.add(new String(j1Var.e(i9), 0));
                        }
                        unmodifiableSet = Collections.unmodifiableSet(hashSet);
                    }
                    for (String str2 : unmodifiableSet) {
                        if (d2.l.f941d.contains(str2.toLowerCase(Locale.ENGLISH))) {
                            a.a aVar3 = j1.f3209d;
                            BitSet bitSet = g1.f3193d;
                            hashMap4.put(str2, (String) j1Var.c(new e1(str2, aVar3)));
                        }
                    }
                    if (!hashMap4.isEmpty()) {
                        z3.d.p(1, ((d2.c) bVar2.f868d).getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode((d2.c) bVar2.f868d)), hashMap4);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((d2.h) this.f2458d).f921b.unregisterNetworkCallback((d2.f) this.f2459e);
                return;
            case 23:
                ((d2.h) this.f2458d).f920a.unregisterReceiver((d2.g) this.f2459e);
                return;
            case 24:
                d2.b0 b0Var2 = (d2.b0) this.f2458d;
                d2.k kVar = (d2.k) this.f2459e;
                b0Var2.getClass();
                boolean equals = kVar.equals(d2.k.f934d);
                d2.w wVar = b0Var2.f874g;
                if (!equals || !c0.b(wVar.f991a, 2)) {
                    if ((!kVar.equals(d2.k.c) || !c0.b(wVar.f991a, 3)) && b0Var2.f875h) {
                        z3.d.p(1, "RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
                        b0Var2.f875h = false;
                        b0Var2.a();
                        b0Var2.f874g.c(1);
                        b0Var2.f877j.b();
                        b0Var2.f876i.b();
                        b0Var2.b();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                f1.i iVar7 = (f1.i) this.f2458d;
                try {
                    iVar7.b(((Callable) this.f2459e).call());
                    return;
                } catch (Exception e9) {
                    iVar7.a(e9);
                    throw new RuntimeException(e9);
                }
            case 26:
                e2.h hVar3 = (e2.h) this.f2458d;
                hVar3.getClass();
                ((Runnable) this.f2459e).run();
                hVar3.c.release();
                return;
            case 27:
                e2.n nVar2 = (e2.n) this.f2458d;
                nVar2.getClass();
                nVar2.f1095g = new Date().getTime();
                ((Runnable) this.f2459e).run();
                return;
            case 28:
                e2.r rVar3 = (e2.r) this.f2458d;
                rVar3.getClass();
                ((Runnable) this.f2459e).run();
                rVar3.f1097d.release();
                return;
        }
    }
}
