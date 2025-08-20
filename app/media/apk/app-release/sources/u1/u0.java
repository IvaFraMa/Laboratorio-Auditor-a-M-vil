package u1;
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: g  reason: collision with root package name */
    public static final u0 f3094g = new u0(0, 0, 0, 0, null, 3);

    /* renamed from: a  reason: collision with root package name */
    public final int f3095a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3096b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3097d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3098e;

    /* renamed from: f  reason: collision with root package name */
    public final Exception f3099f;

    public u0(int i5, int i6, long j5, long j6, j0 j0Var, int i7) {
        this.f3095a = i5;
        this.f3096b = i6;
        this.c = j5;
        this.f3097d = j6;
        this.f3098e = i7;
        this.f3099f = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u0.class != obj.getClass()) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (this.f3095a == u0Var.f3095a && this.f3096b == u0Var.f3096b && this.c == u0Var.c && this.f3097d == u0Var.f3097d && this.f3098e == u0Var.f3098e) {
            Exception exc = u0Var.f3099f;
            Exception exc2 = this.f3099f;
            return exc2 != null ? exc2.equals(exc) : exc == null;
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.c;
        long j6 = this.f3097d;
        int d6 = (q.c0.d(this.f3098e) + (((((((this.f3095a * 31) + this.f3096b) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31)) * 31;
        Exception exc = this.f3099f;
        return d6 + (exc != null ? exc.hashCode() : 0);
    }
}
