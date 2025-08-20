package x3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
/* loaded from: classes.dex */
public final class z3 implements Closeable, t0 {
    public x3 c;

    /* renamed from: d  reason: collision with root package name */
    public int f4151d;

    /* renamed from: e  reason: collision with root package name */
    public final f6 f4152e;

    /* renamed from: f  reason: collision with root package name */
    public final l6 f4153f;

    /* renamed from: g  reason: collision with root package name */
    public v3.o f4154g;

    /* renamed from: h  reason: collision with root package name */
    public u1 f4155h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f4156i;

    /* renamed from: j  reason: collision with root package name */
    public int f4157j;

    /* renamed from: k  reason: collision with root package name */
    public int f4158k;

    /* renamed from: l  reason: collision with root package name */
    public int f4159l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4160m;

    /* renamed from: n  reason: collision with root package name */
    public o0 f4161n;

    /* renamed from: o  reason: collision with root package name */
    public o0 f4162o;
    public long p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4163q;

    /* renamed from: r  reason: collision with root package name */
    public int f4164r;

    /* renamed from: s  reason: collision with root package name */
    public int f4165s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4166t;

    /* renamed from: u  reason: collision with root package name */
    public volatile boolean f4167u;

    public z3(x3 x3Var, int i5, f6 f6Var, l6 l6Var) {
        v3.n nVar = v3.n.f3229a;
        this.f4158k = 1;
        this.f4159l = 5;
        this.f4162o = new o0();
        this.f4163q = false;
        this.f4164r = -1;
        this.f4166t = false;
        this.f4167u = false;
        m2.d0.j(x3Var, "sink");
        this.c = x3Var;
        this.f4154g = nVar;
        this.f4151d = i5;
        this.f4152e = f6Var;
        m2.d0.j(l6Var, "transportTracer");
        this.f4153f = l6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
        if (r7.f4162o.f3934e == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            r7 = this;
            boolean r0 = r7.f4163q
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r7.f4163q = r0
        L8:
            r1 = 0
            boolean r2 = r7.f4167u     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto L53
            long r2 = r7.p     // Catch: java.lang.Throwable -> L30
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L53
            boolean r2 = r7.R()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L53
            int r2 = r7.f4158k     // Catch: java.lang.Throwable -> L30
            int r2 = q.c0.d(r2)     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L4f
            if (r2 != r0) goto L32
            r7.P()     // Catch: java.lang.Throwable -> L30
            long r2 = r7.p     // Catch: java.lang.Throwable -> L30
            r4 = 1
            long r2 = r2 - r4
            r7.p = r2     // Catch: java.lang.Throwable -> L30
            goto L8
        L30:
            r0 = move-exception
            goto L7e
        L32:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30
            r2.<init>()     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = "Invalid state: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L30
            int r3 = r7.f4158k     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = o3.e0.r(r3)     // Catch: java.lang.Throwable -> L30
            r2.append(r3)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L30
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L30
            throw r0     // Catch: java.lang.Throwable -> L30
        L4f:
            r7.Q()     // Catch: java.lang.Throwable -> L30
            goto L8
        L53:
            boolean r2 = r7.f4167u     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L5d
            r7.close()     // Catch: java.lang.Throwable -> L30
            r7.f4163q = r1
            return
        L5d:
            boolean r2 = r7.f4166t     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L7b
            x3.u1 r2 = r7.f4155h     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L72
            boolean r3 = r2.f4058k     // Catch: java.lang.Throwable -> L30
            r0 = r0 ^ r3
            java.lang.String r3 = "GzipInflatingBuffer is closed"
            m2.d0.n(r3, r0)     // Catch: java.lang.Throwable -> L30
            boolean r0 = r2.f4063q     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L7b
            goto L78
        L72:
            x3.o0 r0 = r7.f4162o     // Catch: java.lang.Throwable -> L30
            int r0 = r0.f3934e     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L7b
        L78:
            r7.close()     // Catch: java.lang.Throwable -> L30
        L7b:
            r7.f4163q = r1
            return
        L7e:
            r7.f4163q = r1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.z3.B():void");
    }

    public final boolean O() {
        return this.f4162o == null && this.f4155h == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [x3.u4, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v3, types: [x3.u4, java.io.InputStream] */
    public final void P() {
        y3 y3Var;
        int i5 = this.f4164r;
        long j5 = this.f4165s;
        f6 f6Var = this.f4152e;
        for (m2.d0 d0Var : f6Var.f3715a) {
            d0Var.r(i5, j5);
        }
        this.f4165s = 0;
        if (this.f4160m) {
            v3.o oVar = this.f4154g;
            if (oVar != v3.n.f3229a) {
                try {
                    o0 o0Var = this.f4161n;
                    v4 v4Var = w4.f4092a;
                    ?? inputStream = new InputStream();
                    m2.d0.j(o0Var, "buffer");
                    inputStream.c = o0Var;
                    y3Var = new y3(oVar.b(inputStream), this.f4151d, f6Var);
                } catch (IOException e6) {
                    throw new RuntimeException(e6);
                }
            } else {
                throw new v3.a2(v3.y1.f3323m.g("Can't decode compressed gRPC message as compression not configured"));
            }
        } else {
            long j6 = this.f4161n.f3934e;
            for (m2.d0 d0Var2 : f6Var.f3715a) {
                d0Var2.s(j6);
            }
            o0 o0Var2 = this.f4161n;
            v4 v4Var2 = w4.f4092a;
            ?? inputStream2 = new InputStream();
            m2.d0.j(o0Var2, "buffer");
            inputStream2.c = o0Var2;
            y3Var = inputStream2;
        }
        this.f4161n.getClass();
        this.f4161n = null;
        this.c.a(new w(y3Var));
        this.f4158k = 1;
        this.f4159l = 5;
    }

    public final void Q() {
        boolean z5;
        int A = this.f4161n.A();
        if ((A & 254) == 0) {
            if ((A & 1) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f4160m = z5;
            o0 o0Var = this.f4161n;
            o0Var.a(4);
            int A2 = o0Var.A() | (o0Var.A() << 24) | (o0Var.A() << 16) | (o0Var.A() << 8);
            this.f4159l = A2;
            if (A2 >= 0 && A2 <= this.f4151d) {
                int i5 = this.f4164r + 1;
                this.f4164r = i5;
                for (m2.d0 d0Var : this.f4152e.f3715a) {
                    d0Var.q(i5);
                }
                l6 l6Var = this.f4153f;
                l6Var.f3863b.a();
                ((r4) l6Var.f3862a).a();
                this.f4158k = 2;
                return;
            }
            throw new v3.a2(v3.y1.f3321k.g(String.format(Locale.US, "gRPC message exceeds maximum size %d: %d", Integer.valueOf(this.f4151d), Integer.valueOf(this.f4159l))));
        }
        throw new v3.a2(v3.y1.f3323m.g("gRPC frame header malformed: reserved bits not zero"));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087 A[Catch: all -> 0x002d, DataFormatException -> 0x0033, IOException -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0035, DataFormatException -> 0x0033, blocks: (B:14:0x0023, B:16:0x0027, B:26:0x0043, B:38:0x0087, B:25:0x0037), top: B:79:0x0023, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean R() {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.z3.R():boolean");
    }

    @Override // x3.t0
    public final void a(int i5) {
        m2.d0.d("numMessages must be > 0", i5 > 0);
        if (O()) {
            return;
        }
        this.p += i5;
        B();
    }

    @Override // x3.t0
    public final void b(t4 t4Var) {
        m2.d0.j(t4Var, "data");
        boolean z5 = true;
        try {
            if (!O() && !this.f4166t) {
                u1 u1Var = this.f4155h;
                if (u1Var != null) {
                    m2.d0.n("GzipInflatingBuffer is closed", !u1Var.f4058k);
                    u1Var.c.b(t4Var);
                    u1Var.f4063q = false;
                } else {
                    this.f4162o.b(t4Var);
                }
                try {
                    B();
                    return;
                } catch (Throwable th) {
                    th = th;
                    z5 = false;
                    if (z5) {
                        t4Var.close();
                    }
                    throw th;
                }
            }
            t4Var.close();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, x3.t0
    public final void close() {
        boolean z5;
        if (O()) {
            return;
        }
        o0 o0Var = this.f4161n;
        boolean z6 = true;
        if (o0Var != null && o0Var.f3934e > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        try {
            u1 u1Var = this.f4155h;
            if (u1Var != null) {
                if (!z5) {
                    m2.d0.n("GzipInflatingBuffer is closed", !u1Var.f4058k);
                    if (u1Var.f4052e.g() == 0 && u1Var.f4057j == 1) {
                        z6 = false;
                    }
                }
                this.f4155h.close();
                z5 = z6;
            }
            o0 o0Var2 = this.f4162o;
            if (o0Var2 != null) {
                o0Var2.close();
            }
            o0 o0Var3 = this.f4161n;
            if (o0Var3 != null) {
                o0Var3.close();
            }
            this.f4155h = null;
            this.f4162o = null;
            this.f4161n = null;
            this.c.c(z5);
        } catch (Throwable th) {
            this.f4155h = null;
            this.f4162o = null;
            this.f4161n = null;
            throw th;
        }
    }

    @Override // x3.t0
    public final void d(int i5) {
        this.f4151d = i5;
    }

    @Override // x3.t0
    public final void p(v3.o oVar) {
        m2.d0.n("Already set full stream decompressor", this.f4155h == null);
        this.f4154g = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r4.f4162o.f3934e == 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
        r4.f4166t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r0.f4063q != false) goto L11;
     */
    @Override // x3.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            r4 = this;
            boolean r0 = r4.O()
            if (r0 == 0) goto L7
            return
        L7:
            x3.u1 r0 = r4.f4155h
            r1 = 1
            if (r0 == 0) goto L19
            boolean r2 = r0.f4058k
            r2 = r2 ^ r1
            java.lang.String r3 = "GzipInflatingBuffer is closed"
            m2.d0.n(r3, r2)
            boolean r0 = r0.f4063q
            if (r0 == 0) goto L23
            goto L1f
        L19:
            x3.o0 r0 = r4.f4162o
            int r0 = r0.f3934e
            if (r0 != 0) goto L23
        L1f:
            r4.close()
            goto L25
        L23:
            r4.f4166t = r1
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.z3.q():void");
    }
}
