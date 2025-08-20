package u1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3056a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3057b;
    public final boolean c = true;

    /* renamed from: d  reason: collision with root package name */
    public final long f3058d = 104857600;

    /* renamed from: e  reason: collision with root package name */
    public final v0 f3059e;

    public l0(k0 k0Var) {
        this.f3056a = k0Var.f3050a;
        this.f3057b = k0Var.f3051b;
        this.f3059e = k0Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l0.class != obj.getClass()) {
            return false;
        }
        l0 l0Var = (l0) obj;
        if (this.f3057b == l0Var.f3057b && this.c == l0Var.c && this.f3058d == l0Var.f3058d && this.f3056a.equals(l0Var.f3056a)) {
            return Objects.equals(this.f3059e, l0Var.f3059e);
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f3058d;
        int hashCode = ((((((this.f3056a.hashCode() * 31) + (this.f3057b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        v0 v0Var = this.f3059e;
        return hashCode + (v0Var != null ? v0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirebaseFirestoreSettings{host=");
        sb.append(this.f3056a);
        sb.append(", sslEnabled=");
        sb.append(this.f3057b);
        sb.append(", persistenceEnabled=");
        sb.append(this.c);
        sb.append(", cacheSizeBytes=");
        sb.append(this.f3058d);
        sb.append(", cacheSettings=");
        v0 v0Var = this.f3059e;
        sb.append(v0Var);
        if (sb.toString() == null) {
            return "null";
        }
        return v0Var.toString() + "}";
    }
}
