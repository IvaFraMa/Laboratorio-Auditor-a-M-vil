package y3;

import java.io.EOFException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import m2.d0;
import n0.e0;
import v3.h0;
import v3.j1;
import v3.m1;
import v3.n0;
import v3.n1;
import v3.y1;
import x3.a2;
import x3.f6;
import x3.i0;
import x3.j0;
import x3.l6;
import x3.p0;
import x3.q2;
import x3.r2;
import x3.r4;
import x3.s2;
import x3.t1;
import x3.v3;
import x3.x5;
import x3.z1;
/* loaded from: classes.dex */
public final class o implements p0, d, y {
    public static final Map S;
    public static final Logger T;
    public final SocketFactory A;
    public final SSLSocketFactory B;
    public final HostnameVerifier C;
    public int D;
    public final LinkedList E;
    public final z3.b F;
    public s2 G;
    public boolean H;
    public long I;
    public long J;
    public boolean K;
    public final Runnable L;
    public final int M;
    public final boolean N;
    public final l6 O;
    public final a2 P;
    public final h0 Q;
    public final int R;

    /* renamed from: a  reason: collision with root package name */
    public final InetSocketAddress f4335a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4336b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final Random f4337d;

    /* renamed from: e  reason: collision with root package name */
    public final g1.j f4338e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4339f;

    /* renamed from: g  reason: collision with root package name */
    public final a4.m f4340g;

    /* renamed from: h  reason: collision with root package name */
    public v3 f4341h;

    /* renamed from: i  reason: collision with root package name */
    public e f4342i;

    /* renamed from: j  reason: collision with root package name */
    public z f4343j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f4344k;

    /* renamed from: l  reason: collision with root package name */
    public final n0 f4345l;

    /* renamed from: m  reason: collision with root package name */
    public int f4346m;

    /* renamed from: n  reason: collision with root package name */
    public final HashMap f4347n;

    /* renamed from: o  reason: collision with root package name */
    public final Executor f4348o;
    public final x5 p;

    /* renamed from: q  reason: collision with root package name */
    public final ScheduledExecutorService f4349q;

    /* renamed from: r  reason: collision with root package name */
    public final int f4350r;

    /* renamed from: s  reason: collision with root package name */
    public int f4351s;

    /* renamed from: t  reason: collision with root package name */
    public n f4352t;

    /* renamed from: u  reason: collision with root package name */
    public v3.c f4353u;

    /* renamed from: v  reason: collision with root package name */
    public y1 f4354v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f4355w;

    /* renamed from: x  reason: collision with root package name */
    public z1 f4356x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f4357y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f4358z;

