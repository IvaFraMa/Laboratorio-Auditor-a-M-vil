package q;

import io.flutter.embedding.engine.FlutterJNI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import u1.q0;
import u1.y0;
import v3.y1;
import x1.g0;
import x3.n3;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public Object f2501a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2502b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2503d;

    public w(int i5) {
        if (i5 != 2) {
            this.f2501a = new ArrayList();
            this.f2502b = new HashMap();
            this.c = new HashMap();
            return;
        }
        this.f2501a = y0.c;
        this.f2502b = q0.c;
        this.c = e2.m.f1088a;
        this.f2503d = null;
    }

    public static boolean e(x1.p pVar, a2.d dVar) {
        boolean z5;
        if (pVar == null) {
            return false;
        }
        if (!pVar.c.equals(dVar.c)) {
            return false;
        }
        x1.o oVar = x1.o.f3490j;
        x1.o oVar2 = pVar.f3502a;
        if (!oVar2.equals(oVar) && !oVar2.equals(x1.o.f3491k)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (c0.b(dVar.f34d, 3) != z5) {
            return false;
        }
        return true;
    }

    public static boolean f(g0 g0Var, a2.d dVar) {
        if (!g0Var.f3427b.equals(dVar.c)) {
            return false;
        }
        int i5 = dVar.f34d;
        boolean b6 = c0.b(i5, 1);
        int i6 = g0Var.f3426a;
        if ((!b6 || !c0.b(i6, 1)) && (!c0.b(i5, 2) || !c0.b(i6, 2))) {
            return false;
        }
        return true;
    }

    public final void a(int i5, io.flutter.view.d dVar) {
        ((FlutterJNI) this.f2502b).dispatchSemanticsAction(i5, dVar);
    }

    public final void b(int i5, io.flutter.view.d dVar, Serializable serializable) {
        ((FlutterJNI) this.f2502b).dispatchSemanticsAction(i5, dVar, serializable);
    }

    public final List c() {
        ArrayList arrayList;
        if (((ArrayList) this.f2501a).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f2501a)) {
            arrayList = new ArrayList((ArrayList) this.f2501a);
        }
        return arrayList;
    }

    public final void d(String str, Object obj, i3.j jVar) {
        ((j3.f) this.f2501a).l((String) this.f2502b, ((j3.p) this.c).b(new j3.m(0, obj, str)), jVar == null ? null : new j3.a(this, 1, jVar));
    }

    public final void g(y1 y1Var) {
        synchronized (this.f2501a) {
            try {
                if (((y1) this.c) != null) {
                    return;
                }
                this.c = y1Var;
                boolean isEmpty = ((Collection) this.f2502b).isEmpty();
                if (isEmpty) {
                    ((n3) this.f2503d).E.a(y1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Object obj, j3.c cVar) {
        ((j3.f) this.f2501a).l((String) this.f2502b, ((j3.l) this.c).c(obj), cVar == null ? null : new j3.a(this, cVar));
    }

    public final void i(j3.b bVar) {
        a2.l.u(this.f2503d);
        ((j3.f) this.f2501a).f((String) this.f2502b, bVar == null ? null : new f.e(this, bVar));
    }

    public final void j(j3.n nVar) {
        a2.l.u(this.f2503d);
        ((j3.f) this.f2501a).f((String) this.f2502b, new i3.b(this, nVar));
    }

    public /* synthetic */ w(Object obj, String str, Object obj2, Object obj3) {
        this.f2501a = obj;
        this.f2502b = str;
        this.c = obj2;
        this.f2503d = obj3;
    }
}
