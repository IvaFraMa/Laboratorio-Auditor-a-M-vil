package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public int f754a;

    /* renamed from: b  reason: collision with root package name */
    public int f755b = 100;
    public int c = Integer.MAX_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public o.d f756d;

    public static int b(int i5) {
        return (-(i5 & 1)) ^ (i5 >>> 1);
    }

    public static long c(long j5) {
        return (-(j5 & 1)) ^ (j5 >>> 1);
    }

    public static o f(byte[] bArr, int i5, int i6, boolean z5) {
        o oVar = new o(bArr, i5, i6, z5);
        try {
            oVar.h(i6);
            return oVar;
        } catch (q0 e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public abstract boolean A(int i5);

    public final void B() {
        int x5;
        do {
            x5 = x();
            if (x5 == 0) {
                return;
            }
            int i5 = this.f754a;
            if (i5 < this.f755b) {
                this.f754a = i5 + 1;
                this.f754a--;
            } else {
                throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
        } while (A(x5));
    }

    public abstract void a(int i5);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int i5);

    public abstract int h(int i5);

    public abstract boolean i();

    public abstract m j();

    public abstract double k();

    public abstract int l();

    public abstract int m();

    public abstract long n();

    public abstract float o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract String v();

    public abstract String w();

    public abstract int x();

    public abstract int y();

    public abstract long z();
}
