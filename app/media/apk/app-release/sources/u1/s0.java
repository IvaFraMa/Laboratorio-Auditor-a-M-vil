package u1;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    public Executor f3086a;

    /* renamed from: b  reason: collision with root package name */
    public p1.a f3087b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s0.class != obj.getClass()) {
            return false;
        }
        return this.f3087b.equals(((s0) obj).f3087b);
    }

    public final int hashCode() {
        return this.f3087b.hashCode();
    }
}
