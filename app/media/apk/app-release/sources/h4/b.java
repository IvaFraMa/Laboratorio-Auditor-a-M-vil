package h4;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import v3.x0;
/* loaded from: classes.dex */
public final class b extends r1.m implements ListIterator {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f1421f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i5) {
        super(dVar);
        this.f1421f = dVar;
        x0.c(i5, dVar.f());
        this.f2615d = i5;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2615d > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2615d;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i5 = this.f2615d - 1;
            this.f2615d = i5;
            return this.f1421f.get(i5);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2615d - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
