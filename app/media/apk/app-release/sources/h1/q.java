package h1;

import java.util.Objects;
import m2.d0;
/* loaded from: classes.dex */
public final class q extends h {

    /* renamed from: e  reason: collision with root package name */
    public final transient Object[] f1403e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f1404f;

    /* renamed from: g  reason: collision with root package name */
    public final transient int f1405g;

    public q(Object[] objArr, int i5, int i6) {
        this.f1403e = objArr;
        this.f1404f = i5;
        this.f1405g = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        d0.h(i5, this.f1405g);
        Object obj = this.f1403e[(i5 * 2) + this.f1404f];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // h1.d
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1405g;
    }
}
