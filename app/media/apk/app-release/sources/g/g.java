package g;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class g implements Iterator {
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public int f1299d;

    /* renamed from: e  reason: collision with root package name */
    public int f1300e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1301f = false;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ k f1302g;

    public g(k kVar, int i5) {
        this.f1302g = kVar;
        this.c = i5;
        this.f1299d = kVar.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1300e < this.f1299d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            Object c = this.f1302g.c(this.f1300e, this.c);
            this.f1300e++;
            this.f1301f = true;
            return c;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f1301f) {
            throw new IllegalStateException();
        }
        int i5 = this.f1300e - 1;
        this.f1300e = i5;
        this.f1299d--;
        this.f1301f = false;
        this.f1302g.k(i5);
    }
}
