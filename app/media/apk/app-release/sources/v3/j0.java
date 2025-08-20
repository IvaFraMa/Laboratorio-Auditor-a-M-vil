package v3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3205a;

    /* renamed from: b  reason: collision with root package name */
    public final i0 f3206b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final m0 f3207d;

    /* renamed from: e  reason: collision with root package name */
    public final m0 f3208e;

    public j0(String str, i0 i0Var, long j5, m0 m0Var, m0 m0Var2) {
        this.f3205a = str;
        m2.d0.j(i0Var, "severity");
        this.f3206b = i0Var;
        this.c = j5;
        this.f3207d = m0Var;
        this.f3208e = m0Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            return x4.x.n(this.f3205a, j0Var.f3205a) && x4.x.n(this.f3206b, j0Var.f3206b) && this.c == j0Var.c && x4.x.n(this.f3207d, j0Var.f3207d) && x4.x.n(this.f3208e, j0Var.f3208e);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3205a, this.f3206b, Long.valueOf(this.c), this.f3207d, this.f3208e});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3205a, "description");
        C.b(this.f3206b, "severity");
        C.a(this.c, "timestampNanos");
        C.b(this.f3207d, "channelRef");
        C.b(this.f3208e, "subchannelRef");
        return C.toString();
    }
}
