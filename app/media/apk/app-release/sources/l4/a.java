package l4;

import h4.d;
import h4.i;
import java.io.Serializable;
/* loaded from: classes.dex */
public final class a extends d implements Serializable {
    @Override // h4.a, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r42 = (Enum) obj;
        i.g(r42, "element");
        int ordinal = r42.ordinal();
        i.g(null, "<this>");
        if (ordinal < 0) {
            return false;
        }
        throw null;
    }

    @Override // h4.a
    public final int f() {
        throw null;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        throw null;
    }

    @Override // h4.d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        i.g(r42, "element");
        int ordinal = r42.ordinal();
        i.g(null, "<this>");
        if (ordinal < 0) {
            return -1;
        }
        throw null;
    }

    @Override // h4.d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r22 = (Enum) obj;
        i.g(r22, "element");
        return indexOf(r22);
    }
}
