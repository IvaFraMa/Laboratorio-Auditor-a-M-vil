package u1;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f3028a;

    /* renamed from: b  reason: collision with root package name */
    public final e1 f3029b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3030d;

    public i(e1 e1Var, int i5, int i6, int i7) {
        this.f3028a = i5;
        this.f3029b = e1Var;
        this.c = i6;
        this.f3030d = i7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            return q.c0.b(this.f3028a, iVar.f3028a) && this.f3029b.equals(iVar.f3029b) && this.c == iVar.c && this.f3030d == iVar.f3030d;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3029b.hashCode() + (q.c0.d(this.f3028a) * 31)) * 31) + this.c) * 31) + this.f3030d;
    }
}
