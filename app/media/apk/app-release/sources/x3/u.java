package x3;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final v3.z0 f4048a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4049b;

    public u(String str) {
        v3.z0 b6 = v3.z0.b();
        m2.d0.j(b6, "registry");
        this.f4048a = b6;
        m2.d0.j(str, "defaultPolicy");
        this.f4049b = str;
    }

    public static v3.y0 a(u uVar, String str) {
        v3.y0 c = uVar.f4048a.c(str);
        if (c != null) {
            return c;
        }
        throw new Exception(a2.l.n("Trying to load '", str, "' because using default policy, but it's unavailable"));
    }
}
