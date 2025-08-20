package h4;

import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class c extends d implements RandomAccess {
    public final d c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1422d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1423e;

    public c(d dVar, int i5, int i6) {
        i.g(dVar, "list");
        this.c = dVar;
        this.f1422d = i5;
        int f6 = dVar.f();
        if (i5 >= 0 && i6 <= f6) {
            if (i5 <= i6) {
                this.f1423e = i6 - i5;
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i5 + " > toIndex: " + i6);
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i5 + ", toIndex: " + i6 + ", size: " + f6);
    }

    @Override // h4.a
    public final int f() {
        return this.f1423e;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        int i6 = this.f1423e;
        if (i5 >= 0 && i5 < i6) {
            return this.c.get(this.f1422d + i5);
        }
        throw new IndexOutOfBoundsException("index: " + i5 + ", size: " + i6);
    }
}
