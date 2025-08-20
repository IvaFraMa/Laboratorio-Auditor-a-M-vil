package e;

import java.util.Map;
/* loaded from: classes.dex */
public final class c implements Map.Entry {
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1041d;

    /* renamed from: e  reason: collision with root package name */
    public c f1042e;

    /* renamed from: f  reason: collision with root package name */
    public c f1043f;

    public c(Object obj, Object obj2) {
        this.c = obj;
        this.f1041d = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.c.equals(cVar.c) && this.f1041d.equals(cVar.f1041d);
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f1041d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.c.hashCode() ^ this.f1041d.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.c + "=" + this.f1041d;
    }
}
