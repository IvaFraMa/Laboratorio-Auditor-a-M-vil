package y3;

import java.util.List;
/* loaded from: classes.dex */
public final class b implements a4.b {
    public final a4.b c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f4268d;

    public b(c cVar, a4.j jVar) {
        this.f4268d = cVar;
        this.c = jVar;
    }

    @Override // a4.b
    public final void C(o.d dVar) {
        this.c.C(dVar);
    }

    @Override // a4.b
    public final void H() {
        this.c.H();
    }

    @Override // a4.b
    public final void I(boolean z5, int i5, e5.e eVar, int i6) {
        this.c.I(z5, i5, eVar, i6);
    }

    @Override // a4.b
    public final void J(a4.a aVar, byte[] bArr) {
        this.c.J(aVar, bArr);
    }

    @Override // a4.b
    public final void N(long j5, int i5) {
        this.c.N(j5, i5);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    /* renamed from: a */
    public final void close() {
        this.c.close();
    }

    @Override // a4.b
    public final void e(boolean z5, int i5, List list) {
        this.c.e(z5, i5, list);
    }

    @Override // a4.b
    public final void flush() {
        this.c.flush();
    }

    @Override // a4.b
    public final void g(o.d dVar) {
        this.f4268d.f4279n++;
        this.c.g(dVar);
    }

    @Override // a4.b
    public final void x(int i5, int i6, boolean z5) {
        if (z5) {
            this.f4268d.f4279n++;
        }
        this.c.x(i5, i6, z5);
    }

    @Override // a4.b
    public final void y(int i5, a4.a aVar) {
        this.f4268d.f4279n++;
        this.c.y(i5, aVar);
    }

    @Override // a4.b
    public final int z() {
        return this.c.z();
    }
}
