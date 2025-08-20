package x3;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class t1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f4027a = Logger.getLogger(t1.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final Set f4028b = Collections.unmodifiableSet(EnumSet.of(v3.v1.f3282e, v3.v1.f3285h, v3.v1.f3287j, v3.v1.f3288k, v3.v1.f3291n, v3.v1.f3292o, v3.v1.p, v3.v1.f3296t));
    public static final v3.e1 c;

    /* renamed from: d  reason: collision with root package name */
    public static final v3.e1 f4029d;

    /* renamed from: e  reason: collision with root package name */
    public static final v3.h1 f4030e;

    /* renamed from: f  reason: collision with root package name */
    public static final v3.e1 f4031f;

    /* renamed from: g  reason: collision with root package name */
    public static final v3.h1 f4032g;

    /* renamed from: h  reason: collision with root package name */
    public static final v3.e1 f4033h;

    /* renamed from: i  reason: collision with root package name */
    public static final v3.e1 f4034i;

    /* renamed from: j  reason: collision with root package name */
    public static final v3.e1 f4035j;

    /* renamed from: k  reason: collision with root package name */
    public static final v3.e1 f4036k;

    /* renamed from: l  reason: collision with root package name */
    public static final long f4037l;

    /* renamed from: m  reason: collision with root package name */
    public static final s4 f4038m;

    /* renamed from: n  reason: collision with root package name */
    public static final j3.m f4039n;

    /* renamed from: o  reason: collision with root package name */
    public static final q1 f4040o;
    public static final v3.x0 p;

    /* renamed from: q  reason: collision with root package name */
    public static final v3.x0 f4041q;

    /* renamed from: r  reason: collision with root package name */
    public static final a.a f4042r;

    /* JADX WARN: Type inference failed for: r0v14, types: [x3.q1, java.lang.Object] */
    static {
        Charset.forName("US-ASCII");
        c = new v3.e1("grpc-timeout", new a.a(1));
        a.a aVar = v3.j1.f3209d;
        f4029d = new v3.e1("grpc-encoding", aVar);
        f4030e = v3.o0.a("grpc-accept-encoding", new r1());
        f4031f = new v3.e1("content-encoding", aVar);
        f4032g = v3.o0.a("accept-encoding", new r1());
        f4033h = new v3.e1("content-length", aVar);
        f4034i = new v3.e1("content-type", aVar);
        f4035j = new v3.e1("te", aVar);
        f4036k = new v3.e1("user-agent", aVar);
        g1.b.f1339b.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f4037l = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        f4038m = new s4();
        f4039n = j3.m.a("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        f4040o = new Object();
        p = new v3.x0(12);
        f4041q = new v3.x0(13);
        f4042r = new a.a(0);
    }

    public static URI a(String str) {
        m2.d0.j(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e6) {
            throw new IllegalArgumentException("Invalid authority: ".concat(str), e6);
        }
    }

    public static void b(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e6) {
            f4027a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e6);
        }
    }

    public static v3.l[] c(v3.e eVar, v3.j1 j1Var, int i5, boolean z5) {
        List list = eVar.f3182g;
        int size = list.size();
        v3.l[] lVarArr = new v3.l[size + 1];
        v3.e eVar2 = v3.e.f3176k;
        v3.k kVar = new v3.k(eVar, i5, z5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            lVarArr[i6] = ((v3.j) list.get(i6)).a(kVar, j1Var);
        }
        lVarArr[size] = f4040o;
        return lVarArr;
    }

    public static String d(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(inetSocketAddress, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static k1.b e(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new k1.b(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static x3.l0 f(v3.s0 r5, boolean r6) {
        /*
            v3.f r0 = r5.f3267a
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r0.f()
            x3.l2 r0 = (x3.l2) r0
            x3.w3 r2 = r0.f3855w
            if (r2 == 0) goto L10
            goto L1c
        L10:
            v3.d2 r2 = r0.f3845l
            x3.b2 r3 = new x3.b2
            r4 = 1
            r3.<init>(r0, r4)
            r2.execute(r3)
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto L29
            v3.j r5 = r5.f3268b
            if (r5 != 0) goto L23
            return r2
        L23:
            x3.l1 r6 = new x3.l1
            r6.<init>(r5, r2)
            return r6
        L29:
            v3.y1 r0 = r5.c
            boolean r2 = r0.e()
            if (r2 != 0) goto L4f
            boolean r5 = r5.f3269d
            if (r5 == 0) goto L41
            x3.l1 r5 = new x3.l1
            v3.y1 r6 = h(r0)
            x3.j0 r0 = x3.j0.f3789e
            r5.<init>(r6, r0)
            return r5
        L41:
            if (r6 != 0) goto L4f
            x3.l1 r5 = new x3.l1
            v3.y1 r6 = h(r0)
            x3.j0 r0 = x3.j0.c
            r5.<init>(r6, r0)
            return r5
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.t1.f(v3.s0, boolean):x3.l0");
    }

    public static v3.y1 g(int i5) {
        v3.v1 v1Var;
        if ((i5 < 100 || i5 >= 200) && i5 != 400) {
            if (i5 != 401) {
                if (i5 != 403) {
                    if (i5 != 404) {
                        if (i5 != 429) {
                            if (i5 != 431) {
                                switch (i5) {
                                    case 502:
                                    case 503:
                                    case 504:
                                        break;
                                    default:
                                        v1Var = v3.v1.f3284g;
                                        break;
                                }
                            }
                        }
                        v1Var = v3.v1.f3295s;
                    } else {
                        v1Var = v3.v1.f3293q;
                    }
                } else {
                    v1Var = v3.v1.f3289l;
                }
            } else {
                v1Var = v3.v1.f3297u;
            }
            v3.y1 a6 = v1Var.a();
            return a6.g("HTTP status code " + i5);
        }
        v1Var = v3.v1.f3294r;
        v3.y1 a62 = v1Var.a();
        return a62.g("HTTP status code " + i5);
    }

    public static v3.y1 h(v3.y1 y1Var) {
        boolean z5;
        if (y1Var != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.e(z5);
        if (f4028b.contains(y1Var.f3326a)) {
            v3.y1 y1Var2 = v3.y1.f3323m;
            return y1Var2.g("Inappropriate status code from control plane: " + y1Var.f3326a + " " + y1Var.f3327b).f(y1Var.c);
        }
        return y1Var;
    }
}
