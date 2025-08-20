package r1;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class n implements Iterable {
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2617d;

    public n(int i5) {
        int i6 = i5 + 1;
        int floor = (int) Math.floor(Math.log(i6) / Math.log(2.0d));
        this.f2617d = floor;
        this.c = (((long) Math.pow(2.0d, floor)) - 1) & i6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new m(this);
    }
}
