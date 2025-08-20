package s3;

import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class r1 {

    /* renamed from: a  reason: collision with root package name */
    public String f2834a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2835b;
    public Long c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f2836d;

    /* renamed from: e  reason: collision with root package name */
    public List f2837e;

    /* renamed from: f  reason: collision with root package name */
    public List f2838f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f2839g;

    /* renamed from: h  reason: collision with root package name */
    public Long f2840h;

    /* renamed from: i  reason: collision with root package name */
    public Long f2841i;

    /* renamed from: j  reason: collision with root package name */
    public Long f2842j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r1.class != obj.getClass()) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return this.f2834a.equals(r1Var.f2834a) && this.f2835b.equals(r1Var.f2835b) && this.c.equals(r1Var.c) && this.f2836d.equals(r1Var.f2836d) && this.f2837e.equals(r1Var.f2837e) && this.f2838f.equals(r1Var.f2838f) && this.f2839g.equals(r1Var.f2839g) && this.f2840h.equals(r1Var.f2840h) && this.f2841i.equals(r1Var.f2841i) && this.f2842j.equals(r1Var.f2842j);
    }

    public final int hashCode() {
        return Objects.hash(this.f2834a, this.f2835b, this.c, this.f2836d, this.f2837e, this.f2838f, this.f2839g, this.f2840h, this.f2841i, this.f2842j);
    }
}
