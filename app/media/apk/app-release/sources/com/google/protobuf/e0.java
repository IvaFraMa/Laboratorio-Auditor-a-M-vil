package com.google.protobuf;
/* loaded from: classes.dex */
public abstract class e0 extends a {
    public final g0 c;

    /* renamed from: d  reason: collision with root package name */
    public g0 f671d;

    public e0(g0 g0Var) {
        this.c = g0Var;
        if (!g0Var.n()) {
            this.f671d = g0Var.q();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void e(g0 g0Var, Object obj) {
        q1 q1Var = q1.c;
        q1Var.getClass();
        q1Var.a(g0Var.getClass()).b(g0Var, obj);
    }

    public final g0 b() {
        g0 c = c();
        c.getClass();
        if (g0.m(c, true)) {
            return c;
        }
        throw new g2();
    }

    public final g0 c() {
        if (!this.f671d.n()) {
            return this.f671d;
        }
        g0 g0Var = this.f671d;
        g0Var.getClass();
        q1 q1Var = q1.c;
        q1Var.getClass();
        q1Var.a(g0Var.getClass()).i(g0Var);
        g0Var.o();
        return this.f671d;
    }

    public final Object clone() {
        e0 e0Var = (e0) this.c.j(5);
        e0Var.f671d = c();
        return e0Var;
    }

    public final void d() {
        if (!this.f671d.n()) {
            g0 q3 = this.c.q();
            e(q3, this.f671d);
            this.f671d = q3;
        }
    }
}
