package com.google.protobuf;

import java.util.Map;
/* loaded from: classes.dex */
public final class b2 implements Map.Entry, Comparable {
    public final Comparable c;

    /* renamed from: d  reason: collision with root package name */
    public Object f660d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ x1 f661e;

    public b2(x1 x1Var, Comparable comparable, Object obj) {
        this.f661e = x1Var;
        this.c = comparable;
        this.f660d = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c.compareTo(((b2) obj).c);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.c;
        if (comparable != null ? comparable.equals(key) : key == null) {
            Object obj2 = this.f660d;
            Object value = entry.getValue();
            if (obj2 == null) {
                if (value == null) {
                    return true;
                }
            } else if (obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f660d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.c;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f660d;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i5 = x1.f807i;
        this.f661e.b();
        Object obj2 = this.f660d;
        this.f660d = obj;
        return obj2;
    }

    public final String toString() {
        return this.c + "=" + this.f660d;
    }
}
