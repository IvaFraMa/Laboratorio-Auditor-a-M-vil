package x3;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class a3 implements i0 {
    public static final v3.e1 E;
    public static final v3.e1 F;
    public static final v3.y1 G;
    public static final Random H;
    public final /* synthetic */ v3.n1 A;
    public final /* synthetic */ v3.e B;
    public final /* synthetic */ v3.x C;
    public final /* synthetic */ r0 D;

    /* renamed from: a  reason: collision with root package name */
    public final v3.n1 f3581a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3582b;
    public final v3.d2 c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f3583d;

    /* renamed from: e  reason: collision with root package name */
    public final v3.j1 f3584e;

    /* renamed from: f  reason: collision with root package name */
    public final o5 f3585f;

    /* renamed from: g  reason: collision with root package name */
    public final v1 f3586g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3587h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f3588i;

    /* renamed from: j  reason: collision with root package name */
    public final q f3589j;

    /* renamed from: k  reason: collision with root package name */
    public final long f3590k;

    /* renamed from: l  reason: collision with root package name */
    public final long f3591l;

    /* renamed from: m  reason: collision with root package name */
    public final n5 f3592m;

    /* renamed from: n  reason: collision with root package name */
    public final w f3593n;

    /* renamed from: o  reason: collision with root package name */
    public volatile i5 f3594o;
    public final AtomicBoolean p;

    /* renamed from: q  reason: collision with root package name */
    public final AtomicInteger f3595q;

    /* renamed from: r  reason: collision with root package name */
    public final AtomicInteger f3596r;

    /* renamed from: s  reason: collision with root package name */
    public k f3597s;

    /* renamed from: t  reason: collision with root package name */
    public long f3598t;

    /* renamed from: u  reason: collision with root package name */
    public k0 f3599u;

    /* renamed from: v  reason: collision with root package name */
    public o0.h0 f3600v;

    /* renamed from: w  reason: collision with root package name */
    public o0.h0 f3601w;

    /* renamed from: x  reason: collision with root package name */
    public long f3602x;

    /* renamed from: y  reason: collision with root package name */
    public v3.y1 f3603y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f3604z;

    static {
        a.a aVar = v3.j1.f3209d;
        BitSet bitSet = v3.g1.f3193d;
        E = new v3.e1("grpc-previous-rpc-attempts", aVar);
        F = new v3.e1("grpc-retry-pushback-ms", aVar);
        G = v3.y1.f3316f.g("Stream thrown away because RetriableStream committed");
        H = new Random();
    }

    public a3(r0 r0Var, v3.n1 n1Var, v3.j1 j1Var, v3.e eVar, o5 o5Var, v1 v1Var, v3.x xVar) {
        boolean z5;
        this.D = r0Var;
        this.A = n1Var;
        this.B = eVar;
        this.C = xVar;
        n3 n3Var = (n3) r0Var.f3989b;
        q qVar = n3Var.U;
        long j5 = n3Var.V;
        long j6 = n3Var.W;
        n3Var.getClass();
        Executor executor = eVar.f3178b;
        executor = executor == null ? n3Var.f3903h : executor;
        ScheduledExecutorService m5 = ((n3) r0Var.f3989b).f3901f.c.m();
        n5 n5Var = (n5) r0Var.f3988a;
        this.c = new v3.d2(new z2(1, this));
        this.f3588i = new Object();
        this.f3593n = new w();
        this.f3594o = new i5(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
        this.p = new AtomicBoolean();
        this.f3595q = new AtomicInteger();
        this.f3596r = new AtomicInteger();
        this.f3581a = n1Var;
        this.f3589j = qVar;
        this.f3590k = j5;
        this.f3591l = j6;
        this.f3582b = executor;
        this.f3583d = m5;
        this.f3584e = j1Var;
        this.f3585f = o5Var;
        if (o5Var != null) {
            this.f3602x = o5Var.f3942b;
        }
        this.f3586g = v1Var;
        if (o5Var != null && v1Var != null) {
            z5 = false;
        } else {
            z5 = true;
        }
        m2.d0.d("Should not provide both retryPolicy and hedgingPolicy", z5);
        this.f3587h = v1Var != null;
        this.f3592m = n5Var;
    }

    public static void p(a3 a3Var, Integer num) {
        a3Var.getClass();
        if (num != null) {
            if (num.intValue() < 0) {
                a3Var.u();
                return;
            }
            synchronized (a3Var.f3588i) {
                try {
                    o0.h0 h0Var = a3Var.f3601w;
                    if (h0Var != null) {
                        h0Var.c = true;
                        Future future = (Future) h0Var.f2252e;
                        o0.h0 h0Var2 = new o0.h0(a3Var.f3588i);
                        a3Var.f3601w = h0Var2;
                        if (future != null) {
                            future.cancel(false);
                        }
                        h0Var2.O(a3Var.f3583d.schedule(new y1(a3Var, 25, h0Var2), num.intValue(), TimeUnit.MILLISECONDS));
                    }
                } finally {
                }
            }
        }
    }

    @Override // x3.g6
    public final void a(int i5) {
        i5 i5Var = this.f3594o;
        if (i5Var.f3781a) {
            i5Var.f3785f.f3880a.a(i5);
        } else {
            s(new c5(i5, 2));
        }
    }

    @Override // x3.i0
    public final void b(int i5) {
        s(new c5(i5, 1));
    }

    @Override // x3.g6
    public final void c(v3.o oVar) {
        s(new z4(this, oVar, 1));
    }

    @Override // x3.i0
    public final void d(int i5) {
        s(new c5(i5, 0));
    }

    @Override // x3.g6
    public final boolean e() {
        for (m5 m5Var : this.f3594o.c) {
            if (m5Var.f3880a.e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [x3.i0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, v3.j1] */
    @Override // x3.i0
    public final void f(v3.y1 y1Var) {
        m5 m5Var;
        m5 m5Var2 = new m5(0);
        m5Var2.f3880a = new Object();
        j0.b q3 = q(m5Var2);
        if (q3 != null) {
            synchronized (this.f3588i) {
                this.f3594o = this.f3594o.e(m5Var2);
            }
            q3.run();
            x(y1Var, j0.c, new Object());
            return;
        }
        synchronized (this.f3588i) {
            try {
                if (this.f3594o.c.contains(this.f3594o.f3785f)) {
                    m5Var = this.f3594o.f3785f;
                } else {
                    this.f3603y = y1Var;
                    m5Var = null;
                }
                i5 i5Var = this.f3594o;
                this.f3594o = new i5(i5Var.f3782b, i5Var.c, i5Var.f3783d, i5Var.f3785f, true, i5Var.f3781a, i5Var.f3787h, i5Var.f3784e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m5Var != null) {
            m5Var.f3880a.f(y1Var);
        }
    }

    @Override // x3.g6
    public final void flush() {
        i5 i5Var = this.f3594o;
        if (i5Var.f3781a) {
            i5Var.f3785f.f3880a.flush();
        } else {
            s(new a5(0));
        }
    }

    @Override // x3.g6
    public final void g(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // x3.i0
    public final void h(String str) {
        s(new z4(this, str, 0));
    }

    @Override // x3.i0
    public final void i(v3.a0 a0Var) {
        s(new z4(this, a0Var, 3));
    }

    @Override // x3.i0
    public final void j(v3.y yVar) {
        s(new z4(this, yVar, 2));
    }

    @Override // x3.i0
    public final void k(k0 k0Var) {
        o0.h0 h0Var;
        n5 n5Var;
        this.f3599u = k0Var;
        v3.y1 w5 = w();
        if (w5 != null) {
            f(w5);
            return;
        }
        synchronized (this.f3588i) {
            this.f3594o.f3782b.add(new h5(this));
        }
        m5 r5 = r(0, false);
        if (r5 != null) {
            if (this.f3587h) {
                synchronized (this.f3588i) {
                    try {
                        this.f3594o = this.f3594o.a(r5);
                        if (v(this.f3594o) && ((n5Var = this.f3592m) == null || n5Var.f3925d.get() > n5Var.f3924b)) {
                            h0Var = new o0.h0(this.f3588i);
                            this.f3601w = h0Var;
                        } else {
                            h0Var = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (h0Var != null) {
                    h0Var.O(this.f3583d.schedule(new y1(this, 25, h0Var), this.f3586g.f4078b, TimeUnit.NANOSECONDS));
                }
            }
            t(r5);
        }
    }

    @Override // x3.g6
    public final void l() {
        s(new a5(2));
    }

    @Override // x3.i0
    public final void m() {
        s(new a5(1));
    }

    @Override // x3.i0
    public final void n(w wVar) {
        i5 i5Var;
        w wVar2;
        String str;
        synchronized (this.f3588i) {
            wVar.c(this.f3593n, "closed");
            i5Var = this.f3594o;
        }
        if (i5Var.f3785f != null) {
            wVar2 = new w();
            i5Var.f3785f.f3880a.n(wVar2);
            str = "committed";
        } else {
            wVar2 = new w();
            for (m5 m5Var : i5Var.c) {
                w wVar3 = new w();
                m5Var.f3880a.n(wVar3);
                wVar2.b(wVar3);
            }
            str = "open";
        }
        wVar.c(wVar2, str);
    }

    @Override // x3.i0
    public final void o(boolean z5) {
        s(new b5(z5));
    }

    public final j0.b q(m5 m5Var) {
        boolean z5;
        Collection emptyList;
        List list;
        boolean z6;
        Future future;
        Future future2;
        synchronized (this.f3588i) {
            try {
                if (this.f3594o.f3785f != null) {
                    return null;
                }
                Collection collection = this.f3594o.c;
                i5 i5Var = this.f3594o;
                if (i5Var.f3785f == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m2.d0.n("Already committed", z5);
                if (i5Var.c.contains(m5Var)) {
                    list = null;
                    emptyList = Collections.singleton(m5Var);
                    z6 = true;
                } else {
                    emptyList = Collections.emptyList();
                    list = i5Var.f3782b;
                    z6 = false;
                }
                this.f3594o = new i5(list, emptyList, i5Var.f3783d, m5Var, i5Var.f3786g, z6, i5Var.f3787h, i5Var.f3784e);
                this.f3589j.f3974a.addAndGet(-this.f3598t);
                o0.h0 h0Var = this.f3600v;
                if (h0Var != null) {
                    h0Var.c = true;
                    this.f3600v = null;
                    future = (Future) h0Var.f2252e;
                } else {
                    future = null;
                }
                o0.h0 h0Var2 = this.f3601w;
                if (h0Var2 != null) {
                    h0Var2.c = true;
                    future2 = (Future) h0Var2.f2252e;
                    this.f3601w = null;
                } else {
                    future2 = null;
                }
                return new j0.b(this, collection, m5Var, future, future2, 1);
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, v3.j1] */
    public final m5 r(int i5, boolean z5) {
        AtomicInteger atomicInteger;
        int i6;
        do {
            atomicInteger = this.f3596r;
            i6 = atomicInteger.get();
            if (i6 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i6, i6 + 1));
        m5 m5Var = new m5(i5);
        d5 d5Var = new d5(new f5(this, m5Var));
        ?? obj = new Object();
        obj.d(this.f3584e);
        if (i5 > 0) {
            obj.f(E, String.valueOf(i5));
        }
        v3.e eVar = this.B;
        eVar.getClass();
        List list = eVar.f3182g;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(d5Var);
        v3.d b6 = v3.e.b(eVar);
        b6.f3167g = Collections.unmodifiableList(arrayList);
        v3.e eVar2 = new v3.e(b6);
        v3.l[] c = t1.c(eVar2, obj, i5, z5);
        v3.n1 n1Var = this.A;
        l0 a6 = this.D.a(new q4(n1Var, obj, eVar2));
        v3.x xVar = this.C;
        v3.x a7 = xVar.a();
        try {
            i0 g5 = a6.g(n1Var, obj, eVar2, c);
            xVar.c(a7);
            m5Var.f3880a = g5;
            return m5Var;
        } catch (Throwable th) {
            xVar.c(a7);
            throw th;
        }
    }

    public final void s(e5 e5Var) {
        Collection<m5> collection;
        synchronized (this.f3588i) {
            try {
                if (!this.f3594o.f3781a) {
                    this.f3594o.f3782b.add(e5Var);
                }
                collection = this.f3594o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        for (m5 m5Var : collection) {
            e5Var.a(m5Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
        r8.c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
        if (r2 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        r9.f3880a.k(new x3.l5(r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
        r0 = r9.f3880a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
        if (r8.f3594o.f3785f != r9) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
        r9 = r8.f3603y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        r9 = x3.a3.G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
        r0.f(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        if (r0.hasNext() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0093, code lost:
        r4 = (x3.e5) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
        if ((r4 instanceof x3.h5) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a0, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
        r4 = r8.f3594o;
        r5 = r4.f3785f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
        if (r5 == r9) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ac, code lost:
        if (r4.f3786g == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(x3.m5 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r3 = r1
            r2 = 0
        L4:
            java.lang.Object r4 = r8.f3588i
            monitor-enter(r4)
            x3.i5 r5 = r8.f3594o     // Catch: java.lang.Throwable -> L11
            x3.m5 r6 = r5.f3785f     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L14
            if (r6 == r9) goto L14
        Lf:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L37
        L11:
            r9 = move-exception
            goto Lb1
        L14:
            boolean r6 = r5.f3786g     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L19
            goto Lf
        L19:
            java.util.List r6 = r5.f3782b     // Catch: java.lang.Throwable -> L11
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L11
            if (r0 != r6) goto L5c
            x3.i5 r0 = r5.e(r9)     // Catch: java.lang.Throwable -> L11
            r8.f3594o = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r8.e()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L2f
        L2d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L61
        L2f:
            x3.v0 r1 = new x3.v0     // Catch: java.lang.Throwable -> L11
            r0 = 10
            r1.<init>(r0, r8)     // Catch: java.lang.Throwable -> L11
            goto Lf
        L37:
            if (r1 == 0) goto L3f
            v3.d2 r9 = r8.c
            r9.execute(r1)
            goto L61
        L3f:
            if (r2 != 0) goto L4b
            x3.i0 r0 = r9.f3880a
            x3.l5 r1 = new x3.l5
            r1.<init>(r8, r9)
            r0.k(r1)
        L4b:
            x3.i0 r0 = r9.f3880a
            x3.i5 r1 = r8.f3594o
            x3.m5 r1 = r1.f3785f
            if (r1 != r9) goto L56
            v3.y1 r9 = r8.f3603y
            goto L58
        L56:
            v3.y1 r9 = x3.a3.G
        L58:
            r0.f(r9)
            goto L61
        L5c:
            boolean r6 = r9.f3881b     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L62
            goto L2d
        L61:
            return
        L62:
            int r6 = r0 + 128
            java.util.List r7 = r5.f3782b     // Catch: java.lang.Throwable -> L11
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L11
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L7c
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11
            java.util.List r5 = r5.f3782b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L11
            goto L88
        L7c:
            r3.clear()     // Catch: java.lang.Throwable -> L11
            java.util.List r5 = r5.f3782b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.addAll(r0)     // Catch: java.lang.Throwable -> L11
        L88:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            java.util.Iterator r0 = r3.iterator()
        L8d:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lae
            java.lang.Object r4 = r0.next()
            x3.e5 r4 = (x3.e5) r4
            r4.a(r9)
            boolean r4 = r4 instanceof x3.h5
            if (r4 == 0) goto La1
            r2 = 1
        La1:
            x3.i5 r4 = r8.f3594o
            x3.m5 r5 = r4.f3785f
            if (r5 == 0) goto Laa
            if (r5 == r9) goto Laa
            goto Lae
        Laa:
            boolean r4 = r4.f3786g
            if (r4 == 0) goto L8d
        Lae:
            r0 = r6
            goto L4
        Lb1:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.a3.t(x3.m5):void");
    }

    public final void u() {
        Future future;
        synchronized (this.f3588i) {
            try {
                o0.h0 h0Var = this.f3601w;
                future = null;
                if (h0Var != null) {
                    h0Var.c = true;
                    this.f3601w = null;
                    future = (Future) h0Var.f2252e;
                }
                i5 i5Var = this.f3594o;
                if (!i5Var.f3787h) {
                    i5Var = new i5(i5Var.f3782b, i5Var.c, i5Var.f3783d, i5Var.f3785f, i5Var.f3786g, i5Var.f3781a, true, i5Var.f3784e);
                }
                this.f3594o = i5Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    public final boolean v(i5 i5Var) {
        if (i5Var.f3785f == null) {
            if (i5Var.f3784e < this.f3586g.f4077a && !i5Var.f3787h) {
                return true;
            }
        }
        return false;
    }

    public final v3.y1 w() {
        q.w wVar = ((n3) this.D.f3989b).F;
        synchronized (wVar.f2501a) {
            try {
                Object obj = wVar.c;
                if (((v3.y1) obj) != null) {
                    return (v3.y1) obj;
                }
                ((Collection) wVar.f2502b).add(this);
                return null;
            } finally {
            }
        }
    }

    public final void x(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        this.f3597s = new k(y1Var, j0Var, j1Var);
        if (this.f3596r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.c.execute(new a(this, y1Var, j0Var, j1Var, 2));
        }
    }

    public final void y(Object obj) {
        i5 i5Var = this.f3594o;
        if (i5Var.f3781a) {
            i5Var.f3785f.f3880a.g(this.f3581a.d(obj));
        } else {
            s(new z4(this, obj, 4));
        }
    }
}
