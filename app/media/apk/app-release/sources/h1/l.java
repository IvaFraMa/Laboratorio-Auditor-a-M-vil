package h1;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class l extends u {
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1392d;

    public l(Object obj) {
        this.f1392d = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c) {
            throw new NoSuchElementException();
        }
        this.c = true;
        return this.f1392d;
    }
}
