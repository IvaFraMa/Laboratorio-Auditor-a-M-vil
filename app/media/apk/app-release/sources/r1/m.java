package r1;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public class m implements Iterator {
    public final /* synthetic */ int c = 1;

    /* renamed from: d  reason: collision with root package name */
    public int f2615d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f2616e;

    public m(h4.d dVar) {
        this.f2616e = dVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5 = this.c;
        Object obj = this.f2616e;
        switch (i5) {
            case 0:
                if (this.f2615d < 0) {
                    return false;
                }
                return true;
            case 1:
                if (this.f2615d >= ((h4.d) obj).f()) {
                    return false;
                }
                return true;
            default:
                if (this.f2615d >= ((Object[]) obj).length) {
                    return false;
                }
                return true;
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [r1.o, java.lang.Object] */
    @Override // java.util.Iterator
    public final Object next() {
        boolean z5;
        int i5 = this.c;
        Object obj = this.f2616e;
        switch (i5) {
            case 0:
                long j5 = ((n) obj).c;
                int i6 = this.f2615d;
                long j6 = j5 & (1 << i6);
                ?? obj2 = new Object();
                if (j6 == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                obj2.f2618a = z5;
                obj2.f2619b = (int) Math.pow(2.0d, i6);
                this.f2615d--;
                return obj2;
            case 1:
                if (hasNext()) {
                    int i7 = this.f2615d;
                    this.f2615d = i7 + 1;
                    return ((h4.d) obj).get(i7);
                }
                throw new NoSuchElementException();
            default:
                try {
                    int i8 = this.f2615d;
                    this.f2615d = i8 + 1;
                    return ((Object[]) obj)[i8];
                } catch (ArrayIndexOutOfBoundsException e6) {
                    this.f2615d--;
                    throw new NoSuchElementException(e6.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.c) {
            case 0:
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(n nVar) {
        this.f2616e = nVar;
        this.f2615d = nVar.f2617d - 1;
    }

    public m(Object[] objArr) {
        this.f2616e = objArr;
    }
}
