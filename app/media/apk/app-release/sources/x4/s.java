package x4;
/* loaded from: classes.dex */
public abstract class s extends i4.a implements i4.g {

    /* renamed from: d  reason: collision with root package name */
    public static final r f4213d = new r(0);

    public s() {
        super(i4.f.c);
    }

    public abstract void O(i4.j jVar, Runnable runnable);

    public boolean P() {
        return !(this instanceof h1);
    }

    @Override // i4.a, i4.j
    public final i4.j d(i4.i iVar) {
        h4.i.g(iVar, "key");
        boolean z5 = iVar instanceof i4.b;
        i4.k kVar = i4.k.c;
        if (z5) {
            i4.b bVar = (i4.b) iVar;
            i4.i iVar2 = this.c;
            h4.i.g(iVar2, "key");
            if ((iVar2 == bVar || bVar.f1531d == iVar2) && bVar.a(this) != null) {
                return kVar;
            }
        } else if (i4.f.c == iVar) {
            return kVar;
        }
        return this;
    }

    @Override // i4.a, i4.j
    public final i4.h p(i4.i iVar) {
        h4.i.g(iVar, "key");
        if (iVar instanceof i4.b) {
            i4.b bVar = (i4.b) iVar;
            i4.i iVar2 = this.c;
            h4.i.g(iVar2, "key");
            if (iVar2 != bVar && bVar.f1531d != iVar2) {
                return null;
            }
            i4.h a6 = bVar.a(this);
            if (!(a6 instanceof i4.h)) {
                return null;
            }
            return a6;
        } else if (i4.f.c != iVar) {
            return null;
        } else {
            return this;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + x.r(this);
    }
}
