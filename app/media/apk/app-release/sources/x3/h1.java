package x3;

import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class h1 extends v3.f {
    public static String A;

    /* renamed from: v  reason: collision with root package name */
    public static final Logger f3747v;

    /* renamed from: w  reason: collision with root package name */
    public static final Set f3748w;

    /* renamed from: x  reason: collision with root package name */
    public static final boolean f3749x;

    /* renamed from: y  reason: collision with root package name */
    public static final boolean f3750y;

    /* renamed from: z  reason: collision with root package name */
    public static final boolean f3751z;

    /* renamed from: d  reason: collision with root package name */
    public final v3.s1 f3752d;

    /* renamed from: e  reason: collision with root package name */
    public final Random f3753e = new Random();

    /* renamed from: f  reason: collision with root package name */
    public volatile f1 f3754f = f1.c;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReference f3755g = new AtomicReference();

    /* renamed from: h  reason: collision with root package name */
    public final String f3756h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3757i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3758j;

    /* renamed from: k  reason: collision with root package name */
    public final b6 f3759k;

    /* renamed from: l  reason: collision with root package name */
    public final long f3760l;

    /* renamed from: m  reason: collision with root package name */
    public final v3.d2 f3761m;

    /* renamed from: n  reason: collision with root package name */
    public final g1.i f3762n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3763o;
    public boolean p;

    /* renamed from: q  reason: collision with root package name */
    public Executor f3764q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f3765r;

    /* renamed from: s  reason: collision with root package name */
    public final t5 f3766s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3767t;

    /* renamed from: u  reason: collision with root package name */
    public v3.g0 f3768u;

    static {
        Level level;
        String str;
        Logger logger = Logger.getLogger(h1.class.getName());
        f3747v = logger;
        f3748w = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f3749x = Boolean.parseBoolean(property);
        f3750y = Boolean.parseBoolean(property2);
        f3751z = Boolean.parseBoolean(property3);
        try {
            try {
            } catch (Exception e6) {
                e = e6;
                level = Level.FINE;
                str = "Can't find JndiResourceResolverFactory ctor, skipping.";
            }
            try {
                a2.l.u(Class.forName("x3.m2", true, h1.class.getClassLoader()).asSubclass(g1.class).getConstructor(new Class[0]).newInstance(new Object[0]));
                throw null;
            } catch (Exception e7) {
                e = e7;
                level = Level.FINE;
                str = "Can't construct JndiResourceResolverFactory, skipping.";
                logger.log(level, str, e);
            }
        } catch (ClassCastException e8) {
            e = e8;
            level = Level.FINE;
            str = "Unable to cast JndiResourceResolverFactory, skipping.";
        } catch (ClassNotFoundException e9) {
            e = e9;
            level = Level.FINE;
            str = "Unable to find JndiResourceResolverFactory, skipping.";
        }
    }

    public h1(String str, x1.g gVar, v3.x0 x0Var, g1.i iVar, boolean z5) {
        boolean z6;
        int port;
        m2.d0.j(gVar, "args");
        this.f3759k = x0Var;
        m2.d0.j(str, "name");
        URI create = URI.create("//".concat(str));
        if (create.getHost() != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        m2.d0.c(str, "Invalid DNS name: %s", z6);
        String authority = create.getAuthority();
        if (authority != null) {
            this.f3756h = authority;
            this.f3757i = create.getHost();
            if (create.getPort() == -1) {
                port = gVar.f3419b;
            } else {
                port = create.getPort();
            }
            this.f3758j = port;
            v3.s1 s1Var = (v3.s1) gVar.c;
            m2.d0.j(s1Var, "proxyDetector");
            this.f3752d = s1Var;
            long j5 = 0;
            if (!z5) {
                String property = System.getProperty("networkaddress.cache.ttl");
                long j6 = 30;
                if (property != null) {
                    try {
                        j6 = Long.parseLong(property);
                    } catch (NumberFormatException unused) {
                        f3747v.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                    }
                }
                if (j6 > 0) {
                    j5 = TimeUnit.SECONDS.toNanos(j6);
                } else {
                    j5 = j6;
                }
            }
            this.f3760l = j5;
            this.f3762n = iVar;
            v3.d2 d2Var = (v3.d2) gVar.f3420d;
            m2.d0.j(d2Var, "syncContext");
            this.f3761m = d2Var;
            Executor executor = (Executor) gVar.f3424h;
            this.f3764q = executor;
            this.f3765r = executor == null;
            t5 t5Var = (t5) gVar.f3421e;
            m2.d0.j(t5Var, "serviceConfigParser");
            this.f3766s = t5Var;
            return;
        }
        throw new NullPointerException(x4.x.t("nameUri (%s) doesn't have an authority", create));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map u(java.util.Map r8, java.util.Random r9, java.lang.String r10) {
        /*
            java.util.Set r0 = r8.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.util.Set r3 = x3.h1.f3748w
            boolean r2 = r3.contains(r2)
            java.lang.String r3 = "Bad key: %s"
            t0.a.V(r1, r3, r2)
            goto L8
        L24:
            java.lang.String r0 = "clientLanguage"
            java.util.List r0 = x3.o2.d(r0, r8)
            r1 = 0
            if (r0 == 0) goto L4d
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L4d
            java.util.Iterator r0 = r0.iterator()
        L37:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "java"
            boolean r2 = r3.equalsIgnoreCase(r2)
            if (r2 == 0) goto L37
            goto L4d
        L4c:
            return r1
        L4d:
            java.lang.String r0 = "percentage"
            java.lang.Double r0 = x3.o2.e(r0, r8)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L70
            int r4 = r0.intValue()
            r5 = 100
            if (r4 < 0) goto L63
            if (r4 > r5) goto L63
            r6 = 1
            goto L64
        L63:
            r6 = 0
        L64:
            java.lang.String r7 = "Bad percentage: %s"
            t0.a.V(r0, r7, r6)
            int r9 = r9.nextInt(r5)
            if (r9 < r4) goto L70
            return r1
        L70:
            java.lang.String r9 = "clientHostname"
            java.util.List r9 = x3.o2.d(r9, r8)
            if (r9 == 0) goto L96
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L96
            java.util.Iterator r9 = r9.iterator()
        L82:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r9.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L82
            goto L96
        L95:
            return r1
        L96:
            java.lang.String r9 = "serviceConfig"
            java.util.Map r10 = x3.o2.g(r9, r8)
            if (r10 == 0) goto L9f
            return r10
        L9f:
            g4.h r10 = new g4.h
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r2] = r8
            r0[r3] = r9
            java.lang.String r8 = "key '%s' missing in '%s'"
            java.lang.String r8 = java.lang.String.format(r8, r0)
            r10.<init>(r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.h1.u(java.util.Map, java.util.Random, java.lang.String):java.util.Map");
    }

    public static ArrayList v(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!str.startsWith("grpc_config=")) {
                f3747v.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            } else {
                String substring = str.substring(12);
                Logger logger = n2.f3886a;
                n2.a aVar = new n2.a(new StringReader(substring));
                try {
                    Object a6 = n2.a(aVar);
                    if (a6 instanceof List) {
                        List list2 = (List) a6;
                        o2.a(list2);
                        arrayList.addAll(list2);
                    } else {
                        throw new ClassCastException("wrong type " + a6);
                    }
                } finally {
                    try {
                        aVar.close();
                    } catch (IOException e6) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e6);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // v3.f
    public final String g() {
        return this.f3756h;
    }

    @Override // v3.f
    public final void n() {
        m2.d0.n("not started", this.f3768u != null);
        w();
    }

    @Override // v3.f
    public final void p() {
        if (this.p) {
            return;
        }
        this.p = true;
        Executor executor = this.f3764q;
        if (executor == null || !this.f3765r) {
            return;
        }
        c6.b(this.f3759k, executor);
        this.f3764q = null;
    }

    @Override // v3.f
    public final void q(v3.g0 g0Var) {
        m2.d0.n("already started", this.f3768u == null);
        if (this.f3765r) {
            this.f3764q = (Executor) c6.a(this.f3759k);
        }
        this.f3768u = g0Var;
        w();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, q.w] */
    public final q.w t() {
        v3.o1 o1Var;
        v3.o1 o1Var2;
        List x5;
        v3.o1 o1Var3;
        boolean z5;
        boolean z6;
        String str = this.f3757i;
        ?? obj = new Object();
        try {
            obj.f2502b = x();
            if (f3751z) {
                List emptyList = Collections.emptyList();
                if (f3749x) {
                    if ("localhost".equalsIgnoreCase(str)) {
                        z5 = f3750y;
                    } else if (!str.contains(":")) {
                        boolean z7 = true;
                        for (int i5 = 0; i5 < str.length(); i5++) {
                            char charAt = str.charAt(i5);
                            if (charAt != '.') {
                                if (charAt >= '0' && charAt <= '9') {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                z7 &= z6;
                            }
                        }
                        z5 = !z7;
                    }
                    if (z5) {
                        a2.l.u(this.f3755g.get());
                    }
                }
                Object obj2 = null;
                if (!emptyList.isEmpty()) {
                    Random random = this.f3753e;
                    if (A == null) {
                        try {
                            A = InetAddress.getLocalHost().getHostName();
                        } catch (UnknownHostException e6) {
                            throw new RuntimeException(e6);
                        }
                    }
                    String str2 = A;
                    try {
                        Iterator it = v(emptyList).iterator();
                        Map map = null;
                        while (it.hasNext()) {
                            try {
                                map = u((Map) it.next(), random, str2);
                                if (map != null) {
                                    break;
                                }
                            } catch (RuntimeException e7) {
                                o1Var = new v3.o1(v3.y1.f3317g.g("failed to pick service config choice").f(e7));
                            }
                        }
                        if (map == null) {
                            o1Var = null;
                        } else {
                            o1Var = new v3.o1(map);
                        }
                    } catch (IOException | RuntimeException e8) {
                        o1Var = new v3.o1(v3.y1.f3317g.g("failed to parse TXT records").f(e8));
                    }
                    if (o1Var != null) {
                        v3.y1 y1Var = o1Var.f3243a;
                        if (y1Var != null) {
                            obj2 = new v3.o1(y1Var);
                        } else {
                            Map map2 = (Map) o1Var.f3244b;
                            t5 t5Var = this.f3766s;
                            t5Var.getClass();
                            try {
                                u uVar = t5Var.f4047d;
                                uVar.getClass();
                                if (map2 != null) {
                                    try {
                                        x5 = n.x(n.s(map2));
                                    } catch (RuntimeException e9) {
                                        o1Var3 = new v3.o1(v3.y1.f3317g.g("can't parse load balancer configuration").f(e9));
                                    }
                                } else {
                                    x5 = null;
                                }
                                if (x5 != null && !x5.isEmpty()) {
                                    o1Var3 = n.v(x5, uVar.f4048a);
                                } else {
                                    o1Var3 = null;
                                }
                                if (o1Var3 != null) {
                                    v3.y1 y1Var2 = o1Var3.f3243a;
                                    if (y1Var2 != null) {
                                        obj2 = new v3.o1(y1Var2);
                                    } else {
                                        obj2 = o1Var3.f3244b;
                                    }
                                }
                                o1Var2 = new v3.o1(u3.a(map2, t5Var.f4045a, t5Var.f4046b, t5Var.c, obj2));
                            } catch (RuntimeException e10) {
                                o1Var2 = new v3.o1(v3.y1.f3317g.g("failed to parse service config").f(e10));
                            }
                            obj2 = o1Var2;
                        }
                    }
                } else {
                    f3747v.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
                }
                obj.c = obj2;
            }
            return obj;
        } catch (Exception e11) {
            obj.f2501a = v3.y1.f3324n.g("Unable to resolve host " + str).f(e11);
            return obj;
        }
    }

    public final void w() {
        long j5;
        int i5;
        if (!this.f3767t && !this.p) {
            if (!this.f3763o || (this.f3760l) == 0 || (i5 > 0 && this.f3762n.a(TimeUnit.NANOSECONDS) > j5)) {
                this.f3767t = true;
                this.f3764q.execute(new y1(this, this.f3768u));
            }
        }
    }

    public final List x() {
        try {
            try {
                f1 f1Var = this.f3754f;
                String str = this.f3757i;
                f1Var.getClass();
                List<InetAddress> unmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
                ArrayList arrayList = new ArrayList(unmodifiableList.size());
                for (InetAddress inetAddress : unmodifiableList) {
                    arrayList.add(new v3.c0(new InetSocketAddress(inetAddress, this.f3758j)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e6) {
                Object obj = g1.k.f1351a;
                if (!(e6 instanceof RuntimeException)) {
                    if (!(e6 instanceof Error)) {
                        throw new RuntimeException(e6);
                    }
                    throw ((Error) e6);
                }
                throw ((RuntimeException) e6);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                f3747v.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th;
        }
    }
}
