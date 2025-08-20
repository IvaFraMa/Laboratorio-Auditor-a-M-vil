package t4;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class b implements Iterator {
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2953d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2954e;

    /* renamed from: f  reason: collision with root package name */
    public int f2955f;

    public b(int i5, int i6, int i7) {
        this.c = i7;
        this.f2953d = i6;
        boolean z5 = true;
        if (i7 <= 0 ? i5 < i6 : i5 > i6) {
            z5 = false;
        }
        this.f2954e = z5;
        this.f2955f = z5 ? i5 : i6;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(b());
    }

    public final int b() {
        int i5 = this.f2955f;
        if (i5 != this.f2953d) {
            this.f2955f = this.c + i5;
        } else if (!this.f2954e) {
            throw new NoSuchElementException();
        } else {
            this.f2954e = false;
        }
        return i5;
    }

    public final void c() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2954e;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        c();
        throw null;
    }
}
