package e2;

import java.util.Date;
import z1.w0;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final g f1090a;

    /* renamed from: b  reason: collision with root package name */
    public final f f1091b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1092d;

    /* renamed from: e  reason: collision with root package name */
    public long f1093e;

    /* renamed from: h  reason: collision with root package name */
    public w0 f1096h;

    /* renamed from: g  reason: collision with root package name */
    public long f1095g = new Date().getTime();

    /* renamed from: f  reason: collision with root package name */
    public long f1094f = 0;

    public n(g gVar, f fVar, long j5, long j6) {
        this.f1090a = gVar;
        this.f1091b = fVar;
        this.c = j5;
        this.f1092d = j6;
        this.f1093e = j6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
        if (r0 > r2) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Runnable r12) {
        /*
            r11 = this;
            z1.w0 r0 = r11.f1096h
            if (r0 == 0) goto La
            r0.g()
            r0 = 0
            r11.f1096h = r0
        La:
            long r0 = r11.f1094f
            double r2 = java.lang.Math.random()
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r2 = r2 - r4
            long r4 = r11.f1094f
            double r4 = (double) r4
            double r2 = r2 * r4
            long r2 = (long) r2
            long r0 = r0 + r2
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            long r2 = r2.getTime()
            long r4 = r11.f1095g
            long r2 = r2 - r4
            r4 = 0
            long r2 = java.lang.Math.max(r4, r2)
            long r6 = r0 - r2
            long r6 = java.lang.Math.max(r4, r6)
            long r8 = r11.f1094f
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 <= 0) goto L64
            java.lang.Class<e2.n> r4 = e2.n.class
            java.lang.String r4 = r4.getSimpleName()
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r8 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            r5[r8] = r9
            long r8 = r11.f1094f
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r9 = 1
            r5[r9] = r8
            r8 = 2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5[r8] = r0
            r0 = 3
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r5[r0] = r1
            java.lang.String r0 = "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)"
            z3.d.p(r9, r4, r0, r5)
        L64:
            q.b r0 = new q.b
            r1 = 27
            r0.<init>(r11, r1, r12)
            e2.g r12 = r11.f1090a
            e2.f r1 = r11.f1091b
            z1.w0 r12 = r12.b(r1, r6, r0)
            r11.f1096h = r12
            long r0 = r11.f1094f
            double r0 = (double) r0
            r2 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r0 = r0 * r2
            long r0 = (long) r0
            r11.f1094f = r0
            long r2 = r11.c
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 >= 0) goto L88
        L85:
            r11.f1094f = r2
            goto L8f
        L88:
            long r2 = r11.f1093e
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 <= 0) goto L8f
            goto L85
        L8f:
            long r0 = r11.f1092d
            r11.f1093e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.n.a(java.lang.Runnable):void");
    }
}
