package h1;

import java.util.AbstractMap;
import java.util.Objects;
import m2.d0;
/* loaded from: classes.dex */
public final class n extends h {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o f1396e;

    public n(o oVar) {
        this.f1396e = oVar;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        o oVar = this.f1396e;
        d0.h(i5, oVar.f1400i);
        int i6 = i5 * 2;
        int i7 = oVar.f1399h;
        Object[] objArr = oVar.f1398g;
        Object obj = objArr[i6 + i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i6 + (i7 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // h1.d
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1396e.f1400i;
    }
}