    static {
        EnumMap enumMap = new EnumMap(a4.a.class);
        a4.a aVar = a4.a.NO_ERROR;
        y1 y1Var = y1.f3323m;
        enumMap.put((EnumMap) aVar, (a4.a) y1Var.g("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) a4.a.PROTOCOL_ERROR, (a4.a) y1Var.g("Protocol error"));
        enumMap.put((EnumMap) a4.a.INTERNAL_ERROR, (a4.a) y1Var.g("Internal error"));
        enumMap.put((EnumMap) a4.a.FLOW_CONTROL_ERROR, (a4.a) y1Var.g("Flow control error"));
        enumMap.put((EnumMap) a4.a.STREAM_CLOSED, (a4.a) y1Var.g("Stream closed"));
        enumMap.put((EnumMap) a4.a.FRAME_TOO_LARGE, (a4.a) y1Var.g("Frame too large"));
        enumMap.put((EnumMap) a4.a.REFUSED_STREAM, (a4.a) y1.f3324n.g("Refused stream"));
        enumMap.put((EnumMap) a4.a.CANCEL, (a4.a) y1.f3316f.g("Cancelled"));
        enumMap.put((EnumMap) a4.a.COMPRESSION_ERROR, (a4.a) y1Var.g("Compression error"));
        enumMap.put((EnumMap) a4.a.CONNECT_ERROR, (a4.a) y1Var.g("Connect error"));
        enumMap.put((EnumMap) a4.a.ENHANCE_YOUR_CALM, (a4.a) y1.f3321k.g("Enhance your calm"));
        enumMap.put((EnumMap) a4.a.INADEQUATE_SECURITY, (a4.a) y1.f3319i.g("Inadequate security"));
        S = Collections.unmodifiableMap(enumMap);
        T = Logger.getLogger(o.class.getName());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, a4.m] */
    public o(h hVar, InetSocketAddress inetSocketAddress, String str, String str2, v3.c cVar, h0 h0Var, q.o oVar) {
        a.a aVar = t1.f4042r;
        ?? obj = new Object();
        this.f4337d = new Random();
        Object obj2 = new Object();
        this.f4344k = obj2;
        this.f4347n = new HashMap();
        this.D = 0;
        this.E = new LinkedList();
        this.P = new a2(this, 2);
        this.R = 30000;
        d0.j(inetSocketAddress, "address");
        this.f4335a = inetSocketAddress;
        this.f4336b = str;
        this.f4350r = hVar.f4298l;
        this.f4339f = hVar.p;
        Executor executor = hVar.f4290d;
        d0.j(executor, "executor");
        this.f4348o = executor;
        this.p = new x5(hVar.f4290d);
        ScheduledExecutorService scheduledExecutorService = hVar.f4292f;
        d0.j(scheduledExecutorService, "scheduledExecutorService");
        this.f4349q = scheduledExecutorService;
        this.f4346m = 3;
        SocketFactory socketFactory = hVar.f4294h;
        this.A = socketFactory == null ? SocketFactory.getDefault() : socketFactory;
        this.B = hVar.f4295i;
        this.C = hVar.f4296j;
        z3.b bVar = hVar.f4297k;
        d0.j(bVar, "connectionSpec");
        this.F = bVar;
        d0.j(aVar, "stopwatchFactory");
        this.f4338e = aVar;
        this.f4340g = obj;
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-okhttp/1.62.2");
        this.c = sb.toString();
        this.Q = h0Var;
        this.L = oVar;
        this.M = hVar.f4303r;
        hVar.f4293g.getClass();
        this.O = new l6();
        this.f4345l = n0.a(o.class, inetSocketAddress.toString());
        v3.c cVar2 = v3.c.f3155b;
        v3.b bVar2 = x3.n.f3884b;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(bVar2, cVar);
        for (Map.Entry entry : cVar2.f3156a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((v3.b) entry.getKey(), entry.getValue());
            }
        }
        this.f4353u = new v3.c(identityHashMap);
        this.N = hVar.f4304s;
        synchronized (obj2) {
        }
    }

    public static void h(o oVar, String str) {
        a4.a aVar = a4.a.PROTOCOL_ERROR;
        oVar.getClass();
        oVar.u(0, aVar, y(aVar).a(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d A[Catch: IOException -> 0x00b8, TryCatch #0 {IOException -> 0x00b8, blocks: (B:11:0x002b, B:13:0x0073, B:15:0x007b, B:21:0x008d, B:23:0x009d, B:29:0x00af, B:26:0x00a6, B:27:0x00ab, B:18:0x0084, B:19:0x0089, B:32:0x00bc, B:33:0x00ca, B:36:0x00d7, B:40:0x00e1, B:42:0x00e5, B:48:0x010f, B:49:0x013d, B:46:0x00f4, B:43:0x00ea), top: B:55:0x002b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab A[Catch: IOException -> 0x00b8, TryCatch #0 {IOException -> 0x00b8, blocks: (B:11:0x002b, B:13:0x0073, B:15:0x007b, B:21:0x008d, B:23:0x009d, B:29:0x00af, B:26:0x00a6, B:27:0x00ab, B:18:0x0084, B:19:0x0089, B:32:0x00bc, B:33:0x00ca, B:36:0x00d7, B:40:0x00e1, B:42:0x00e5, B:48:0x010f, B:49:0x013d, B:46:0x00f4, B:43:0x00ea), top: B:55:0x002b, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r10v18, types: [e5.e, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.net.Socket i(y3.o r9, java.net.InetSocketAddress r10, java.net.InetSocketAddress r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.o.i(y3.o, java.net.InetSocketAddress, java.net.InetSocketAddress, java.lang.String, java.lang.String):java.net.Socket");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [e5.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [e5.e, java.lang.Object] */
    public static String s(e5.c cVar) {
        long j5;
        e5.l lVar;
        int i5;
        long j6;
        long j7;
        ?? obj = new Object();
        while (cVar.v(obj, 1L) != -1) {
            if (obj.b(obj.f1197d - 1) == 10) {
                long j8 = obj.f1197d;
                if (Long.MAX_VALUE > j8) {
                    j5 = j8;
                } else {
                    j5 = Long.MAX_VALUE;
                }
                if (0 == j5 || (lVar = obj.c) == null) {
                    j6 = -1;
                    j7 = -1;
                } else if (j8 < 0) {
                    while (j8 > 0) {
                        lVar = lVar.f1211g;
                        h4.i.d(lVar);
                        j8 -= lVar.c - lVar.f1207b;
                    }
                    long j9 = 0;
                    loop4: while (j8 < j5) {
                        int min = (int) Math.min(lVar.c, (lVar.f1207b + j5) - j8);
                        i5 = (int) ((lVar.f1207b + j9) - j8);
                        while (i5 < min) {
                            if (lVar.f1206a[i5] == 10) {
                                j7 = (i5 - lVar.f1207b) + j8;
                                j6 = -1;
                                break loop4;
                            }
                            i5++;
                        }
                        j9 = j8 + (lVar.c - lVar.f1207b);
                        lVar = lVar.f1210f;
                        h4.i.d(lVar);
                        j8 = j9;
                    }
                    j6 = -1;
                    j7 = -1;
                } else {
                    j8 = 0;
                    while (true) {
                        long j10 = (lVar.c - lVar.f1207b) + j8;
                        if (j10 > 0) {
                            break;
                        }
                        lVar = lVar.f1210f;
                        h4.i.d(lVar);
                        j8 = j10;
                    }
                    long j11 = 0;
                    loop7: while (j8 < j5) {
                        int min2 = (int) Math.min(lVar.c, (lVar.f1207b + j5) - j8);
                        i5 = (int) ((lVar.f1207b + j11) - j8);
                        while (i5 < min2) {
                            if (lVar.f1206a[i5] == 10) {
                                j7 = (i5 - lVar.f1207b) + j8;
                                j6 = -1;
                                break loop4;
                            }
                            i5++;
                        }
                        j11 = (lVar.c - lVar.f1207b) + j8;
                        lVar = lVar.f1210f;
                        h4.i.d(lVar);
                        j8 = j11;
                    }
                    j6 = -1;
                    j7 = -1;
                }
                if (j7 == j6) {
                    j7 = Long.MAX_VALUE;
                    if (Long.MAX_VALUE >= obj.f1197d || obj.b(9223372036854775806L) != 13 || obj.b(Long.MAX_VALUE) != 10) {
                        ?? obj2 = new Object();
                        long j12 = 0;
                        long min3 = Math.min(32, obj.f1197d);
                        h4.i.h(obj.f1197d, 0L, min3);
                        if (min3 != 0) {
                            obj2.f1197d += min3;
                            e5.l lVar2 = obj.c;
                            while (true) {
                                h4.i.d(lVar2);
                                long j13 = lVar2.c - lVar2.f1207b;
                                if (j12 < j13) {
                                    break;
                                }
                                j12 -= j13;
                                lVar2 = lVar2.f1210f;
                            }
                            while (min3 > 0) {
                                h4.i.d(lVar2);
                                e5.l c = lVar2.c();
                                int i6 = c.f1207b + ((int) j12);
                                c.f1207b = i6;
                                c.c = Math.min(i6 + ((int) min3), c.c);
                                e5.l lVar3 = obj2.c;
                                if (lVar3 == null) {
                                    c.f1211g = c;
                                    c.f1210f = c;
                                    obj2.c = c;
                                } else {
                                    e5.l lVar4 = lVar3.f1211g;
                                    h4.i.d(lVar4);
                                    lVar4.b(c);
                                }
                                min3 -= c.c - c.f1207b;
                                lVar2 = lVar2.f1210f;
                                j12 = 0;
                            }
                        }
                        throw new EOFException("\\n not found: limit=" + Math.min(obj.f1197d, Long.MAX_VALUE) + " content=" + obj2.i(obj2.f1197d).c() + (char) 8230);
                    }
                }
                return f5.a.a(obj, j7);
            }
        }
        throw new EOFException("\\n not found: " + obj.i(obj.f1197d).c());
    }

    public static y1 y(a4.a aVar) {
        y1 y1Var = (y1) S.get(aVar);
        if (y1Var != null) {
            return y1Var;
        }
        y1 y1Var2 = y1.f3317g;
        return y1Var2.g("Unknown http2 error code: " + aVar.c);
    }

    @Override // x3.w3
    public final void a(y1 y1Var) {
        synchronized (this.f4344k) {
            try {
                if (this.f4354v != null) {
                    return;
                }
                this.f4354v = y1Var;
                this.f4341h.b(y1Var);
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v3.m0
    public final n0 b() {
        return this.f4345l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, v3.j1] */
    @Override // x3.w3
    public final void c(y1 y1Var) {
        a(y1Var);
        synchronized (this.f4344k) {
            try {
                Iterator it = this.f4347n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((l) entry.getValue()).f4329n.i(new Object(), y1Var, false);
                    q((l) entry.getValue());
                }
                for (l lVar : this.E) {
                    lVar.f4329n.j(y1Var, j0.f3790f, true, new Object());
                    q(lVar);
                }
                this.E.clear();
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.w3
    public final Runnable d(v3 v3Var) {
        this.f4341h = v3Var;
        if (this.H) {
            s2 s2Var = new s2(new r2(this), this.f4349q, this.I, this.J, this.K);
            this.G = s2Var;
            s2Var.c();
        }
        c cVar = new c(this.p, this);
        a4.m mVar = this.f4340g;
        e5.j jVar = new e5.j(cVar);
        ((a4.k) mVar).getClass();
        b bVar = new b(cVar, new a4.j(jVar));
        synchronized (this.f4344k) {
            e eVar = new e(this, bVar);
            this.f4342i = eVar;
            this.f4343j = new z(this, eVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.p.execute(new e0(this, countDownLatch, cVar, 7));
        try {
            t();
            countDownLatch.countDown();
            this.p.execute(new q.i(9, this));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    @Override // x3.l0
    public final void e(q2 q2Var) {
        long nextLong;
        z1 z1Var;
        boolean z5;
        k1.a aVar = k1.a.c;
        synchronized (this.f4344k) {
            try {
                if (this.f4342i != null) {
                    if (this.f4357y) {
                        v3.z1 n5 = n();
                        Logger logger = z1.f4143g;
                        aVar.execute(new x3.y1(q2Var, n5, 0));
                        return;
                    }
                    z1 z1Var2 = this.f4356x;
                    if (z1Var2 != null) {
                        nextLong = 0;
                        z1Var = z1Var2;
                        z5 = false;
                    } else {
                        nextLong = this.f4337d.nextLong();
                        g1.i iVar = (g1.i) this.f4338e.get();
                        iVar.b();
                        z1Var = new z1(nextLong, iVar);
                        this.f4356x = z1Var;
                        this.O.getClass();
                        z5 = true;
                    }
                    if (z5) {
                        this.f4342i.x((int) (nextLong >>> 32), (int) nextLong, false);
                    }
                    z1Var.a(q2Var);
                    return;
                }
                throw new IllegalStateException();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.p0
    public final v3.c f() {
        return this.f4353u;
    }

    @Override // x3.l0
    public final i0 g(n1 n1Var, j1 j1Var, v3.e eVar, v3.l[] lVarArr) {
        d0.j(n1Var, "method");
        d0.j(j1Var, "headers");
        v3.c cVar = this.f4353u;
        f6 f6Var = new f6(lVarArr);
        for (v3.l lVar : lVarArr) {
            lVar.J(cVar, j1Var);
        }
        synchronized (this.f4344k) {
            try {
                try {
                    return new l(n1Var, j1Var, this.f4342i, this, this.f4343j, this.f4344k, this.f4350r, this.f4339f, this.f4336b, this.c, f6Var, this.O, eVar, this.N);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0275, code lost:
        if ((r11 - r14) != 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02d1, code lost:
        if (r12 == 16) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02d4, code lost:
        if (r13 != (-1)) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02d8, code lost:
        r6 = r12 - r13;
        java.lang.System.arraycopy(r10, r13, r10, 16 - r6, r6);
        java.util.Arrays.fill(r10, r13, (16 - r12) + r13, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02e6, code lost:
        r5 = java.net.InetAddress.getByAddress(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0425, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0299  */
    /* JADX WARN: Type inference failed for: r15v32, types: [e5.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18, types: [e5.e, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final s3.h1 j(java.net.InetSocketAddress r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 1335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.o.j(java.net.InetSocketAddress, java.lang.String, java.lang.String):s3.h1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i5, y1 y1Var, j0 j0Var, boolean z5, a4.a aVar, j1 j1Var) {
        synchronized (this.f4344k) {
            try {
                l lVar = (l) this.f4347n.remove(Integer.valueOf(i5));
                if (lVar != null) {
                    if (aVar != null) {
                        this.f4342i.y(i5, a4.a.CANCEL);
                    }
                    if (y1Var != null) {
                        lVar.f4329n.j(y1Var, j0Var, z5, j1Var != null ? j1Var : new Object());
                    }
                    if (!v()) {
                        x();
                        q(lVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final x[] l() {
        x[] xVarArr;
        synchronized (this.f4344k) {
            try {
                xVarArr = new x[this.f4347n.size()];
                int i5 = 0;
                for (l lVar : this.f4347n.values()) {
                    xVarArr[i5] = lVar.f4329n.p();
                    i5++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVarArr;
    }

    public final int m() {
        URI a6 = t1.a(this.f4336b);
        return a6.getPort() != -1 ? a6.getPort() : this.f4335a.getPort();
    }

    public final v3.z1 n() {
        synchronized (this.f4344k) {
            try {
                y1 y1Var = this.f4354v;
                if (y1Var != null) {
                    return new v3.z1(y1Var);
                }
                return new v3.z1(y1.f3324n.g("Connection closed"));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final l o(int i5) {
        l lVar;
        synchronized (this.f4344k) {
            lVar = (l) this.f4347n.get(Integer.valueOf(i5));
        }
        return lVar;
    }

    public final boolean p(int i5) {
        boolean z5;
        synchronized (this.f4344k) {
            if (i5 < this.f4346m) {
                z5 = true;
                if ((i5 & 1) == 1) {
                }
            }
            z5 = false;
        }
        return z5;
    }

    public final void q(l lVar) {
        if (this.f4358z && this.E.isEmpty() && this.f4347n.isEmpty()) {
            this.f4358z = false;
            s2 s2Var = this.G;
            if (s2Var != null) {
                synchronized (s2Var) {
                    if (!s2Var.f4005d) {
                        int i5 = s2Var.f4006e;
                        if (i5 == 2 || i5 == 3) {
                            s2Var.f4006e = 1;
                        }
                        if (s2Var.f4006e == 4) {
                            s2Var.f4006e = 5;
                        }
                    }
                }
            }
        }
        if (lVar.f3632e) {
            this.P.i(lVar, false);
        }
    }

    public final void r(Exception exc) {
        u(0, a4.a.INTERNAL_ERROR, y1.f3324n.f(exc));
    }

    public final void t() {
        synchronized (this.f4344k) {
            try {
                this.f4342i.H();
                o.d dVar = new o.d();
                dVar.y(7, this.f4339f);
                this.f4342i.C(dVar);
                int i5 = this.f4339f;
                if (i5 > 65535) {
                    this.f4342i.N(i5 - 65535, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        g1.f C = d0.C(this);
        C.a(this.f4345l.c, "logId");
        C.b(this.f4335a, "address");
        return C.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, v3.j1] */
    public final void u(int i5, a4.a aVar, y1 y1Var) {
        synchronized (this.f4344k) {
            try {
                if (this.f4354v == null) {
                    this.f4354v = y1Var;
                    this.f4341h.b(y1Var);
                }
                if (aVar != null && !this.f4355w) {
                    this.f4355w = true;
                    this.f4342i.J(aVar, new byte[0]);
                }
                Iterator it = this.f4347n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i5) {
                        it.remove();
                        ((l) entry.getValue()).f4329n.j(y1Var, j0.f3788d, false, new Object());
                        q((l) entry.getValue());
                    }
                }
                for (l lVar : this.E) {
                    lVar.f4329n.j(y1Var, j0.f3790f, true, new Object());
                    q(lVar);
                }
                this.E.clear();
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean v() {
        boolean z5 = false;
        while (true) {
            LinkedList linkedList = this.E;
            if (linkedList.isEmpty() || this.f4347n.size() >= this.D) {
                break;
            }
            w((l) linkedList.poll());
            z5 = true;
        }
        return z5;
    }

    public final void w(l lVar) {
        boolean z5;
        boolean z6;
        if (lVar.f4329n.L == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        d0.n("StreamId already assigned", z5);
        this.f4347n.put(Integer.valueOf(this.f4346m), lVar);
        if (!this.f4358z) {
            this.f4358z = true;
            s2 s2Var = this.G;
            if (s2Var != null) {
                s2Var.b();
            }
        }
        if (lVar.f3632e) {
            this.P.i(lVar, true);
        }
        k kVar = lVar.f4329n;
        int i5 = this.f4346m;
        if (kVar.L == -1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            kVar.L = i5;
            z zVar = kVar.G;
            kVar.K = new x(zVar, i5, zVar.c, kVar);
            k kVar2 = kVar.M.f4329n;
            if (kVar2.f3612j != null) {
                synchronized (kVar2.f3698b) {
                    d0.n("Already allocated", !kVar2.f3701f);
                    kVar2.f3701f = true;
                }
                kVar2.f();
                l6 l6Var = kVar2.c;
                l6Var.getClass();
                ((r4) l6Var.f3862a).a();
                if (kVar.I) {
                    kVar.F.e(kVar.M.f4331q, kVar.L, kVar.f4322y);
                    for (d0 d0Var : kVar.M.f4327l.f3715a) {
                        ((v3.l) d0Var).I();
                    }
                    kVar.f4322y = null;
                    e5.e eVar = kVar.f4323z;
                    if (eVar.f1197d > 0) {
                        kVar.G.a(kVar.A, kVar.K, eVar, kVar.B);
                    }
                    kVar.I = false;
                }
                m1 m1Var = lVar.f4325j.f3233a;
                if ((m1Var != m1.c && m1Var != m1.f3226d) || lVar.f4331q) {
                    this.f4342i.flush();
                }
                int i6 = this.f4346m;
                if (i6 >= 2147483645) {
                    this.f4346m = Integer.MAX_VALUE;
                    u(Integer.MAX_VALUE, a4.a.NO_ERROR, y1.f3324n.g("Stream ids exhausted"));
                    return;
                }
                this.f4346m = i6 + 2;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException(x4.x.t("the stream has been started with id %s", Integer.valueOf(i5)));
    }

    public final void x() {
        if (this.f4354v == null || !this.f4347n.isEmpty() || !this.E.isEmpty() || this.f4357y) {
            return;
        }
        this.f4357y = true;
        s2 s2Var = this.G;
        if (s2Var != null) {
            synchronized (s2Var) {
                try {
                    if (s2Var.f4006e != 6) {
                        s2Var.f4006e = 6;
                        ScheduledFuture scheduledFuture = s2Var.f4007f;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = s2Var.f4008g;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            s2Var.f4008g = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        z1 z1Var = this.f4356x;
        if (z1Var != null) {
            z1Var.c(n());
            this.f4356x = null;
        }
        if (!this.f4355w) {
            this.f4355w = true;
            this.f4342i.J(a4.a.NO_ERROR, new byte[0]);
        }
        this.f4342i.close();
    }
}
