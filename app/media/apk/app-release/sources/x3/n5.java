package x3;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class n5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3923a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3924b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicInteger f3925d;

    public n5(float f6, float f7) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f3925d = atomicInteger;
        this.c = (int) (f7 * 1000.0f);
        int i5 = (int) (f6 * 1000.0f);
        this.f3923a = i5;
        this.f3924b = i5 / 2;
        atomicInteger.set(i5);
    }

    public final boolean a() {
        AtomicInteger atomicInteger;
        int i5;
        int i6;
        do {
            atomicInteger = this.f3925d;
            i5 = atomicInteger.get();
            if (i5 == 0) {
                return false;
            }
            i6 = i5 - 1000;
        } while (!atomicInteger.compareAndSet(i5, Math.max(i6, 0)));
        return i6 > this.f3924b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n5) {
            n5 n5Var = (n5) obj;
            return this.f3923a == n5Var.f3923a && this.c == n5Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3923a), Integer.valueOf(this.c)});
    }
}
