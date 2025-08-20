package x3;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
/* loaded from: classes.dex */
public final class j3 extends x0 {

    /* renamed from: k  reason: collision with root package name */
    public final v3.x f3798k;

    /* renamed from: l  reason: collision with root package name */
    public final v3.n1 f3799l;

    /* renamed from: m  reason: collision with root package name */
    public final v3.e f3800m;

    /* renamed from: n  reason: collision with root package name */
    public final long f3801n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ k3 f3802o;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j3(x3.k3 r4, v3.x r5, v3.n1 r6, v3.e r7) {
        /*
            r3 = this;
            r3.f3802o = r4
            x3.n3 r0 = r4.f3817d
            java.util.logging.Logger r1 = x3.n3.f3887d0
            r0.getClass()
            java.util.concurrent.Executor r1 = r7.f3178b
            if (r1 != 0) goto Lf
            java.util.concurrent.Executor r1 = r0.f3903h
        Lf:
            x3.n3 r4 = r4.f3817d
            x3.l3 r0 = r4.f3902g
            v3.y r2 = r7.f3177a
            r3.<init>(r1, r0, r2)
            r3.f3798k = r5
            r3.f3799l = r6
            r3.f3800m = r7
            v0.j r4 = r4.Y
            r4.getClass()
            long r4 = java.lang.System.nanoTime()
            r3.f3801n = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.j3.<init>(x3.k3, v3.x, v3.n1, v3.e):void");
    }

    public final void i() {
        boolean z5;
        u0 u0Var;
        v3.x a6 = this.f3798k.a();
        try {
            v3.e eVar = this.f3800m;
            j3.m mVar = v3.l.f3224j;
            this.f3802o.f3817d.Y.getClass();
            v3.g t5 = this.f3802o.t(this.f3799l, eVar.c(mVar, Long.valueOf(System.nanoTime() - this.f3801n)));
            synchronized (this) {
                try {
                    v3.g gVar = this.f4104f;
                    if (gVar != null) {
                        u0Var = null;
                    } else {
                        if (gVar == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        m2.d0.m(gVar, "realCall already set to %s", z5);
                        ScheduledFuture scheduledFuture = this.f4100a;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f4104f = t5;
                        u0Var = new u0(this, this.c);
                    }
                } finally {
                }
            }
            if (u0Var == null) {
                this.f3802o.f3817d.f3908m.execute(new v0(6, this));
                return;
            }
            n3 n3Var = this.f3802o.f3817d;
            v3.e eVar2 = this.f3800m;
            n3Var.getClass();
            Executor executor = eVar2.f3178b;
            if (executor == null) {
                executor = n3Var.f3903h;
            }
            executor.execute(new y1(this, 23, u0Var));
        } finally {
            this.f3798k.c(a6);
        }
    }
}
