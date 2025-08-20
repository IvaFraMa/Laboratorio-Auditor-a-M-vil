package x1;
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a0 f3528d;

    public /* synthetic */ t(a0 a0Var, int i5) {
        this.c = i5;
        this.f3528d = a0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r11.c
            r2 = 0
            x1.a0 r3 = r11.f3528d
            switch(r1) {
                case 0: goto L2f;
                case 1: goto L1d;
                case 2: goto L17;
                default: goto L9;
            }
        L9:
            d2.b0 r0 = r3.f3392h
            r0.f875h = r2
            r0.a()
            r1 = 3
            d2.w r0 = r0.f874g
            r0.c(r1)
            return
        L17:
            d2.b0 r0 = r3.f3392h
            r0.b()
            return
        L1d:
            z1.r r1 = r3.f3391g
            r1.getClass()
            z1.k r2 = new z1.k
            r2.<init>(r1, r0)
            v0.g r0 = r1.f4534a
            java.lang.String r1 = "Delete All Indexes"
            r0.o(r1, r2)
            return
        L2f:
            d2.b0 r1 = r3.f3392h
            r1.getClass()
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r5 = 1
            java.lang.String r6 = "RemoteStore"
            java.lang.String r7 = "Shutting down"
            z3.d.p(r5, r6, r7, r4)
            d2.h r4 = r1.f872e
            q.b r6 = r4.c
            if (r6 == 0) goto L4a
            r6.run()
            r6 = 0
            r4.c = r6
        L4a:
            r1.f875h = r2
            r1.a()
            d2.l r4 = r1.f871d
            d2.r r4 = r4.c
            d2.u r4 = r4.f978d
            r4.getClass()
            java.lang.Class<d2.r> r6 = d2.r.class
            f1.p r4 = r4.f985a     // Catch: java.util.concurrent.ExecutionException -> La0 java.lang.InterruptedException -> La2
            java.lang.Object r4 = x4.x.a(r4)     // Catch: java.util.concurrent.ExecutionException -> La0 java.lang.InterruptedException -> La2
            v3.a1 r4 = (v3.a1) r4     // Catch: java.util.concurrent.ExecutionException -> La0 java.lang.InterruptedException -> La2
            r4.x()
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L91
            r8 = 1
            boolean r8 = r4.t(r8, r7)     // Catch: java.lang.InterruptedException -> L91
            if (r8 != 0) goto Lc2
            java.lang.String r8 = r6.getSimpleName()     // Catch: java.lang.InterruptedException -> L91
            java.lang.String r9 = "Unable to gracefully shutdown the gRPC ManagedChannel. Will attempt an immediate shutdown."
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch: java.lang.InterruptedException -> L91
            z3.d.p(r5, r8, r9, r10)     // Catch: java.lang.InterruptedException -> L91
            r4.y()     // Catch: java.lang.InterruptedException -> L91
            r8 = 60
            boolean r7 = r4.t(r8, r7)     // Catch: java.lang.InterruptedException -> L91
            if (r7 != 0) goto Lc2
            java.lang.String r7 = r6.getSimpleName()     // Catch: java.lang.InterruptedException -> L91
            java.lang.String r8 = "Unable to forcefully shutdown the gRPC ManagedChannel."
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch: java.lang.InterruptedException -> L91
            z3.d.p(r0, r7, r8, r9)     // Catch: java.lang.InterruptedException -> L91
            goto Lc2
        L91:
            r4.y()
            java.lang.String r4 = r6.getSimpleName()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r6 = "Interrupted while shutting down the gRPC Managed Channel"
            z3.d.p(r0, r4, r6, r2)
            goto Lad
        La0:
            r4 = move-exception
            goto Lb5
        La2:
            java.lang.String r4 = r6.getSimpleName()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r6 = "Interrupted while retrieving the gRPC Managed Channel"
            z3.d.p(r0, r4, r6, r2)
        Lad:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto Lc2
        Lb5:
            java.lang.String r6 = r6.getSimpleName()
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r7[r2] = r4
            java.lang.String r2 = "Channel is not initialized, shutdown will just do nothing. Channel initializing run into exception: %s"
            z3.d.p(r0, r6, r2, r7)
        Lc2:
            d2.w r0 = r1.f874g
            r0.c(r5)
            v0.g r0 = r3.f3390f
            r0.p()
            z1.h1 r0 = r3.f3396l
            if (r0 == 0) goto Ld3
            r0.f()
        Ld3:
            androidx.lifecycle.l0 r0 = r3.f3395k
            if (r0 == 0) goto Lda
            r0.f()
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.t.run():void");
    }
}
