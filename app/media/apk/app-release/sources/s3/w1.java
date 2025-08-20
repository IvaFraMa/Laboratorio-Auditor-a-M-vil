package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class w1 {

    /* renamed from: a  reason: collision with root package name */
    public String f2883a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2884b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Long f2885d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f2886e;

    /* renamed from: f  reason: collision with root package name */
    public Long f2887f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w1.class != obj.getClass()) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.f2883a.equals(w1Var.f2883a) && this.f2884b.equals(w1Var.f2884b) && this.c.equals(w1Var.c) && this.f2885d.equals(w1Var.f2885d) && this.f2886e.equals(w1Var.f2886e) && this.f2887f.equals(w1Var.f2887f);
    }

    public final int hashCode() {
        return Objects.hash(this.f2883a, this.f2884b, this.c, this.f2885d, this.f2886e, this.f2887f);
    }
}
