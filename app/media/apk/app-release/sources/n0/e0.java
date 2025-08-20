package n0;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import s3.h1;
import v3.c2;
import v3.d2;
import v3.j1;
import v3.k0;
import v3.t1;
import v3.u0;
import v3.y1;
import v3.z1;
import x3.e3;
import x3.n3;
import x3.q0;
import x3.r0;
import x3.r4;
import x3.w0;
import x3.x0;
/* loaded from: classes.dex */
public final class e0 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2067d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f2068e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2069f;

    public /* synthetic */ e0(Object obj, Object obj2, Object obj3, int i5) {
        this.c = i5;
        this.f2069f = obj;
        this.f2067d = obj2;
        this.f2068e = obj3;
    }

    /* JADX WARN: Type inference failed for: r3v24, types: [java.lang.Object, e5.q] */
    /* JADX WARN: Type inference failed for: r9v3, types: [h1.e, java.lang.Object, h1.c] */
    @Override // java.lang.Runnable
    public final void run() {
        y3.o oVar;
        y3.n nVar;
        Socket i5;
        SSLSocket sSLSocket;
        e5.k kVar;
        t1 t1Var;
        char c;
        e4.o oVar2;
        Iterator it;
        Iterator it2;
        Bundle bundle = null;
        SSLSession sSLSession = null;
        switch (this.c) {
            case 0:
                f0 f0Var = (f0) this.f2069f;
                int i6 = f0Var.f2071b;
                Object obj = this.f2067d;
                if (i6 > 0) {
                    LifecycleCallback lifecycleCallback = (LifecycleCallback) obj;
                    Bundle bundle2 = f0Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.f2068e);
                    }
                    lifecycleCallback.c(bundle);
                }
                if (f0Var.f2071b >= 2) {
                    ((LifecycleCallback) obj).f();
                }
                if (f0Var.f2071b >= 3) {
                    ((LifecycleCallback) obj).d();
                }
                if (f0Var.f2071b >= 4) {
                    ((LifecycleCallback) obj).g();
                }
                if (f0Var.f2071b >= 5) {
                    ((LifecycleCallback) obj).getClass();
                    return;
                }
                return;
            case 1:
                g0 g0Var = (g0) this.f2069f;
                int i7 = g0Var.f2072l;
                Object obj2 = this.f2067d;
                if (i7 > 0) {
                    g0Var.getClass();
                    ((LifecycleCallback) obj2).c(null);
                }
                if (g0Var.f2072l >= 2) {
                    ((LifecycleCallback) obj2).f();
                }
                if (g0Var.f2072l >= 3) {
                    ((LifecycleCallback) obj2).d();
                }
                if (g0Var.f2072l >= 4) {
                    ((LifecycleCallback) obj2).g();
                }
                if (g0Var.f2072l >= 5) {
                    ((LifecycleCallback) obj2).getClass();
                    return;
                }
                return;
            case 2:
                ((d2) this.f2069f).execute((c2) this.f2067d);
                return;
            case 3:
                ((x0) this.f2069f).f4104f.e((v3.f) this.f2067d, (j1) this.f2068e);
                return;
            case 4:
                ((w0) this.f2069f).f4083d.j((j1) this.f2068e, (y1) this.f2067d);
                return;
            case 5:
                n3 n3Var = (n3) this.f2069f;
                r0 r0Var = n3Var.f3912r;
                Runnable runnable = (Runnable) this.f2067d;
                Executor executor = n3Var.f3903h;
                v3.t tVar = (v3.t) this.f2068e;
                r0Var.getClass();
                m2.d0.j(runnable, "callback");
                m2.d0.j(executor, "executor");
                m2.d0.j(tVar, "source");
                q0 q0Var = new q0(runnable, executor);
                if (((v3.t) r0Var.f3988a) != tVar) {
                    executor.execute(runnable);
                    return;
                } else {
                    ((ArrayList) r0Var.f3989b).add(q0Var);
                    return;
                }
            case 6:
                e3 e3Var = (e3) this.f2069f;
                n3 n3Var2 = e3Var.f3684b;
                if (e3Var == n3Var2.f3918x) {
                    u0 u0Var = (u0) this.f2067d;
                    n3Var2.f3919y = u0Var;
                    n3Var2.E.j(u0Var);
                    v3.t tVar2 = (v3.t) this.f2068e;
                    if (tVar2 != v3.t.f3273g) {
                        e3Var.f3684b.O.i(2, "Entering {0} state with picker: {1}", tVar2, u0Var);
                        e3Var.f3684b.f3912r.b(tVar2);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                try {
                    ((CountDownLatch) this.f2067d).await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                e5.k kVar2 = new e5.k(new Object());
                try {
                    try {
                        Object obj3 = this.f2069f;
                        if (((y3.o) obj3).Q == null) {
                            i5 = ((y3.o) obj3).A.createSocket(((y3.o) obj3).f4335a.getAddress(), ((y3.o) this.f2069f).f4335a.getPort());
                        } else if (((y3.o) obj3).Q.c instanceof InetSocketAddress) {
                            i5 = y3.o.i((y3.o) obj3, ((y3.o) obj3).Q.f3197d, (InetSocketAddress) ((y3.o) obj3).Q.c, ((y3.o) obj3).Q.f3198e, ((y3.o) obj3).Q.f3199f);
                        } else {
                            throw new z1(y1.f3323m.g("Unsupported SocketAddress implementation " + ((y3.o) this.f2069f).Q.c.getClass()));
                        }
                        Socket socket = i5;
                        Object obj4 = this.f2069f;
                        sSLSocket = socket;
                        if (((y3.o) obj4).B != null) {
                            SSLSocketFactory sSLSocketFactory = ((y3.o) obj4).B;
                            HostnameVerifier hostnameVerifier = ((y3.o) obj4).C;
                            String str = ((y3.o) obj4).f4336b;
                            URI a6 = x3.t1.a(str);
                            if (a6.getHost() != null) {
                                str = a6.getHost();
                            }
                            SSLSocket a7 = y3.u.a(sSLSocketFactory, hostnameVerifier, socket, str, ((y3.o) this.f2069f).m(), ((y3.o) this.f2069f).F);
                            sSLSession = a7.getSession();
                            sSLSocket = a7;
                        }
                        sSLSocket.setTcpNoDelay(true);
                        kVar = new e5.k(t0.a.R(sSLSocket));
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (z1 e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
                try {
                    ((y3.c) this.f2068e).a(t0.a.P(sSLSocket), sSLSocket);
                    Object obj5 = this.f2069f;
                    y3.o oVar3 = (y3.o) obj5;
                    v3.c cVar = ((y3.o) obj5).f4353u;
                    cVar.getClass();
                    v3.a aVar = new v3.a(cVar);
                    aVar.c(v3.f.f3189a, sSLSocket.getRemoteSocketAddress());
                    aVar.c(v3.f.f3190b, sSLSocket.getLocalSocketAddress());
                    aVar.c(v3.f.c, sSLSession);
                    v3.b bVar = x3.n.f3883a;
                    if (sSLSession == null) {
                        t1Var = t1.c;
                    } else {
                        t1Var = t1.f3277d;
                    }
                    aVar.c(bVar, t1Var);
                    oVar3.f4353u = aVar.a();
                    y3.o oVar4 = (y3.o) this.f2069f;
                    ((a4.k) oVar4.f4340g).getClass();
                    oVar4.f4352t = new y3.n(oVar4, new a4.i(kVar));
                    synchronized (((y3.o) this.f2069f).f4344k) {
                        ((y3.o) this.f2069f).getClass();
                        if (sSLSession != null) {
                            y3.o oVar5 = (y3.o) this.f2069f;
                            sSLSession.getCipherSuite();
                            Certificate[] localCertificates = sSLSession.getLocalCertificates();
                            if (localCertificates != null) {
                                c = 0;
                                Certificate certificate = localCertificates[0];
                            } else {
                                c = 0;
                            }
                            try {
                                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                                if (peerCertificates != null) {
                                    Certificate certificate2 = peerCertificates[c];
                                }
                            } catch (SSLPeerUnverifiedException e8) {
                                k0.f3216d.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e8);
                            }
                            oVar5.getClass();
                        }
                    }
                    return;
                } catch (z1 e9) {
                    e = e9;
                    kVar2 = kVar;
                    a4.a aVar2 = a4.a.INTERNAL_ERROR;
                    y1 y1Var = e.c;
                    Map map = y3.o.S;
                    ((y3.o) this.f2069f).u(0, aVar2, y1Var);
                    oVar = (y3.o) this.f2069f;
                    ((a4.k) oVar.f4340g).getClass();
                    nVar = new y3.n(oVar, new a4.i(kVar2));
                    oVar.f4352t = nVar;
                    return;
                } catch (Exception e10) {
                    e = e10;
                    kVar2 = kVar;
                    ((y3.o) this.f2069f).r(e);
                    oVar = (y3.o) this.f2069f;
                    ((a4.k) oVar.f4340g).getClass();
                    nVar = new y3.n(oVar, new a4.i(kVar2));
                    oVar.f4352t = nVar;
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    kVar2 = kVar;
                    y3.o oVar6 = (y3.o) this.f2069f;
                    ((a4.k) oVar6.f4340g).getClass();
                    oVar6.f4352t = new y3.n(oVar6, new a4.i(kVar2));
                    throw th;
                }
            default:
                e4.v vVar = (e4.v) this.f2069f;
                vVar.f1174l = Long.valueOf(((r4) vVar.f1171i).a());
                for (e4.l lVar : ((e4.v) this.f2069f).f1168f.c.values()) {
                    lVar.c.k();
                    h1 h1Var = lVar.f1142b;
                    lVar.f1142b = lVar.c;
                    lVar.c = h1Var;
                }
                e4.o oVar7 = (e4.o) this.f2067d;
                v3.f fVar = (v3.f) this.f2068e;
                h1.f fVar2 = h1.h.f1385d;
                ?? obj6 = new Object();
                m2.d0.i("initialCapacity", 4);
                obj6.f1378d = new Object[4];
                obj6.f1379e = 0;
                if (oVar7.f1151e != null) {
                    obj6.u(new e4.n(oVar7, fVar, 1));
                }
                if (oVar7.f1152f != null) {
                    obj6.u(new e4.n(oVar7, fVar, 0));
                }
                obj6.f1380f = true;
                h1.f listIterator = h1.h.l(obj6.f1379e, obj6.f1378d).listIterator(0);
                while (listIterator.hasNext()) {
                    e4.v vVar2 = (e4.v) this.f2069f;
                    e4.m mVar = vVar2.f1168f;
                    long longValue = vVar2.f1174l.longValue();
                    e4.n nVar2 = (e4.n) ((e4.u) listIterator.next());
                    int i8 = nVar2.f1146a;
                    v3.f fVar3 = nVar2.c;
                    e4.o oVar8 = nVar2.f1147b;
                    switch (i8) {
                        case 0:
                            ArrayList h5 = e4.v.h(mVar, oVar8.f1152f.f1219d.intValue());
                            int size = h5.size();
                            f.a aVar3 = oVar8.f1152f;
                            if (size >= aVar3.c.intValue() && h5.size() != 0) {
                                Iterator it3 = h5.iterator();
                                while (it3.hasNext()) {
                                    e4.l lVar2 = (e4.l) it3.next();
                                    if (mVar.b() >= oVar8.f1150d.intValue()) {
                                        break;
                                    } else if (lVar2.c() >= aVar3.f1219d.intValue()) {
                                        if (((AtomicLong) lVar2.c.c).get() / lVar2.c() > aVar3.f1217a.intValue() / 100.0d) {
                                            oVar2 = oVar8;
                                            it = it3;
                                            fVar3.i(1, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", lVar2, Double.valueOf(((AtomicLong) lVar2.c.c).get() / lVar2.c()));
                                            if (new Random().nextInt(100) < aVar3.f1218b.intValue()) {
                                                lVar2.b(longValue);
                                            }
                                        } else {
                                            oVar2 = oVar8;
                                            it = it3;
                                        }
                                        oVar8 = oVar2;
                                        it3 = it;
                                    }
                                }
                                break;
                            }
                            break;
                        default:
                            ArrayList h6 = e4.v.h(mVar, oVar8.f1151e.f1219d.intValue());
                            int size2 = h6.size();
                            f.a aVar4 = oVar8.f1151e;
                            if (size2 >= aVar4.c.intValue() && h6.size() != 0) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it4 = h6.iterator();
                                while (it4.hasNext()) {
                                    arrayList.add(Double.valueOf(((e4.l) it4.next()).f()));
                                }
                                Iterator it5 = arrayList.iterator();
                                double d6 = 0.0d;
                                double d7 = 0.0d;
                                while (it5.hasNext()) {
                                    d7 = ((Double) it5.next()).doubleValue() + d7;
                                }
                                double size3 = d7 / arrayList.size();
                                Iterator it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    double doubleValue = ((Double) it6.next()).doubleValue() - size3;
                                    d6 = (doubleValue * doubleValue) + d6;
                                }
                                double sqrt = Math.sqrt(d6 / arrayList.size());
                                double intValue = size3 - ((aVar4.f1217a.intValue() / 1000.0f) * sqrt);
                                Iterator it7 = h6.iterator();
                                while (it7.hasNext()) {
                                    e4.l lVar3 = (e4.l) it7.next();
                                    if (mVar.b() >= oVar8.f1150d.intValue()) {
                                        break;
                                    }
                                    if (lVar3.f() < intValue) {
                                        it2 = it7;
                                        fVar3.i(1, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", lVar3, Double.valueOf(lVar3.f()), Double.valueOf(size3), Double.valueOf(sqrt), Double.valueOf(intValue));
                                        if (new Random().nextInt(100) < aVar4.f1218b.intValue()) {
                                            lVar3.b(longValue);
                                        }
                                    } else {
                                        it2 = it7;
                                    }
                                    it7 = it2;
                                }
                                break;
                            }
                            break;
                    }
                }
                e4.v vVar3 = (e4.v) this.f2069f;
                e4.m mVar2 = vVar3.f1168f;
                Long l5 = vVar3.f1174l;
                for (e4.l lVar4 : mVar2.c.values()) {
                    if (!lVar4.e()) {
                        int i9 = lVar4.f1144e;
                        lVar4.f1144e = i9 == 0 ? 0 : i9 - 1;
                    }
                    if (lVar4.e()) {
                        if (l5.longValue() > Math.min(lVar4.f1141a.f1149b.longValue() * lVar4.f1144e, Math.max(lVar4.f1141a.f1149b.longValue(), lVar4.f1141a.c.longValue())) + lVar4.f1143d.longValue()) {
                            lVar4.g();
                        }
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.c) {
            case 2:
                return ((Runnable) this.f2068e).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }
}
