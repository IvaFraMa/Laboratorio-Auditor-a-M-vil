package h1;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class o extends k {

    /* renamed from: f  reason: collision with root package name */
    public final transient j f1397f;

    /* renamed from: g  reason: collision with root package name */
    public final transient Object[] f1398g;

    /* renamed from: h  reason: collision with root package name */
    public final transient int f1399h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final transient int f1400i;

    public o(j jVar, Object[] objArr, int i5) {
        this.f1397f = jVar;
        this.f1398g = objArr;
        this.f1400i = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f1397f.get(key));
        }
        return false;
    }

    @Override // h1.d
    public final int g(int i5, Object[] objArr) {
        return f().g(i5, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // h1.d
    public final boolean k() {
        return true;
    }

    @Override // h1.k
    public final h n() {
        return new n(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f1400i;
    }
}
