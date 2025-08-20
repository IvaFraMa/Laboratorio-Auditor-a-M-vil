package z1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public final class a0 implements h {

    /* renamed from: a  reason: collision with root package name */
    public final o.a0 f4423a = new o.a0(7);

    @Override // z1.h
    public final void a() {
    }

    @Override // z1.h
    public final a2.b b(x1.o0 o0Var) {
        return a2.b.f28f;
    }

    @Override // z1.h
    public final List c(String str) {
        HashSet hashSet = (HashSet) ((HashMap) this.f4423a.f2161b).get(str);
        if (hashSet != null) {
            return new ArrayList(hashSet);
        }
        return Collections.emptyList();
    }

    @Override // z1.h
    public final a2.b d(String str) {
        return a2.b.f28f;
    }

    @Override // z1.h
    public final void e(a2.a aVar) {
    }

    @Override // z1.h
    public final void f(a2.p pVar) {
        this.f4423a.g(pVar);
    }

    @Override // z1.h
    public final void g(a2.a aVar) {
    }

    @Override // z1.h
    public final void h() {
    }

    @Override // z1.h
    public final int i(x1.o0 o0Var) {
        return 1;
    }

    @Override // z1.h
    public final Collection j() {
        return Collections.emptyList();
    }

    @Override // z1.h
    public final void k(x1.o0 o0Var) {
    }

    @Override // z1.h
    public final List l(x1.o0 o0Var) {
        return null;
    }

    @Override // z1.h
    public final void m(String str, a2.b bVar) {
    }

    @Override // z1.h
    public final String n() {
        return null;
    }

    @Override // z1.h
    public final void o(r1.d dVar) {
    }
}
