package x1;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3432a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3433b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3434d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3435e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(a2.k kVar, o.k kVar2, r1.g gVar, boolean z5) {
        this(kVar, kVar2, gVar, z5, 1);
        this.f3432a = 1;
    }

    public final void a(double d6, double d7) {
        double d8 = 1.0d;
        if (!this.f3433b) {
            Object obj = this.c;
            d8 = 1.0d / (((((double[]) obj)[7] * d7) + (((double[]) obj)[3] * d6)) + ((double[]) obj)[15]);
        }
        Object obj2 = this.c;
        double d9 = ((((double[]) obj2)[4] * d7) + (((double[]) obj2)[0] * d6) + ((double[]) obj2)[12]) * d8;
        double d10 = ((((double[]) obj2)[5] * d7) + (((double[]) obj2)[1] * d6) + ((double[]) obj2)[13]) * d8;
        Object obj3 = this.f3434d;
        if (d9 < ((double[]) obj3)[0]) {
            ((double[]) obj3)[0] = d9;
        } else if (d9 > ((double[]) obj3)[1]) {
            ((double[]) obj3)[1] = d9;
        }
        if (d10 < ((double[]) obj3)[2]) {
            ((double[]) obj3)[2] = d10;
        } else if (d10 > ((double[]) obj3)[3]) {
            ((double[]) obj3)[3] = d10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(i3.c r4, boolean r5) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.c
            i3.c r0 = (i3.c) r0
            if (r0 != r4) goto Lb
            boolean r1 = r3.f3433b
            if (r5 != r1) goto Lb
            return
        Lb:
            if (r4 != 0) goto L12
            if (r0 != 0) goto L12
            r3.f3433b = r5
            return
        L12:
            int r0 = r4.ordinal()
            r1 = 0
            if (r0 == 0) goto L2f
            r2 = 1
            if (r0 == r2) goto L27
            r2 = 2
            if (r0 == r2) goto L2f
            r2 = 3
            if (r0 == r2) goto L2f
            r2 = 4
            if (r0 == r2) goto L2f
            r0 = r1
            goto L30
        L27:
            if (r5 == 0) goto L2c
            i3.c r0 = i3.c.f1469d
            goto L30
        L2c:
            i3.c r0 = i3.c.f1470e
            goto L30
        L2f:
            r0 = r4
        L30:
            r3.c = r4
            r3.f3433b = r5
            java.lang.Object r4 = r3.f3434d
            i3.c r4 = (i3.c) r4
            if (r0 != r4) goto L3b
            return
        L3b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "AppLifecycleState."
            r4.<init>(r5)
            java.lang.String r5 = r0.name()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r2)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.Object r5 = r3.f3435e
            q.w r5 = (q.w) r5
            r5.h(r4, r1)
            r3.f3434d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.i.b(i3.c, boolean):void");
    }

    public final String toString() {
        switch (this.f3432a) {
            case 0:
                StringBuilder sb = new StringBuilder("DatabaseInfo(databaseId:");
                sb.append((a2.f) this.c);
                sb.append(" host:");
                return a2.l.o(sb, (String) this.f3435e, ")");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(c3.b bVar) {
        this(new q.w(bVar, "flutter/lifecycle", j3.t.f1850b, null));
        this.f3432a = 2;
    }

    public i(io.flutter.plugin.editing.j jVar, boolean z5, double[] dArr, double[] dArr2) {
        this.f3432a = 3;
        this.f3435e = jVar;
        this.f3433b = z5;
        this.c = dArr;
        this.f3434d = dArr2;
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, boolean z5, int i5) {
        this.f3432a = i5;
        this.c = obj;
        this.f3434d = obj2;
        this.f3435e = obj3;
        this.f3433b = z5;
    }

    public i(q.w wVar) {
        this.f3432a = 2;
        this.c = null;
        this.f3434d = null;
        this.f3433b = true;
        this.f3435e = wVar;
    }
}
