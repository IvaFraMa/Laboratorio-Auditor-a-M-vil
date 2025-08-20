package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2890a;

    /* renamed from: b  reason: collision with root package name */
    public Long f2891b;
    public Long c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f2892d;

    /* renamed from: e  reason: collision with root package name */
    public Long f2893e;

    /* renamed from: f  reason: collision with root package name */
    public Double f2894f;

    /* renamed from: g  reason: collision with root package name */
    public g1 f2895g;

    /* renamed from: h  reason: collision with root package name */
    public Double f2896h;

    /* renamed from: i  reason: collision with root package name */
    public String f2897i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x0.class != obj.getClass()) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f2890a.equals(x0Var.f2890a) && this.f2891b.equals(x0Var.f2891b) && this.c.equals(x0Var.c) && this.f2892d.equals(x0Var.f2892d) && this.f2893e.equals(x0Var.f2893e) && this.f2894f.equals(x0Var.f2894f) && this.f2895g.equals(x0Var.f2895g) && this.f2896h.equals(x0Var.f2896h) && this.f2897i.equals(x0Var.f2897i);
    }

    public final int hashCode() {
        return Objects.hash(this.f2890a, this.f2891b, this.c, this.f2892d, this.f2893e, this.f2894f, this.f2895g, this.f2896h, this.f2897i);
    }
}
