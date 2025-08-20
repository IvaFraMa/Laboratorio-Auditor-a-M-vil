package x3;

import java.util.Map;
/* loaded from: classes.dex */
public final class p4 extends v3.y0 {

    /* renamed from: j  reason: collision with root package name */
    public static final boolean f3973j;

    static {
        f3973j = !x4.x.s(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"));
    }

    @Override // v3.y0
    public String F() {
        return "pick_first";
    }

    @Override // v3.y0
    public int G() {
        return 5;
    }

    @Override // v3.y0
    public boolean H() {
        return true;
    }

    @Override // v3.y0
    public v3.o1 I(Map map) {
        try {
            return new v3.o1(new m4(o2.b("shuffleAddressList", map)));
        } catch (RuntimeException e6) {
            v3.y1 f6 = v3.y1.f3324n.f(e6);
            return new v3.o1(f6.g("Failed parsing configuration for " + F()));
        }
    }

    @Override // m2.d0
    public final v3.w0 v(v3.g0 g0Var) {
        return f3973j ? new k4(g0Var) : new o4(g0Var);
    }
}
