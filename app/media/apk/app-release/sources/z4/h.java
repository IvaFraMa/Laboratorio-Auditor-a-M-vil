package z4;
/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f4687a;

    public h(Throwable th) {
        this.f4687a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (h4.i.b(this.f4687a, ((h) obj).f4687a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f4687a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // z4.i
    public final String toString() {
        return "Closed(" + this.f4687a + ')';
    }
}
