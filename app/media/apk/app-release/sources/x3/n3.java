package x3;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class n3 extends v3.a1 implements v3.m0 {

    /* renamed from: d0  reason: collision with root package name */
    public static final Logger f3887d0 = Logger.getLogger(n3.class.getName());

    /* renamed from: e0  reason: collision with root package name */
    public static final Pattern f3888e0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* renamed from: f0  reason: collision with root package name */
    public static final v3.y1 f3889f0;

    /* renamed from: g0  reason: collision with root package name */
    public static final v3.y1 f3890g0;

    /* renamed from: h0  reason: collision with root package name */
    public static final v3.y1 f3891h0;
    public static final u3 i0;

    /* renamed from: j0  reason: collision with root package name */
    public static final v2 f3892j0;

    /* renamed from: k0  reason: collision with root package name */
    public static final v3.h f3893k0;
    public final HashSet A;
    public Collection B;
    public final Object C;
    public final HashSet D;
    public final a1 E;
    public final q.w F;
    public final AtomicBoolean G;
    public boolean H;
    public boolean I;
    public volatile boolean J;
    public final CountDownLatch K;
    public final x2 L;
    public final z M;
    public final c0 N;
    public final a0 O;
    public final v3.k0 P;
    public final k3 Q;
    public u3 R;
    public boolean S;
    public final boolean T;
    public final q U;
    public final long V;
    public final long W;
    public final boolean X;
    public final v0.j Y;
    public final a2 Z;

    /* renamed from: a  reason: collision with root package name */
    public final v3.n0 f3894a;

    /* renamed from: a0  reason: collision with root package name */
    public final r0 f3895a0;

    /* renamed from: b  reason: collision with root package name */
    public final String f3896b;

    /* renamed from: b0  reason: collision with root package name */
    public final e3.d f3897b0;
    public final v3.r1 c;

    /* renamed from: c0  reason: collision with root package name */
    public int f3898c0;

    /* renamed from: d  reason: collision with root package name */
    public final x1.g f3899d;

    /* renamed from: e  reason: collision with root package name */
    public final u f3900e;

    /* renamed from: f  reason: collision with root package name */
    public final y f3901f;

    /* renamed from: g  reason: collision with root package name */
    public final l3 f3902g;

    /* renamed from: h  reason: collision with root package name */
    public final Executor f3903h;

    /* renamed from: i  reason: collision with root package name */
    public final d6 f3904i;

    /* renamed from: j  reason: collision with root package name */
    public final d3 f3905j;

    /* renamed from: k  reason: collision with root package name */
    public final d3 f3906k;

    /* renamed from: l  reason: collision with root package name */
    public final j6 f3907l;

    /* renamed from: m  reason: collision with root package name */
    public final v3.d2 f3908m;

    /* renamed from: n  reason: collision with root package name */
    public final v3.a0 f3909n;

    /* renamed from: o  reason: collision with root package name */
    public final v3.s f3910o;
    public final g1.j p;

    /* renamed from: q  reason: collision with root package name */
    public final long f3911q;

    /* renamed from: r  reason: collision with root package name */
    public final r0 f3912r;

    /* renamed from: s  reason: collision with root package name */
    public final v3.x0 f3913s;

    /* renamed from: t  reason: collision with root package name */
    public final v3.g0 f3914t;

    /* renamed from: u  reason: collision with root package name */
    public final ArrayList f3915u;

    /* renamed from: v  reason: collision with root package name */
    public o1 f3916v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3917w;

    /* renamed from: x  reason: collision with root package name */
    public e3 f3918x;

    /* renamed from: y  reason: collision with root package name */
    public volatile v3.u0 f3919y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f3920z;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, x3.v2] */
    /* JADX WARN: Type inference failed for: r0v9, types: [v3.h, java.lang.Object] */
    static {
        v3.y1 y1Var = v3.y1.f3324n;
        f3889f0 = y1Var.g("Channel shutdownNow invoked");
        f3890g0 = y1Var.g("Channel shutdown invoked");
        f3891h0 = y1Var.g("Subchannel shutdown invoked");
        i0 = new u3(null, new HashMap(), new HashMap(), null, null, null);
        f3892j0 = new Object();
        f3893k0 = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, e3.d] */
    /* JADX WARN: Type inference failed for: r4v1, types: [x3.r0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [x3.r0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, q.w] */
    /* JADX WARN: Type inference failed for: r5v25, types: [v3.i] */
    public n3(p3 p3Var, y3.h hVar, v3.x0 x0Var, d6 d6Var, a.a aVar, ArrayList arrayList) {
        boolean z5;
        r4 r4Var = j6.f3808a;
        v3.d2 d2Var = new v3.d2(new z2(0, this));
        this.f3908m = d2Var;
        ?? obj = new Object();
        obj.f3989b = new ArrayList();
        obj.f3988a = v3.t.f3272f;
        this.f3912r = obj;
        this.A = new HashSet(16, 0.75f);
        this.C = new Object();
        this.D = new HashSet(1, 0.75f);
        ?? obj2 = new Object();
        obj2.f2503d = this;
        obj2.f2501a = new Object();
        obj2.f2502b = new HashSet();
        this.F = obj2;
        this.G = new AtomicBoolean(false);
        this.K = new CountDownLatch(1);
        this.f3898c0 = 1;
        this.R = i0;
        this.S = false;
        this.U = new q(1);
        this.Y = v3.y.f3308f;
        c3 c3Var = new c3(this);
        this.Z = new a2(this);
        ?? obj3 = new Object();
        obj3.f3989b = this;
        this.f3895a0 = obj3;
        String str = p3Var.f3955f;
        m2.d0.j(str, "target");
        this.f3896b = str;
        v3.n0 n0Var = new v3.n0("Channel", str, v3.n0.f3230d.incrementAndGet());
        this.f3894a = n0Var;
        this.f3907l = r4Var;
        d6 d6Var2 = p3Var.f3951a;
        m2.d0.j(d6Var2, "executorPool");
        this.f3904i = d6Var2;
        Executor executor = (Executor) c6.a(d6Var2.f3667a);
        m2.d0.j(executor, "executor");
        this.f3903h = executor;
        d6 d6Var3 = p3Var.f3952b;
        m2.d0.j(d6Var3, "offloadExecutorPool");
        d3 d3Var = new d3(d6Var3);
        this.f3906k = d3Var;
        this.f3901f = new y(hVar, d3Var);
        l3 l3Var = new l3(hVar.m());
        this.f3902g = l3Var;
        c0 c0Var = new c0(n0Var, r4Var.a(), a2.l.n("Channel for '", str, "'"));
        this.N = c0Var;
        a0 a0Var = new a0(c0Var, r4Var);
        this.O = a0Var;
        s4 s4Var = t1.f4038m;
        boolean z6 = p3Var.f3964o;
        this.X = z6;
        u uVar = new u(p3Var.f3956g);
        this.f3900e = uVar;
        v3.r1 r1Var = p3Var.f3953d;
        this.c = r1Var;
        t5 t5Var = new t5(z6, p3Var.f3960k, p3Var.f3961l, uVar);
        Integer valueOf = Integer.valueOf(p3Var.f3972x.e());
        s4Var.getClass();
        x1.g gVar = new x1.g(valueOf, s4Var, d2Var, t5Var, l3Var, a0Var, d3Var, null, 0);
        this.f3899d = gVar;
        this.f3916v = E(str, r1Var, gVar, hVar.K());
        this.f3905j = new d3(d6Var);
        a1 a1Var = new a1(executor, d2Var);
        this.E = a1Var;
        a1Var.d(c3Var);
        this.f3913s = x0Var;
        this.T = p3Var.f3965q;
        k3 k3Var = new k3(this, this.f3916v.g());
        this.Q = k3Var;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a2.l.u(it.next());
            k3Var = new v3.i(k3Var);
        }
        this.f3914t = k3Var;
        this.f3915u = new ArrayList(p3Var.f3954e);
        m2.d0.j(aVar, "stopwatchSupplier");
        this.p = aVar;
        long j5 = p3Var.f3959j;
        if (j5 != -1) {
            if (j5 >= p3.A) {
                z5 = true;
            } else {
                z5 = false;
            }
            m2.d0.f(z5, "invalid idleTimeoutMillis %s", j5);
            j5 = p3Var.f3959j;
        }
        this.f3911q = j5;
        w2 w2Var = new w2(this);
        v3.d2 d2Var2 = this.f3908m;
        ScheduledExecutorService m5 = this.f3901f.c.m();
        g1.i iVar = (g1.i) aVar.get();
        ?? obj4 = new Object();
        obj4.f1109e = w2Var;
        obj4.f1108d = d2Var2;
        obj4.c = m5;
        obj4.f1110f = iVar;
        iVar.b();
        this.f3897b0 = obj4;
        v3.a0 a0Var2 = p3Var.f3957h;
        m2.d0.j(a0Var2, "decompressorRegistry");
        this.f3909n = a0Var2;
        v3.s sVar = p3Var.f3958i;
        m2.d0.j(sVar, "compressorRegistry");
        this.f3910o = sVar;
        this.W = p3Var.f3962m;
        this.V = p3Var.f3963n;
        this.L = new x2(this);
        this.M = new z(r4Var);
        v3.k0 k0Var = p3Var.p;
        k0Var.getClass();
        this.P = k0Var;
        v3.m0 m0Var = (v3.m0) k0Var.f3218a.put(Long.valueOf(b().c), this);
        if (!this.T) {
            this.S = true;
        }
    }

    public static void A(n3 n3Var) {
        if (n3Var.H) {
            Iterator it = n3Var.A.iterator();
            while (it.hasNext()) {
                l2 l2Var = (l2) it.next();
                l2Var.getClass();
                v3.y1 y1Var = f3889f0;
                c2 c2Var = new c2(l2Var, y1Var, 0);
                v3.d2 d2Var = l2Var.f3845l;
                d2Var.execute(c2Var);
                d2Var.execute(new c2(l2Var, y1Var, 1));
            }
            Iterator it2 = n3Var.D.iterator();
            if (it2.hasNext()) {
                a2.l.u(it2.next());
                throw null;
            }
        }
    }

    public static void B(n3 n3Var) {
        if (!n3Var.J && n3Var.G.get() && n3Var.A.isEmpty() && n3Var.D.isEmpty()) {
            n3Var.O.h(2, "Terminated");
            v3.m0 m0Var = (v3.m0) n3Var.P.f3218a.remove(Long.valueOf(n3Var.b().c));
            d6 d6Var = n3Var.f3904i;
            c6.b(d6Var.f3667a, n3Var.f3903h);
            d3 d3Var = n3Var.f3905j;
            synchronized (d3Var) {
                Executor executor = d3Var.f3654d;
                if (executor != null) {
                    c6.b(d3Var.c.f3667a, executor);
                    d3Var.f3654d = null;
                }
            }
            n3Var.f3906k.a();
            n3Var.f3901f.close();
            n3Var.J = true;
            n3Var.K.countDown();
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, g1.i] */
    public static o1 E(String str, v3.r1 r1Var, x1.g gVar, Collection collection) {
        URI uri;
        v3.q1 q1Var;
        String str2;
        String str3;
        String str4;
        StringBuilder sb = new StringBuilder();
        h1 h1Var = null;
        try {
            uri = new URI(str);
        } catch (URISyntaxException e6) {
            sb.append(e6.getMessage());
            uri = null;
        }
        if (uri != null) {
            q1Var = r1Var.b(uri.getScheme());
        } else {
            q1Var = null;
        }
        if (q1Var == null && !f3888e0.matcher(str).matches()) {
            try {
                synchronized (r1Var) {
                    str4 = r1Var.f3262a;
                }
                uri = new URI(str4, "", "/" + str, null);
                q1Var = r1Var.b(uri.getScheme());
            } catch (URISyntaxException e7) {
                throw new IllegalArgumentException(e7);
            }
        }
        if (q1Var == null) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (sb.length() > 0) {
                str3 = " (" + ((Object) sb) + ")";
            } else {
                str3 = "";
            }
            objArr[1] = str3;
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", objArr));
        } else if (collection != null && !collection.containsAll(q1Var.W())) {
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        } else {
            if ("dns".equals(uri.getScheme())) {
                String path = uri.getPath();
                m2.d0.j(path, "targetPath");
                m2.d0.g(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
                String substring = path.substring(1);
                uri.getAuthority();
                h1Var = new h1(substring, gVar, t1.p, new Object(), i1.f3777a);
            }
            if (h1Var != null) {
                v3.x0 x0Var = new v3.x0(11);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) gVar.f3422f;
                if (scheduledExecutorService != null) {
                    v3.d2 d2Var = (v3.d2) gVar.f3420d;
                    return new s5(h1Var, new v(x0Var, scheduledExecutorService, d2Var), d2Var);
                }
                throw new IllegalStateException("ScheduledExecutorService not set in Builder");
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = str;
            if (sb.length() > 0) {
                str2 = " (" + ((Object) sb) + ")";
            } else {
                str2 = "";
            }
            objArr2[1] = str2;
            throw new IllegalArgumentException(String.format("cannot create a NameResolver for %s%s", objArr2));
        }
    }

    public static void z(n3 n3Var) {
        n3Var.H(true);
        a1 a1Var = n3Var.E;
        a1Var.j(null);
        n3Var.O.h(2, "Entering IDLE state");
        n3Var.f3912r.b(v3.t.f3272f);
        Object[] objArr = {n3Var.C, a1Var};
        a2 a2Var = n3Var.Z;
        a2Var.getClass();
        for (int i5 = 0; i5 < 2; i5++) {
            if (((Set) a2Var.f2465a).contains(objArr[i5])) {
                n3Var.D();
                return;
            }
        }
    }

    public final void C(boolean z5) {
        ScheduledFuture scheduledFuture;
        e3.d dVar = this.f3897b0;
        dVar.f1107b = false;
        if (z5 && (scheduledFuture = (ScheduledFuture) dVar.f1111g) != null) {
            scheduledFuture.cancel(false);
            dVar.f1111g = null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, q.w] */
    public final void D() {
        this.f3908m.d();
        if (!this.G.get() && !this.f3920z) {
            if (!((Set) this.Z.f2465a).isEmpty()) {
                C(false);
            } else {
                F();
            }
            if (this.f3918x != null) {
                return;
            }
            this.O.h(2, "Exiting idle mode");
            e3 e3Var = new e3(this);
            u uVar = this.f3900e;
            uVar.getClass();
            ?? obj = new Object();
            obj.f2503d = uVar;
            obj.f2501a = e3Var;
            v3.z0 z0Var = uVar.f4048a;
            String str = uVar.f4049b;
            v3.y0 c = z0Var.c(str);
            obj.c = c;
            if (c != null) {
                obj.f2502b = c.v(e3Var);
                e3Var.f3683a = obj;
                this.f3918x = e3Var;
                this.f3916v.q(new f3(this, e3Var, this.f3916v));
                this.f3917w = true;
                return;
            }
            throw new IllegalStateException(a2.l.n("Could not find policy '", str, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
        }
    }

    public final void F() {
        long j5 = this.f3911q;
        if (j5 == -1) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        e3.d dVar = this.f3897b0;
        dVar.getClass();
        long nanos = timeUnit.toNanos(j5);
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long a6 = ((g1.i) dVar.f1110f).a(timeUnit2) + nanos;
        dVar.f1107b = true;
        if (a6 - dVar.f1106a < 0 || ((ScheduledFuture) dVar.f1111g) == null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) dVar.f1111g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            dVar.f1111g = ((ScheduledExecutorService) dVar.c).schedule(new y4(dVar, 1, 0), nanos, timeUnit2);
        }
        dVar.f1106a = a6;
    }

    public final void G() {
        this.O.h(1, "shutdown() called");
        if (!this.G.compareAndSet(false, true)) {
            return;
        }
        w2 w2Var = new w2(this, 3);
        v3.d2 d2Var = this.f3908m;
        d2Var.execute(w2Var);
        k3 k3Var = this.Q;
        k3Var.f3817d.f3908m.execute(new h3(k3Var, 0));
        d2Var.execute(new w2(this, 0));
    }

    public final void H(boolean z5) {
        boolean z6;
        this.f3908m.d();
        if (z5) {
            m2.d0.n("nameResolver is not started", this.f3917w);
            if (this.f3918x != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            m2.d0.n("lbHelper is null", z6);
        }
        o1 o1Var = this.f3916v;
        if (o1Var != null) {
            o1Var.p();
            this.f3917w = false;
            if (z5) {
                this.f3916v = E(this.f3896b, this.c, this.f3899d, this.f3901f.c.K());
            } else {
                this.f3916v = null;
            }
        }
        e3 e3Var = this.f3918x;
        if (e3Var != null) {
            q.w wVar = e3Var.f3683a;
            ((v3.w0) wVar.f2502b).f();
            wVar.f2502b = null;
            this.f3918x = null;
        }
        this.f3919y = null;
    }

    @Override // v3.m0
    public final v3.n0 b() {
        return this.f3894a;
    }

    @Override // v3.g0
    public final String i() {
        return this.f3914t.i();
    }

    @Override // v3.g0
    public final v3.g o(v3.n1 n1Var, v3.e eVar) {
        return this.f3914t.o(n1Var, eVar);
    }

    @Override // v3.a1
    public final boolean t(long j5, TimeUnit timeUnit) {
        return this.K.await(j5, timeUnit);
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.a(this.f3894a.c, "logId");
        C.b(this.f3896b, "target");
        return C.toString();
    }

    @Override // v3.a1
    public final void u() {
        this.f3908m.execute(new w2(this, 1));
    }

    @Override // v3.a1
    public final v3.t v() {
        v3.t tVar = (v3.t) this.f3912r.f3988a;
        if (tVar != null) {
            if (tVar == v3.t.f3272f) {
                this.f3908m.execute(new w2(this, 2));
            }
            return tVar;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    @Override // v3.a1
    public final void w(v3.t tVar, d2.t tVar2) {
        this.f3908m.execute(new n0.e0(this, tVar2, tVar, 5));
    }

    @Override // v3.a1
    public final /* bridge */ /* synthetic */ v3.a1 x() {
        G();
        return this;
    }

    @Override // v3.a1
    public final v3.a1 y() {
        this.O.h(1, "shutdownNow() called");
        G();
        k3 k3Var = this.Q;
        k3Var.f3817d.f3908m.execute(new h3(k3Var, 1));
        this.f3908m.execute(new w2(this, 4));
        return this;
    }
}
