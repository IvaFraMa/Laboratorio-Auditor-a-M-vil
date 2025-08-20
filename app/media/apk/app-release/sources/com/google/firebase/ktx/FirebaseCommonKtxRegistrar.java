package com.google.firebase.ktx;

import com.google.firebase.components.ComponentRegistrar;
import h4.i;
import java.util.List;
import java.util.concurrent.Executor;
import m1.a;
import m1.d;
import p1.b;
import p1.c;
import p1.l;
import p1.u;
import x4.s;
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        b a6 = c.a(new u(a.class, s.class));
        a6.a(new l(new u(a.class, Executor.class), 1, 0));
        a6.f2384e = i2.a.f1463b;
        b a7 = c.a(new u(m1.c.class, s.class));
        a7.a(new l(new u(m1.c.class, Executor.class), 1, 0));
        a7.f2384e = i2.a.c;
        b a8 = c.a(new u(m1.b.class, s.class));
        a8.a(new l(new u(m1.b.class, Executor.class), 1, 0));
        a8.f2384e = i2.a.f1464d;
        b a9 = c.a(new u(d.class, s.class));
        a9.a(new l(new u(d.class, Executor.class), 1, 0));
        a9.f2384e = i2.a.f1465e;
        return i.r(a6.b(), a7.b(), a8.b(), a9.b());
    }
}
