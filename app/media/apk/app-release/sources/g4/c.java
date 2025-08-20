package g4;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class c implements Serializable {
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1353d;

    public c(Serializable serializable, Object obj) {
        this.c = serializable;
        this.f1353d = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return h4.i.b(this.c, cVar.c) && h4.i.b(this.f1353d, cVar.f1353d);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f1353d;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.c + ", " + this.f1353d + ')';
    }
}
