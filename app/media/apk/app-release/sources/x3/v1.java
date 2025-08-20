package x3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4077a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4078b;
    public final h1.k c;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r1.k() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v1(int r1, long r2, java.util.Set r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f4077a = r1
            r0.f4078b = r2
            int r1 = h1.k.f1390e
            boolean r1 = r4 instanceof h1.k
            if (r1 == 0) goto L1b
            boolean r1 = r4 instanceof java.util.SortedSet
            if (r1 != 0) goto L1b
            r1 = r4
            h1.k r1 = (h1.k) r1
            boolean r2 = r1.k()
            if (r2 != 0) goto L1b
            goto L24
        L1b:
            java.lang.Object[] r1 = r4.toArray()
            int r2 = r1.length
            h1.k r1 = h1.k.m(r2, r1)
        L24:
            r0.c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.v1.<init>(int, long, java.util.Set):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v1.class != obj.getClass()) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f4077a == v1Var.f4077a && this.f4078b == v1Var.f4078b && x4.x.n(this.c, v1Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4077a), Long.valueOf(this.f4078b), this.c});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.d(String.valueOf(this.f4077a), "maxAttempts");
        C.a(this.f4078b, "hedgingDelayNanos");
        C.b(this.c, "nonFatalStatusCodes");
        return C.toString();
    }
}
