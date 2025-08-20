package p1;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final u f2404a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2405b;

    public k(u uVar, boolean z5) {
        this.f2404a = uVar;
        this.f2405b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            return kVar.f2404a.equals(this.f2404a) && kVar.f2405b == this.f2405b;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2404a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f2405b).hashCode();
    }
}
