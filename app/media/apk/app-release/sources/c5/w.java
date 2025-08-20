package c5;
/* loaded from: classes.dex */
public class w extends x4.a implements k4.d {

    /* renamed from: f  reason: collision with root package name */
    public final i4.e f564f;

    public w(i4.e eVar, i4.j jVar) {
        super(jVar, true);
        this.f564f = eVar;
    }

    @Override // k4.d
    public final k4.d e() {
        i4.e eVar = this.f564f;
        if (eVar instanceof k4.d) {
            return (k4.d) eVar;
        }
        return null;
    }

    @Override // x4.x0
    public final void m(Object obj) {
        i4.e D = t0.a.D(this.f564f);
        if (obj instanceof x4.m) {
            obj = t0.a.t(((x4.m) obj).f4201a);
        }
        i.a(D, obj, null);
    }

    @Override // x4.x0
    public final void n(Object obj) {
        if (obj instanceof x4.m) {
            obj = t0.a.t(((x4.m) obj).f4201a);
        }
        this.f564f.j(obj);
    }
}
