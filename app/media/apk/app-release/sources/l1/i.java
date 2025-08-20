package l1;

import java.util.concurrent.Executor;
import p1.u;
import x4.k0;
/* loaded from: classes.dex */
public final class i implements p1.f {

    /* renamed from: b  reason: collision with root package name */
    public static final i f1925b = new i(0);
    public static final i c = new i(1);

    /* renamed from: d  reason: collision with root package name */
    public static final i f1926d = new i(2);

    /* renamed from: e  reason: collision with root package name */
    public static final i f1927e = new i(3);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1928a;

    public /* synthetic */ i(int i5) {
        this.f1928a = i5;
    }

    public final k0 a(k kVar) {
        switch (this.f1928a) {
            case 0:
                Object f6 = kVar.f(new u(m1.a.class, Executor.class));
                h4.i.f(f6, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f6);
            case 1:
                Object f7 = kVar.f(new u(m1.c.class, Executor.class));
                h4.i.f(f7, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f7);
            case 2:
                Object f8 = kVar.f(new u(m1.b.class, Executor.class));
                h4.i.f(f8, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f8);
            default:
                Object f9 = kVar.f(new u(m1.d.class, Executor.class));
                h4.i.f(f9, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f9);
        }
    }

    @Override // p1.f
    public final /* bridge */ /* synthetic */ Object d(k kVar) {
        switch (this.f1928a) {
            case 0:
                return a(kVar);
            case 1:
                return a(kVar);
            case 2:
                return a(kVar);
            default:
                return a(kVar);
        }
    }
}
