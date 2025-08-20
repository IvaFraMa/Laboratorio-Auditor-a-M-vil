package x3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    public String f3866a;

    /* renamed from: b  reason: collision with root package name */
    public v3.c f3867b;
    public String c;

    /* renamed from: d  reason: collision with root package name */
    public v3.h0 f3868d;

    public final boolean equals(Object obj) {
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            return this.f3866a.equals(m0Var.f3866a) && this.f3867b.equals(m0Var.f3867b) && x4.x.n(this.c, m0Var.c) && x4.x.n(this.f3868d, m0Var.f3868d);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3866a, this.f3867b, this.c, this.f3868d});
    }
}
