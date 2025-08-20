package x3;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class l5 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    public final m5 f3860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a3 f3861b;

    public l5(a3 a3Var, m5 m5Var) {
        this.f3861b = a3Var;
        this.f3860a = m5Var;
    }

    @Override // x3.i6
    public final void a(h6 h6Var) {
        boolean z5;
        i5 i5Var = this.f3861b.f3594o;
        if (i5Var.f3785f != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("Headers should be received prior to messages.", z5);
        if (i5Var.f3785f != this.f3860a) {
            Logger logger = t1.f4027a;
            while (true) {
                InputStream next = h6Var.next();
                if (next != null) {
                    t1.b(next);
                } else {
                    return;
                }
            }
        } else {
            this.f3861b.c.execute(new y1(this, 27, h6Var));
        }
    }

    @Override // x3.i6
    public final void b() {
        a3 a3Var = this.f3861b;
        if (a3Var.e()) {
            a3Var.c.execute(new k5(this, 1));
        }
    }

    @Override // x3.k0
    public final void c(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        boolean z5;
        boolean z6;
        g5 g5Var;
        long j5;
        a3 a3Var;
        o0.h0 h0Var;
        boolean z7;
        synchronized (this.f3861b.f3588i) {
            a3 a3Var2 = this.f3861b;
            a3Var2.f3594o = a3Var2.f3594o.d(this.f3860a);
            this.f3861b.f3593n.b(y1Var.f3326a);
        }
        boolean z8 = false;
        if (this.f3861b.f3596r.decrementAndGet() == Integer.MIN_VALUE) {
            this.f3861b.c.execute(new k5(this, 0));
            return;
        }
        m5 m5Var = this.f3860a;
        if (m5Var.c) {
            a3 a3Var3 = this.f3861b;
            j0.b q3 = a3Var3.q(m5Var);
            if (q3 != null) {
                a3Var3.f3582b.execute(q3);
            }
            if (this.f3861b.f3594o.f3785f == this.f3860a) {
                this.f3861b.x(y1Var, j0Var, j1Var);
                return;
            }
            return;
        }
        j0 j0Var2 = j0.f3790f;
        if (j0Var == j0Var2 && this.f3861b.f3595q.incrementAndGet() > 1000) {
            a3 a3Var4 = this.f3861b;
            j0.b q5 = a3Var4.q(this.f3860a);
            if (q5 != null) {
                a3Var4.f3582b.execute(q5);
            }
            if (this.f3861b.f3594o.f3785f == this.f3860a) {
                this.f3861b.x(v3.y1.f3323m.g("Too many transparent retries. Might be a bug in gRPC").f(new v3.a2(y1Var)), j0Var, j1Var);
                return;
            }
            return;
        }
        if (this.f3861b.f3594o.f3785f == null) {
            if (j0Var != j0Var2 && (j0Var != j0.f3788d || !this.f3861b.p.compareAndSet(false, true))) {
                if (j0Var == j0.f3789e) {
                    a3 a3Var5 = this.f3861b;
                    if (a3Var5.f3587h) {
                        a3Var5.u();
                    }
                } else {
                    this.f3861b.p.set(true);
                    a3 a3Var6 = this.f3861b;
                    Integer num = null;
                    if (a3Var6.f3587h) {
                        String str = (String) j1Var.c(a3.F);
                        if (str != null) {
                            try {
                                num = Integer.valueOf(str);
                            } catch (NumberFormatException unused) {
                                num = -1;
                            }
                        }
                        a3 a3Var7 = this.f3861b;
                        boolean z9 = !a3Var7.f3586g.c.contains(y1Var.f3326a);
                        if (a3Var7.f3592m != null && (!z9 || (num != null && num.intValue() < 0))) {
                            z7 = !a3Var7.f3592m.a();
                        } else {
                            z7 = false;
                        }
                        if (!z9 && !z7 && !y1Var.e() && num != null && num.intValue() > 0) {
                            num = 0;
                        }
                        if (!z9 && !z7) {
                            z8 = true;
                        }
                        if (z8) {
                            a3.p(this.f3861b, num);
                        }
                        synchronized (this.f3861b.f3588i) {
                            try {
                                a3 a3Var8 = this.f3861b;
                                a3Var8.f3594o = a3Var8.f3594o.b(this.f3860a);
                                if (z8) {
                                    a3 a3Var9 = this.f3861b;
                                    if (!a3Var9.v(a3Var9.f3594o)) {
                                        if (!this.f3861b.f3594o.f3783d.isEmpty()) {
                                        }
                                    }
                                    return;
                                }
                            } finally {
                            }
                        }
                    } else {
                        o5 o5Var = a3Var6.f3585f;
                        long j6 = 0;
                        if (o5Var == null) {
                            g5Var = new g5(0L, false);
                        } else {
                            boolean contains = o5Var.f3945f.contains(y1Var.f3326a);
                            String str2 = (String) j1Var.c(a3.F);
                            if (str2 != null) {
                                try {
                                    num = Integer.valueOf(str2);
                                } catch (NumberFormatException unused2) {
                                    num = -1;
                                }
                            }
                            if (a3Var6.f3592m != null && (contains || (num != null && num.intValue() < 0))) {
                                z5 = !a3Var6.f3592m.a();
                            } else {
                                z5 = false;
                            }
                            if (a3Var6.f3585f.f3941a > this.f3860a.f3882d + 1 && !z5) {
                                if (num == null) {
                                    if (contains) {
                                        j6 = (long) (a3.H.nextDouble() * a3Var6.f3602x);
                                        o5 o5Var2 = a3Var6.f3585f;
                                        j5 = Math.min((long) (a3Var6.f3602x * o5Var2.f3943d), o5Var2.c);
                                        a3Var6.f3602x = j5;
                                        z6 = true;
                                    }
                                } else if (num.intValue() >= 0) {
                                    j6 = TimeUnit.MILLISECONDS.toNanos(num.intValue());
                                    j5 = a3Var6.f3585f.f3942b;
                                    a3Var6.f3602x = j5;
                                    z6 = true;
                                }
                                g5Var = new g5(j6, z6);
                            }
                            z6 = false;
                            g5Var = new g5(j6, z6);
                        }
                        if (g5Var.f3724a) {
                            m5 r5 = this.f3861b.r(this.f3860a.f3882d + 1, false);
                            if (r5 == null) {
                                return;
                            }
                            synchronized (this.f3861b.f3588i) {
                                a3Var = this.f3861b;
                                h0Var = new o0.h0(a3Var.f3588i);
                                a3Var.f3600v = h0Var;
                            }
                            h0Var.O(a3Var.f3583d.schedule(new j5(this, r5, 0), g5Var.f3725b, TimeUnit.NANOSECONDS));
                            return;
                        }
                    }
                }
            } else {
                m5 r6 = this.f3861b.r(this.f3860a.f3882d, true);
                if (r6 == null) {
                    return;
                }
                a3 a3Var10 = this.f3861b;
                if (a3Var10.f3587h) {
                    synchronized (a3Var10.f3588i) {
                        a3 a3Var11 = this.f3861b;
                        a3Var11.f3594o = a3Var11.f3594o.c(this.f3860a, r6);
                    }
                }
                this.f3861b.f3582b.execute(new j5(this, r6, 1));
                return;
            }
        }
        a3 a3Var12 = this.f3861b;
        j0.b q6 = a3Var12.q(this.f3860a);
        if (q6 != null) {
            a3Var12.f3582b.execute(q6);
        }
        if (this.f3861b.f3594o.f3785f == this.f3860a) {
            this.f3861b.x(y1Var, j0Var, j1Var);
        }
    }

    @Override // x3.k0
    public final void d(v3.j1 j1Var) {
        AtomicInteger atomicInteger;
        int i5;
        int i6;
        if (this.f3860a.f3882d > 0) {
            v3.e1 e1Var = a3.E;
            j1Var.a(e1Var);
            j1Var.f(e1Var, String.valueOf(this.f3860a.f3882d));
        }
        a3 a3Var = this.f3861b;
        m5 m5Var = this.f3860a;
        v3.e1 e1Var2 = a3.E;
        j0.b q3 = a3Var.q(m5Var);
        if (q3 != null) {
            a3Var.f3582b.execute(q3);
        }
        if (this.f3861b.f3594o.f3785f == this.f3860a) {
            n5 n5Var = this.f3861b.f3592m;
            if (n5Var != null) {
                do {
                    atomicInteger = n5Var.f3925d;
                    i5 = atomicInteger.get();
                    i6 = n5Var.f3923a;
                    if (i5 == i6) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i5, Math.min(n5Var.c + i5, i6)));
            }
            this.f3861b.c.execute(new y1(this, 26, j1Var));
        }
    }
}
