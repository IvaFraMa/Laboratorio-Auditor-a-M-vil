package d0;

import java.util.List;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final List f857a;

    public o(List list) {
        this.f857a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !h4.i.b(o.class, obj.getClass())) {
            return false;
        }
        return h4.i.b(this.f857a, ((o) obj).f857a);
    }

    public final int hashCode() {
        return this.f857a.hashCode();
    }

    public final String toString() {
        return h4.m.I(this.f857a, "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
