package z1;

import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: f  reason: collision with root package name */
    public static final long f4472f = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: g  reason: collision with root package name */
    public static final long f4473g = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: a  reason: collision with root package name */
    public final androidx.lifecycle.l0 f4474a;

    /* renamed from: b  reason: collision with root package name */
    public final v0.g f4475b;
    public final g1.j c;

    /* renamed from: d  reason: collision with root package name */
    public final g1.j f4476d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4477e;

    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.lifecycle.l0, java.lang.Object] */
    public g(v0.g gVar, e2.g gVar2, final r rVar) {
        g1.j jVar = new g1.j() { // from class: z1.f
            @Override // g1.j
            public final Object get() {
                int i5 = r2;
                r rVar2 = rVar;
                switch (i5) {
                    case 0:
                        return rVar2.f4535b;
                    default:
                        return rVar2.f4538f;
                }
            }
        };
        g1.j jVar2 = new g1.j() { // from class: z1.f
            @Override // g1.j
            public final Object get() {
                int i5 = r2;
                r rVar2 = rVar;
                switch (i5) {
                    case 0:
                        return rVar2.f4535b;
                    default:
                        return rVar2.f4538f;
                }
            }
        };
        this.f4477e = 50;
        this.f4475b = gVar;
        ?? obj = new Object();
        obj.c = this;
        obj.f281b = gVar2;
        this.f4474a = obj;
        this.c = jVar;
        this.f4476d = jVar2;
    }
}
