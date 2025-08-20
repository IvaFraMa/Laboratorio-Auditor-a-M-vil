package q;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class o implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2479d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2480e;

    public o(f1.p pVar, Callable callable) {
        this.c = 9;
        this.f2479d = pVar;
        this.f2480e = callable;
    }

    private final void a() {
        synchronized (((f1.m) this.f2480e).c) {
            try {
                Object obj = ((f1.m) this.f2480e).f1249d;
                if (((f1.d) obj) != null) {
                    ((f1.d) obj).c((f1.h) this.f2479d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        synchronized (((f1.m) this.f2480e).c) {
            try {
                Object obj = ((f1.m) this.f2480e).f1249d;
                if (((f1.e) obj) != null) {
                    Exception i5 = ((f1.h) this.f2479d).i();
                    t0.a.k(i5);
                    ((f1.e) obj).l(i5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [w0.a] */
    @Override // java.lang.Runnable
    public final void run() {
        o0.h hVar;
        Set set;
        o0.h hVar2;
        f1.l lVar;
        f1.p pVar;
        f1.l lVar2;
        f1.p pVar2;
        o0.h hVar3 = null;
        int i5 = 0;
        switch (this.c) {
            case 1:
                Object obj = this.f2480e;
                n0.s sVar = (n0.s) obj;
                n0.q qVar = (n0.q) sVar.f2099f.f2062j.get(sVar.f2096b);
                if (qVar != null) {
                    Object obj2 = this.f2479d;
                    if (((l0.a) obj2).f1884d == 0) {
                        sVar.f2098e = true;
                        if (sVar.f2095a.e()) {
                            if (sVar.f2098e && (hVar = sVar.c) != null) {
                                sVar.f2095a.g(hVar, sVar.f2097d);
                                return;
                            }
                            return;
                        }
                        try {
                            m0.b bVar = ((n0.s) obj).f2095a;
                            bVar.g(null, bVar.b());
                            return;
                        } catch (SecurityException e6) {
                            Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
                            sVar.f2095a.d("Failed to get service from broker.");
                            qVar.o(new l0.a(10), null);
                            return;
                        }
                    }
                    qVar.o((l0.a) obj2, null);
                    return;
                }
                return;
            case 2:
                n0.a0 a0Var = (n0.a0) this.f2480e;
                e1.i iVar = (e1.i) this.f2479d;
                q0.b bVar2 = n0.a0.f2035h;
                l0.a aVar = iVar.f1055d;
                if (aVar.f1884d == 0) {
                    o0.s sVar2 = iVar.f1056e;
                    t0.a.k(sVar2);
                    aVar = sVar2.f2279e;
                    if (aVar.f1884d == 0) {
                        n0.s sVar3 = a0Var.f2041g;
                        IBinder iBinder = sVar2.f2278d;
                        if (iBinder != null) {
                            int i6 = o0.a.f2194b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof o0.h) {
                                hVar2 = (o0.h) queryLocalInterface;
                            } else {
                                hVar2 = new w0.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                            }
                            hVar3 = hVar2;
                        }
                        sVar3.getClass();
                        if (hVar3 != null && (set = a0Var.f2038d) != null) {
                            sVar3.c = hVar3;
                            sVar3.f2097d = set;
                            if (sVar3.f2098e) {
                                sVar3.f2095a.g(hVar3, set);
                            }
                        } else {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            sVar3.b(new l0.a(4));
                        }
                        a0Var.f2040f.c();
                        return;
                    }
                    Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(aVar)), new Exception());
                }
                a0Var.f2041g.b(aVar);
                a0Var.f2040f.c();
                return;
            case 3:
                ((n0.l) this.f2480e).getClass();
                return;
            case 4:
                boolean k5 = ((f1.h) this.f2479d).k();
                Object obj3 = this.f2480e;
                if (k5) {
                    ((f1.l) obj3).f1246d.q();
                    return;
                }
                try {
                    ((f1.l) obj3).f1246d.p(((f1.l) obj3).c.e((f1.h) this.f2479d));
                    return;
                } catch (f1.g e7) {
                    e = e7;
                    lVar = (f1.l) obj3;
                    if (e.getCause() instanceof Exception) {
                        pVar = lVar.f1246d;
                        e = (Exception) e.getCause();
                        pVar.o(e);
                        return;
                    }
                    pVar = lVar.f1246d;
                    pVar.o(e);
                    return;
                } catch (Exception e8) {
                    e = e8;
                    lVar = (f1.l) obj3;
                    pVar = lVar.f1246d;
                    pVar.o(e);
                    return;
                }
            case 5:
                Object obj4 = this.f2480e;
                try {
                    f1.h hVar4 = (f1.h) ((f1.l) obj4).c.e((f1.h) this.f2479d);
                    f1.l lVar3 = (f1.l) obj4;
                    if (hVar4 == null) {
                        lVar3.l(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    f1.o oVar = f1.j.f1236b;
                    hVar4.e(oVar, lVar3);
                    hVar4.d(oVar, lVar3);
                    hVar4.a(oVar, lVar3);
                    return;
                } catch (f1.g e9) {
                    e = e9;
                    lVar2 = (f1.l) obj4;
                    if (e.getCause() instanceof Exception) {
                        pVar2 = lVar2.f1246d;
                        e = (Exception) e.getCause();
                        pVar2.o(e);
                        return;
                    }
                    pVar2 = lVar2.f1246d;
                    pVar2.o(e);
                    return;
                } catch (Exception e10) {
                    e = e10;
                    lVar2 = (f1.l) obj4;
                    pVar2 = lVar2.f1246d;
                    pVar2.o(e);
                    return;
                }
            case 6:
                a();
                return;
            case 7:
                b();
                return;
            case 8:
                synchronized (((f1.m) this.f2480e).c) {
                    try {
                        Object obj5 = ((f1.m) this.f2480e).f1249d;
                        if (((f1.f) obj5) != null) {
                            ((f1.f) obj5).m(((f1.h) this.f2479d).j());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                try {
                    ((f1.p) this.f2479d).p(((Callable) this.f2480e).call());
                    return;
                } catch (Exception e11) {
                    ((f1.p) this.f2479d).o(e11);
                    return;
                } catch (Throwable th2) {
                    ((f1.p) this.f2479d).o(new RuntimeException(th2));
                    return;
                }
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                ((w3.a) this.f2480e).c.unregisterNetworkCallback((d2.f) this.f2479d);
                return;
            case 11:
                ((w3.a) this.f2480e).f3378b.unregisterReceiver((d2.g) this.f2479d);
                return;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                x3.o oVar2 = (x3.o) this.f2479d;
                long j5 = oVar2.f3926a;
                long max = Math.max(2 * j5, j5);
                x3.p pVar3 = oVar2.f3927b;
                if (pVar3.f3947b.compareAndSet(j5, max)) {
                    x3.p.c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{pVar3.f3946a, Long.valueOf(max)});
                    return;
                }
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f2479d).run();
            } catch (Throwable th3) {
                z3.d.v(i4.k.c, th3);
            }
            c5.j jVar = (c5.j) this.f2480e;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c5.j.f543i;
            Runnable Q = jVar.Q();
            if (Q != null) {
                this.f2479d = Q;
                i5++;
                if (i5 >= 16 && jVar.f544e.P()) {
                    jVar.f544e.O(jVar, this);
                    return;
                }
            } else {
                return;
            }
        }
    }

    public /* synthetic */ o(Object obj, int i5, Object obj2) {
        this.c = i5;
        this.f2480e = obj;
        this.f2479d = obj2;
    }
}
