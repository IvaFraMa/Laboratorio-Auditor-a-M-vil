package y3;

import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
import v3.b1;
import v3.d0;
import v3.f2;
import v3.x0;
import x3.d6;
import x3.l6;
import x3.p3;
import x3.r4;
import x3.s2;
import x3.t1;
/* loaded from: classes.dex */
public final class i extends d0 {

    /* renamed from: m  reason: collision with root package name */
    public static final z3.b f4306m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f4307n;

    /* renamed from: o  reason: collision with root package name */
    public static final d6 f4308o;

    /* renamed from: a  reason: collision with root package name */
    public final p3 f4309a;

    /* renamed from: e  reason: collision with root package name */
    public SSLSocketFactory f4312e;

    /* renamed from: b  reason: collision with root package name */
    public final r4 f4310b = l6.c;
    public final d6 c = f4308o;

    /* renamed from: d  reason: collision with root package name */
    public final d6 f4311d = new d6(t1.f4041q);

    /* renamed from: f  reason: collision with root package name */
    public final z3.b f4313f = f4306m;

    /* renamed from: g  reason: collision with root package name */
    public int f4314g = 1;

    /* renamed from: h  reason: collision with root package name */
    public long f4315h = Long.MAX_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public final long f4316i = t1.f4037l;

    /* renamed from: j  reason: collision with root package name */
    public final int f4317j = 65535;

    /* renamed from: k  reason: collision with root package name */
    public final int f4318k = 4194304;

    /* renamed from: l  reason: collision with root package name */
    public final int f4319l = Integer.MAX_VALUE;

    static {
        Logger.getLogger(i.class.getName());
        m.a aVar = new m.a(z3.b.f4610e);
        aVar.a(z3.a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, z3.a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, z3.a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, z3.a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, z3.a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, z3.a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        aVar.b(z3.m.f4647e);
        if (aVar.f1948a) {
            aVar.f1949b = true;
            f4306m = new z3.b(aVar);
            f4307n = TimeUnit.DAYS.toNanos(1000L);
            f4308o = new d6(new x0(16));
            EnumSet.of(f2.c, f2.f3191d);
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public i(String str) {
        this.f4309a = new p3(str, new g(this), new o.k(this));
    }

    @Override // v3.b1
    public final void b(TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(30L);
        this.f4315h = nanos;
        long max = Math.max(nanos, s2.f4002l);
        this.f4315h = max;
        if (max >= f4307n) {
            this.f4315h = Long.MAX_VALUE;
        }
    }

    @Override // v3.b1
    public final void c() {
        this.f4314g = 2;
    }

    @Override // v3.d0
    public final b1 d() {
        return this.f4309a;
    }
}
