package x3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class o5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3941a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3942b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final double f3943d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f3944e;

    /* renamed from: f  reason: collision with root package name */
    public final h1.k f3945f;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r1.k() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o5(int r1, long r2, long r4, double r6, java.lang.Long r8, java.util.Set r9) {
        /*
            r0 = this;
            r0.<init>()
            r0.f3941a = r1
            r0.f3942b = r2
            r0.c = r4
            r0.f3943d = r6
            r0.f3944e = r8
            int r1 = h1.k.f1390e
            boolean r1 = r9 instanceof h1.k
            if (r1 == 0) goto L21
            boolean r1 = r9 instanceof java.util.SortedSet
            if (r1 != 0) goto L21
            r1 = r9
            h1.k r1 = (h1.k) r1
            boolean r2 = r1.k()
            if (r2 != 0) goto L21
            goto L2a
        L21:
            java.lang.Object[] r1 = r9.toArray()
            int r2 = r1.length
            h1.k r1 = h1.k.m(r2, r1)
        L2a:
            r0.f3945f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.o5.<init>(int, long, long, double, java.lang.Long, java.util.Set):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o5) {
            o5 o5Var = (o5) obj;
            return this.f3941a == o5Var.f3941a && this.f3942b == o5Var.f3942b && this.c == o5Var.c && Double.compare(this.f3943d, o5Var.f3943d) == 0 && x4.x.n(this.f3944e, o5Var.f3944e) && x4.x.n(this.f3945f, o5Var.f3945f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3941a), Long.valueOf(this.f3942b), Long.valueOf(this.c), Double.valueOf(this.f3943d), this.f3944e, this.f3945f});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.d(String.valueOf(this.f3941a), "maxAttempts");
        C.a(this.f3942b, "initialBackoffNanos");
        C.a(this.c, "maxBackoffNanos");
        C.d(String.valueOf(this.f3943d), "backoffMultiplier");
        C.b(this.f3944e, "perAttemptRecvTimeoutNanos");
        C.b(this.f3945f, "retryableStatusCodes");
        return C.toString();
    }
}
