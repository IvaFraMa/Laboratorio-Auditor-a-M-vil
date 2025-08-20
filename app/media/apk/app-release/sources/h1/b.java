package h1;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class b implements Map {
    /* renamed from: a */
    public final String toString() {
        return ((e4.m) this).c.toString();
    }

    @Override // java.util.Map
    public final void clear() {
        ((e4.m) this).c.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return ((e4.m) this).c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return ((e4.m) this).c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return ((e4.m) this).c.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this && !((e4.m) this).c.equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return ((e4.m) this).c.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return ((e4.m) this).c.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((e4.m) this).c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return ((e4.m) this).c.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return ((e4.m) this).c.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        ((e4.m) this).c.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return ((e4.m) this).c.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return ((e4.m) this).c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return ((e4.m) this).c.values();
    }
}
