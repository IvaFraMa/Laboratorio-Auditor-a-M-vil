package x3;
/* loaded from: classes.dex */
public final class y1 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4124d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4125e;

    public /* synthetic */ y1(Object obj, int i5, Object obj2) {
        this.c = i5;
        this.f4125e = obj;
        this.f4124d = obj2;
    }

    private void a() {
        Object obj = this.f4125e;
        try {
            ((z3) ((k) obj).f3810e).b((t4) this.f4124d);
        } catch (Throwable th) {
            ((m) ((k) obj).f3809d).b(th);
            ((z3) ((k) obj).f3810e).close();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:(2:104|(1:106))(1:120))(1:(2:122|(2:124|(3:126|91|92)(1:127))(1:128))(1:129))|107|(3:109|(1:111)(1:113)|112)|114|115|116) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b4, code lost:
        if (r0.f3925d.get() > r0.f3924b) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0301, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0302, code lost:
        x3.n3.f3887d0.log(java.util.logging.Level.WARNING, "[" + ((x3.f3) r17.f4125e).c.f3894a + "] Unexpected exception from parsing service config", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.y1.run():void");
    }

    public /* synthetic */ y1(Object obj, Throwable th, int i5) {
        this.c = i5;
        this.f4124d = obj;
        this.f4125e = th;
    }

    public y1(h1 h1Var, v3.g0 g0Var) {
        this.c = 17;
        this.f4125e = h1Var;
        m2.d0.j(g0Var, "savedListener");
        this.f4124d = g0Var;
    }
}
