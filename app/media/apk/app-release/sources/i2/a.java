package i2;

import h4.i;
import java.util.concurrent.Executor;
import l1.k;
import m1.b;
import m1.c;
import m1.d;
import p1.f;
import p1.u;
import x4.k0;
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: b  reason: collision with root package name */
    public static final a f1463b = new a(0);
    public static final a c = new a(1);

    /* renamed from: d  reason: collision with root package name */
    public static final a f1464d = new a(2);

    /* renamed from: e  reason: collision with root package name */
    public static final a f1465e = new a(3);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1466a;

    public /* synthetic */ a(int i5) {
        this.f1466a = i5;
    }

    public final k0 a(k kVar) {
        switch (this.f1466a) {
            case 0:
                Object f6 = kVar.f(new u(m1.a.class, Executor.class));
                i.f(f6, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f6);
            case 1:
                Object f7 = kVar.f(new u(c.class, Executor.class));
                i.f(f7, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f7);
            case 2:
                Object f8 = kVar.f(new u(b.class, Executor.class));
                i.f(f8, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f8);
            default:
                Object f9 = kVar.f(new u(d.class, Executor.class));
                i.f(f9, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new k0((Executor) f9);
        }
    }

    @Override // p1.f
    public final /* bridge */ /* synthetic */ Object d(k kVar) {
        switch (this.f1466a) {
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
