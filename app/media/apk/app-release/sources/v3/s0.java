package v3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: e  reason: collision with root package name */
    public static final s0 f3266e = new s0(null, null, y1.f3315e, false);

    /* renamed from: a  reason: collision with root package name */
    public final f f3267a;

    /* renamed from: b  reason: collision with root package name */
    public final j f3268b;
    public final y1 c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3269d;

    public s0(f fVar, e4.r rVar, y1 y1Var, boolean z5) {
        this.f3267a = fVar;
        this.f3268b = rVar;
        m2.d0.j(y1Var, "status");
        this.c = y1Var;
        this.f3269d = z5;
    }

    public static s0 a(y1 y1Var) {
        m2.d0.d("error status shouldn't be OK", !y1Var.e());
        return new s0(null, null, y1Var, false);
    }

    public static s0 b(f fVar, e4.r rVar) {
        m2.d0.j(fVar, "subchannel");
        return new s0(fVar, rVar, y1.f3315e, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            return x4.x.n(this.f3267a, s0Var.f3267a) && x4.x.n(this.c, s0Var.c) && x4.x.n(this.f3268b, s0Var.f3268b) && this.f3269d == s0Var.f3269d;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3267a, this.c, this.f3268b, Boolean.valueOf(this.f3269d)});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3267a, "subchannel");
        C.b(this.f3268b, "streamTracerFactory");
        C.b(this.c, "status");
        C.c("drop", this.f3269d);
        return C.toString();
    }
}
