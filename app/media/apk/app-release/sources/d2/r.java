package d2;

import java.util.BitSet;
import v3.e1;
import v3.g1;
import v3.j1;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: g  reason: collision with root package name */
    public static final e1 f972g;

    /* renamed from: h  reason: collision with root package name */
    public static final e1 f973h;

    /* renamed from: i  reason: collision with root package name */
    public static final e1 f974i;

    /* renamed from: j  reason: collision with root package name */
    public static volatile String f975j;

    /* renamed from: a  reason: collision with root package name */
    public final e2.g f976a;

    /* renamed from: b  reason: collision with root package name */
    public final h4.i f977b;
    public final h4.i c;

    /* renamed from: d  reason: collision with root package name */
    public final u f978d;

    /* renamed from: e  reason: collision with root package name */
    public final String f979e;

    /* renamed from: f  reason: collision with root package name */
    public final v f980f;

    static {
        a.a aVar = j1.f3209d;
        BitSet bitSet = g1.f3193d;
        f972g = new e1("x-goog-api-client", aVar);
        f973h = new e1("google-cloud-resource-prefix", aVar);
        f974i = new e1("x-goog-request-params", aVar);
        f975j = "gl-java/";
    }

    public r(e2.g gVar, h4.i iVar, h4.i iVar2, a2.f fVar, v vVar, u uVar) {
        this.f976a = gVar;
        this.f980f = vVar;
        this.f977b = iVar;
        this.c = iVar2;
        this.f978d = uVar;
        this.f979e = String.format("projects/%s/databases/%s", fVar.c, fVar.f35d);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v3.j1] */
    public final j1 a() {
        ?? obj = new Object();
        int i5 = 1;
        obj.f(f972g, String.format("%s fire/%s grpc/", f975j, "25.1.3"));
        obj.f(f973h, this.f979e);
        obj.f(f974i, this.f979e);
        v vVar = this.f980f;
        if (vVar != null) {
            m mVar = (m) vVar;
            if (mVar.f952a.get() != null && mVar.f953b.get() != null) {
                f2.a aVar = (f2.a) ((f2.d) mVar.f952a.get());
                synchronized (aVar) {
                    long currentTimeMillis = System.currentTimeMillis();
                    f2.e eVar = (f2.e) aVar.f1255a.get();
                    if (eVar.g(currentTimeMillis)) {
                        eVar.e();
                        i5 = 3;
                    }
                }
                int d6 = q.c0.d(i5);
                if (d6 != 0) {
                    obj.f(m.f949d, Integer.toString(d6));
                }
                obj.f(m.f950e, ((j2.b) mVar.f953b.get()).a());
                l1.l lVar = mVar.c;
                if (lVar != null) {
                    String str = lVar.f1936b;
                    if (str.length() != 0) {
                        obj.f(m.f951f, str);
                    }
                }
            }
        }
        return obj;
    }
}
