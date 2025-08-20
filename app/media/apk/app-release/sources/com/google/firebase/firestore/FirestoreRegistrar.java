package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import d2.m;
import j2.b;
import java.util.Arrays;
import java.util.List;
import l1.h;
import l1.l;
import o1.a;
import p1.c;
import p1.d;
import u1.n0;
/* loaded from: classes.dex */
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    public static /* synthetic */ n0 lambda$getComponents$0(d dVar) {
        return new n0((Context) dVar.a(Context.class), (h) dVar.a(h.class), dVar.g(a.class), dVar.g(n1.a.class), new m(dVar.c(b.class), dVar.c(f2.d.class), (l) dVar.a(l.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        p1.b bVar = new p1.b(n0.class, new Class[0]);
        bVar.f2381a = LIBRARY_NAME;
        bVar.a(new p1.l(h.class, 1, 0));
        bVar.a(new p1.l(Context.class, 1, 0));
        bVar.a(new p1.l(f2.d.class, 0, 1));
        bVar.a(new p1.l(b.class, 0, 1));
        bVar.a(new p1.l(a.class, 0, 2));
        bVar.a(new p1.l(n1.a.class, 0, 2));
        bVar.a(new p1.l(l.class, 0, 0));
        bVar.f2384e = new o.c(4);
        return Arrays.asList(bVar.b(), t0.a.q(LIBRARY_NAME, "25.1.3"));
    }
}
