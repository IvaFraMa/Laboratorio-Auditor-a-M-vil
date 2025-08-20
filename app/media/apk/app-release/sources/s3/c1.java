package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a  reason: collision with root package name */
    public String f2656a;

    /* renamed from: b  reason: collision with root package name */
    public d0 f2657b;
    public g1 c;

    /* renamed from: d  reason: collision with root package name */
    public i1 f2658d;

    /* renamed from: e  reason: collision with root package name */
    public Double f2659e;

    /* renamed from: f  reason: collision with root package name */
    public Double f2660f;

    /* renamed from: g  reason: collision with root package name */
    public a1 f2661g;

    /* renamed from: h  reason: collision with root package name */
    public Double f2662h;

    /* renamed from: i  reason: collision with root package name */
    public Double f2663i;

    /* renamed from: j  reason: collision with root package name */
    public Long f2664j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f2665k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f2666l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c1.class != obj.getClass()) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f2656a.equals(c1Var.f2656a) && this.f2657b.equals(c1Var.f2657b) && Objects.equals(this.c, c1Var.c) && Objects.equals(this.f2658d, c1Var.f2658d) && Objects.equals(this.f2659e, c1Var.f2659e) && Objects.equals(this.f2660f, c1Var.f2660f) && Objects.equals(this.f2661g, c1Var.f2661g) && this.f2662h.equals(c1Var.f2662h) && this.f2663i.equals(c1Var.f2663i) && this.f2664j.equals(c1Var.f2664j) && this.f2665k.equals(c1Var.f2665k) && this.f2666l.equals(c1Var.f2666l);
    }

    public final int hashCode() {
        return Objects.hash(this.f2656a, this.f2657b, this.c, this.f2658d, this.f2659e, this.f2660f, this.f2661g, this.f2662h, this.f2663i, this.f2664j, this.f2665k, this.f2666l);
    }
}
