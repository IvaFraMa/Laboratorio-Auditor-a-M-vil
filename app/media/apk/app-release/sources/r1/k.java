package r1;
/* loaded from: classes.dex */
public final class k extends l {
    @Override // r1.j
    public final boolean g() {
        return true;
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
        return new l(obj, obj2, jVar, jVar2);
    }

    @Override // r1.l
    public final int m() {
        return 1;
    }

    @Override // r1.j
    public final int size() {
        return this.f2614d.size() + this.c.size() + 1;
    }
}
