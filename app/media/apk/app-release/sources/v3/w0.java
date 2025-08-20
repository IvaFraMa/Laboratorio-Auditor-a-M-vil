package v3;

import java.util.List;
/* loaded from: classes.dex */
public abstract class w0 {

    /* renamed from: b  reason: collision with root package name */
    public static final b f3300b = new b("internal:health-checking-config");
    public static final j3.m c = new j3.m(2, null, "internal:health-check-consumer-listener");

    /* renamed from: d  reason: collision with root package name */
    public static final b f3301d = new b("internal:has-health-check-producer-listener");

    /* renamed from: e  reason: collision with root package name */
    public static final b f3302e = new b("io.grpc.IS_PETIOLE_POLICY");

    /* renamed from: a  reason: collision with root package name */
    public int f3303a;

    public y1 a(t0 t0Var) {
        List list = t0Var.f3275a;
        if (!list.isEmpty() || b()) {
            int i5 = this.f3303a;
            this.f3303a = i5 + 1;
            if (i5 == 0) {
                d(t0Var);
            }
            this.f3303a = 0;
            return y1.f3315e;
        }
        y1 y1Var = y1.f3324n;
        y1 g5 = y1Var.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + t0Var.f3276b);
        c(g5);
        return g5;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(y1 y1Var);

    public void d(t0 t0Var) {
        int i5 = this.f3303a;
        this.f3303a = i5 + 1;
        if (i5 == 0) {
            a(t0Var);
        }
        this.f3303a = 0;
    }

    public void e() {
    }

    public abstract void f();
}
