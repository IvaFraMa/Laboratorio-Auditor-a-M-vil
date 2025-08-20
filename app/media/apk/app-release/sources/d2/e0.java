package d2;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final com.google.protobuf.n f906a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f907b;
    public final r1.g c;

    /* renamed from: d  reason: collision with root package name */
    public final r1.g f908d;

    /* renamed from: e  reason: collision with root package name */
    public final r1.g f909e;

    public e0(com.google.protobuf.n nVar, boolean z5, r1.g gVar, r1.g gVar2, r1.g gVar3) {
        this.f906a = nVar;
        this.f907b = z5;
        this.c = gVar;
        this.f908d = gVar2;
        this.f909e = gVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.f907b == e0Var.f907b && this.f906a.equals(e0Var.f906a) && this.c.equals(e0Var.c) && this.f908d.equals(e0Var.f908d)) {
            return this.f909e.equals(e0Var.f909e);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.c.c.hashCode();
        int hashCode2 = this.f908d.c.hashCode();
        return this.f909e.c.hashCode() + ((hashCode2 + ((hashCode + (((this.f906a.hashCode() * 31) + (this.f907b ? 1 : 0)) * 31)) * 31)) * 31);
    }
}
