package l1;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f1906a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1907b;
    public final long c;

    public a(long j5, long j6, long j7) {
        this.f1906a = j5;
        this.f1907b = j6;
        this.c = j7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f1906a == aVar.f1906a && this.f1907b == aVar.f1907b && this.c == aVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f1906a;
        long j6 = this.f1907b;
        long j7 = this.c;
        return ((int) ((j7 >>> 32) ^ j7)) ^ ((((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f1906a + ", elapsedRealtime=" + this.f1907b + ", uptimeMillis=" + this.c + "}";
    }
}
