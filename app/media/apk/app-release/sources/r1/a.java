package r1;

import java.util.AbstractMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class a implements Iterator {
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f2603d = false;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ b f2604e;

    public a(b bVar, int i5) {
        this.f2604e = bVar;
        this.c = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2603d) {
            if (this.c < 0) {
                return false;
            }
        } else if (this.c >= this.f2604e.c.length) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i5;
        b bVar = this.f2604e;
        Object[] objArr = bVar.c;
        int i6 = this.c;
        Object obj = objArr[i6];
        Object obj2 = bVar.f2605d[i6];
        if (this.f2603d) {
            i5 = i6 - 1;
        } else {
            i5 = i6 + 1;
        }
        this.c = i5;
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
    }
}
