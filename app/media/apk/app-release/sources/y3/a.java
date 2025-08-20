package y3;

import x3.s0;
/* loaded from: classes.dex */
public final class a extends s0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4266e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f4267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, int i5) {
        super(cVar);
        this.f4266e = i5;
        if (i5 != 1) {
            this.f4267f = cVar;
            f4.b.c();
            return;
        }
        this.f4267f = cVar;
        super(cVar);
        f4.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [e5.e, java.lang.Object] */
    private void c() {
        c cVar;
        int i5;
        ?? obj = new Object();
        f4.b.d();
        try {
            f4.b.b();
            synchronized (this.f4267f.c) {
                e5.e eVar = this.f4267f.f4269d;
                obj.s(eVar, eVar.a());
                cVar = this.f4267f;
                cVar.f4273h = false;
                i5 = cVar.f4280o;
            }
            cVar.f4276k.s(obj, obj.f1197d);
            synchronized (this.f4267f.c) {
                this.f4267f.f4280o -= i5;
            }
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [e5.e, java.lang.Object] */
    @Override // x3.s0
    public final void a() {
        c cVar;
        switch (this.f4266e) {
            case 0:
                c();
                return;
            default:
                ?? obj = new Object();
                f4.b.d();
                try {
                    f4.b.b();
                    synchronized (this.f4267f.c) {
                        e5.e eVar = this.f4267f.f4269d;
                        obj.s(eVar, eVar.f1197d);
                        cVar = this.f4267f;
                        cVar.f4274i = false;
                    }
                    cVar.f4276k.s(obj, obj.f1197d);
                    this.f4267f.f4276k.flush();
                    f4.b.f1274a.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        f4.b.f1274a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
        }
    }
}
