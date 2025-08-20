package a2;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final long f32a;

    /* renamed from: b  reason: collision with root package name */
    public final b f33b;

    public c(long j5, b bVar) {
        this.f32a = j5;
        if (bVar != null) {
            this.f33b = bVar;
            return;
        }
        throw new NullPointerException("Null offset");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f32a == cVar.f32a && this.f33b.equals(cVar.f33b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f32a;
        return this.f33b.hashCode() ^ ((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "IndexState{sequenceNumber=" + this.f32a + ", offset=" + this.f33b + "}";
    }
}
