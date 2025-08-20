package r1;
/* loaded from: classes.dex */
public final class h extends l {

    /* renamed from: e  reason: collision with root package name */
    public int f2610e;

    public h(Object obj, Object obj2, j jVar, j jVar2) {
        super(obj, obj2, jVar, jVar2);
        this.f2610e = -1;
    }

    @Override // r1.j
    public final boolean g() {
        return false;
    }

    @Override // r1.l
    public final l k(Object obj, Object obj2, j jVar, j jVar2) {
        if (obj == null) {
            obj = this.f2612a;
        }
        if (obj2 == null) {
            obj2 = this.f2613b;
        }
        if (jVar == null) {
            jVar = this.c;
        }
        if (jVar2 == null) {
            jVar2 = this.f2614d;
        }
        return new h(obj, obj2, jVar, jVar2);
    }

    @Override // r1.l
    public final int m() {
        return 2;
    }

    @Override // r1.l
    public final void q(l lVar) {
        if (this.f2610e == -1) {
            this.c = lVar;
            return;
        }
        throw new IllegalStateException("Can't set left after using size");
    }

    @Override // r1.j
    public final int size() {
        if (this.f2610e == -1) {
            this.f2610e = this.f2614d.size() + this.c.size() + 1;
        }
        return this.f2610e;
    }
}
