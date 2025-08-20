package x3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
/* loaded from: classes.dex */
public final class p3 extends v3.b1 {
    public static final Method E;

    /* renamed from: a  reason: collision with root package name */
    public final d6 f3951a;

    /* renamed from: b  reason: collision with root package name */
    public final d6 f3952b;
    public final ArrayList c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.r1 f3953d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f3954e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3955f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3956g;

    /* renamed from: h  reason: collision with root package name */
    public final v3.a0 f3957h;

    /* renamed from: i  reason: collision with root package name */
    public final v3.s f3958i;

    /* renamed from: j  reason: collision with root package name */
    public final long f3959j;

    /* renamed from: k  reason: collision with root package name */
    public final int f3960k;

    /* renamed from: l  reason: collision with root package name */
    public final int f3961l;

    /* renamed from: m  reason: collision with root package name */
    public final long f3962m;

    /* renamed from: n  reason: collision with root package name */
    public final long f3963n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f3964o;
    public final v3.k0 p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f3965q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f3966r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f3967s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f3968t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f3969u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f3970v;

    /* renamed from: w  reason: collision with root package name */
    public final y3.g f3971w;

    /* renamed from: x  reason: collision with root package name */
    public final o3 f3972x;

    /* renamed from: y  reason: collision with root package name */
    public static final Logger f3949y = Logger.getLogger(p3.class.getName());

    /* renamed from: z  reason: collision with root package name */
    public static final long f3950z = TimeUnit.MINUTES.toMillis(30);
    public static final long A = TimeUnit.SECONDS.toMillis(1);
    public static final d6 B = new d6(t1.p);
    public static final v3.a0 C = v3.a0.f3147d;
    public static final v3.s D = v3.s.f3264b;

    static {
        Method method;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class<?> cls2 = Boolean.TYPE;
            method = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            f3949y.log(Level.FINE, "Unable to apply census stats", e6);
            method = null;
        }
        E = method;
    }

    public p3(String str, y3.g gVar, o.k kVar) {
        v3.r1 r1Var;
        d6 d6Var = B;
        this.f3951a = d6Var;
        this.f3952b = d6Var;
        this.c = new ArrayList();
        Logger logger = v3.r1.f3260d;
        synchronized (v3.r1.class) {
            try {
                if (v3.r1.f3261e == null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        boolean z5 = i1.f3777a;
                        arrayList.add(i1.class);
                    } catch (ClassNotFoundException e6) {
                        v3.r1.f3260d.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e6);
                    }
                    List<v3.q1> N = z3.d.N(v3.q1.class, Collections.unmodifiableList(arrayList), v3.q1.class.getClassLoader(), new v3.x0((Object) null));
                    if (N.isEmpty()) {
                        v3.r1.f3260d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    v3.r1.f3261e = new v3.r1();
                    for (v3.q1 q1Var : N) {
                        Logger logger2 = v3.r1.f3260d;
                        logger2.fine("Service loader found " + q1Var);
                        v3.r1.f3261e.a(q1Var);
                    }
                    v3.r1.f3261e.c();
                }
                r1Var = v3.r1.f3261e;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3953d = r1Var;
        this.f3954e = new ArrayList();
        this.f3956g = "pick_first";
        this.f3957h = C;
        this.f3958i = D;
        this.f3959j = f3950z;
        this.f3960k = 5;
        this.f3961l = 5;
        this.f3962m = 16777216L;
        this.f3963n = 1048576L;
        this.f3964o = true;
        this.p = v3.k0.f3217e;
        this.f3965q = true;
        this.f3966r = true;
        this.f3967s = true;
        this.f3968t = true;
        this.f3969u = true;
        this.f3970v = true;
        m2.d0.j(str, "target");
        this.f3955f = str;
        this.f3971w = gVar;
        this.f3972x = kVar;
    }

    @Override // v3.b1
    public final v3.a1 a() {
        boolean z5;
        SSLSocketFactory sSLSocketFactory;
        Method method;
        y3.i iVar = this.f3971w.f4289a;
        if (iVar.f4315h != Long.MAX_VALUE) {
            z5 = true;
        } else {
            z5 = false;
        }
        d6 d6Var = iVar.c;
        d6 d6Var2 = iVar.f4311d;
        int d6 = q.c0.d(iVar.f4314g);
        if (d6 != 0) {
            if (d6 == 1) {
                sSLSocketFactory = null;
            } else {
                throw new RuntimeException("Unknown negotiation type: ".concat(o3.e0.s(iVar.f4314g)));
            }
        } else {
            try {
                if (iVar.f4312e == null) {
                    iVar.f4312e = SSLContext.getInstance("Default", z3.k.f4639d.f4640a).getSocketFactory();
                }
                sSLSocketFactory = iVar.f4312e;
            } catch (GeneralSecurityException e6) {
                throw new RuntimeException("TLS Provider failure", e6);
            }
        }
        y3.h hVar = new y3.h(d6Var, d6Var2, sSLSocketFactory, iVar.f4313f, iVar.f4318k, z5, iVar.f4315h, iVar.f4316i, iVar.f4317j, iVar.f4319l, iVar.f4310b);
        v3.x0 x0Var = new v3.x0(11);
        d6 d6Var3 = new d6(t1.p);
        a.a aVar = t1.f4042r;
        ArrayList arrayList = new ArrayList(this.c);
        synchronized (v3.g0.class) {
        }
        if (this.f3966r && (method = E) != null) {
            try {
                a2.l.u(method.invoke(null, Boolean.valueOf(this.f3967s), Boolean.valueOf(this.f3968t), Boolean.FALSE, Boolean.valueOf(this.f3969u)));
            } catch (IllegalAccessException | InvocationTargetException e7) {
                f3949y.log(Level.FINE, "Unable to apply census stats", e7);
            }
        }
        if (this.f3970v) {
            try {
                a2.l.u(Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]));
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e8) {
                f3949y.log(Level.FINE, "Unable to apply census stats", e8);
            }
        }
        return new r3(new n3(this, hVar, x0Var, d6Var3, aVar, arrayList));
    }
}
