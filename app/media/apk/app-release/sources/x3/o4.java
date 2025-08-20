package x3;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
/* loaded from: classes.dex */
public final class o4 extends v3.w0 {

    /* renamed from: f  reason: collision with root package name */
    public final v3.g0 f3938f;

    /* renamed from: g  reason: collision with root package name */
    public v3.f f3939g;

    /* renamed from: h  reason: collision with root package name */
    public v3.t f3940h = v3.t.f3272f;

    public o4(v3.g0 g0Var) {
        m2.d0.j(g0Var, "helper");
        this.f3938f = g0Var;
    }

    @Override // v3.w0
    public final v3.y1 a(v3.t0 t0Var) {
        Boolean bool;
        List list = t0Var.f3275a;
        if (list.isEmpty()) {
            v3.y1 y1Var = v3.y1.f3324n;
            v3.y1 g5 = y1Var.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + t0Var.f3276b);
            c(g5);
            return g5;
        }
        Object obj = t0Var.c;
        if ((obj instanceof m4) && (bool = ((m4) obj).f3879a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        v3.f fVar = this.f3939g;
        if (fVar == null) {
            m2.d0.d("addrs is empty", !list.isEmpty());
            v3.r0 r0Var = new v3.r0(Collections.unmodifiableList(new ArrayList(list)), v3.c.f3155b, (Object[][]) Array.newInstance(Object.class, 0, 2), 0);
            v3.g0 g0Var = this.f3938f;
            v3.f j5 = g0Var.j(r0Var);
            j5.r(new l4(this, j5));
            this.f3939g = j5;
            v3.t tVar = v3.t.c;
            n4 n4Var = new n4(v3.s0.b(j5, null));
            this.f3940h = tVar;
            g0Var.s(tVar, n4Var);
            j5.o();
        } else {
            fVar.s(list);
        }
        return v3.y1.f3315e;
    }

    @Override // v3.w0
    public final void c(v3.y1 y1Var) {
        v3.f fVar = this.f3939g;
        if (fVar != null) {
            fVar.p();
            this.f3939g = null;
        }
        v3.t tVar = v3.t.f3271e;
        n4 n4Var = new n4(v3.s0.a(y1Var));
        this.f3940h = tVar;
        this.f3938f.s(tVar, n4Var);
    }

    @Override // v3.w0
    public final void e() {
        v3.f fVar = this.f3939g;
        if (fVar != null) {
            fVar.o();
        }
    }

    @Override // v3.w0
    public final void f() {
        v3.f fVar = this.f3939g;
        if (fVar != null) {
            fVar.p();
        }
    }
}
