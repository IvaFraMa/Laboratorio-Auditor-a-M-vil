package s3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class q implements r {

    /* renamed from: a  reason: collision with root package name */
    public final t2.c f2826a;

    /* renamed from: b  reason: collision with root package name */
    public final b1.y f2827b;

    public q(t2.c cVar, b1.y yVar) {
        this.f2826a = cVar;
        this.f2827b = yVar;
    }

    @Override // s3.r
    public final void a(d2.b bVar) {
        this.f2826a.d(bVar);
    }

    @Override // s3.r
    public final void c(ArrayList arrayList) {
        this.f2826a.e(arrayList);
    }

    @Override // s3.r
    public final void g(int i5) {
        t2.c cVar = this.f2826a;
        cVar.f2928e = i5;
        cVar.f2931h = t2.c.b(i5, i5 / 3.0d);
        cVar.f2933j = cVar.c(cVar.f2928e);
    }

    @Override // s3.r
    public final void i(double d6) {
        t2.c cVar = this.f2826a;
        cVar.f2934k = d6;
        cVar.e(cVar.c);
    }

    @Override // s3.r
    public final void k(double d6) {
        t2.c cVar = this.f2826a;
        cVar.f2932i = d6;
        cVar.d(cVar.f2929f);
    }
}
