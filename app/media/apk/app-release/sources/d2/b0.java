package d2;

import com.google.protobuf.f2;
import java.util.ArrayDeque;
import java.util.HashMap;
import m2.a2;
import m2.v1;
import m2.w1;
import m2.x1;
import m2.z1;
import v3.y1;
import x1.o0;
import z1.j1;
import z1.s0;
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final a2.f f869a;

    /* renamed from: b  reason: collision with root package name */
    public final a0 f870b;
    public final z1.r c;

    /* renamed from: d  reason: collision with root package name */
    public final l f871d;

    /* renamed from: e  reason: collision with root package name */
    public final h f872e;

    /* renamed from: g  reason: collision with root package name */
    public final w f874g;

    /* renamed from: i  reason: collision with root package name */
    public final m0 f876i;

    /* renamed from: j  reason: collision with root package name */
    public final n0 f877j;

    /* renamed from: k  reason: collision with root package name */
    public l0 f878k;

    /* renamed from: h  reason: collision with root package name */
    public boolean f875h = false;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f873f = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayDeque f879l = new ArrayDeque();

    public b0(a2.f fVar, o.a0 a0Var, z1.r rVar, l lVar, e2.g gVar, h hVar) {
        this.f869a = fVar;
        this.f870b = a0Var;
        this.c = rVar;
        this.f871d = lVar;
        this.f872e = hVar;
        this.f874g = new w(gVar, new p1.a(7, a0Var));
        y yVar = new y(this);
        this.f876i = new m0(lVar.c, lVar.f943b, lVar.f942a, yVar);
        z zVar = new z(this);
        this.f877j = new n0(lVar.c, lVar.f943b, lVar.f942a, zVar);
        s0 s0Var = new s0(this, 6, gVar);
        synchronized (hVar.f922d) {
            hVar.f922d.add(s0Var);
        }
    }

    public final void a() {
        m0 m0Var = this.f876i;
        boolean d6 = m0Var.d();
        c0 c0Var = c0.c;
        if (d6) {
            m0Var.a(c0Var, y1.f3315e);
        }
        n0 n0Var = this.f877j;
        if (n0Var.d()) {
            n0Var.a(c0Var, y1.f3315e);
        }
        ArrayDeque arrayDeque = this.f879l;
        if (!arrayDeque.isEmpty()) {
            z3.d.p(1, "RemoteStore", "Stopping write stream with %d pending writes", Integer.valueOf(arrayDeque.size()));
            arrayDeque.clear();
        }
        this.f878k = null;
    }

    public final void b() {
        this.f875h = true;
        com.google.protobuf.n b6 = this.c.c.b();
        n0 n0Var = this.f877j;
        n0Var.getClass();
        b6.getClass();
        n0Var.f963v = b6;
        if (g()) {
            i();
        } else {
            this.f874g.c(1);
        }
        c();
    }

    public final void c() {
        int i5;
        n0 n0Var;
        boolean z5;
        ArrayDeque arrayDeque = this.f879l;
        if (arrayDeque.isEmpty()) {
            i5 = -1;
        } else {
            i5 = ((b2.i) arrayDeque.getLast()).f411a;
        }
        while (true) {
            boolean z6 = this.f875h;
            n0Var = this.f877j;
            if (!z6 || arrayDeque.size() >= 10) {
                break;
            }
            b2.i e6 = this.c.c.e(i5);
            if (e6 == null) {
                if (arrayDeque.size() == 0 && n0Var.c() && n0Var.f886b == null) {
                    n0Var.f886b = n0Var.f889f.b(n0Var.f890g, c.p, n0Var.f888e);
                }
            } else {
                if (this.f875h && arrayDeque.size() < 10) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("addToWritePipeline called when pipeline is full", z5, new Object[0]);
                arrayDeque.add(e6);
                if (n0Var.c() && n0Var.f962u) {
                    n0Var.j(e6.f413d);
                }
                i5 = e6.f411a;
            }
        }
        if (h()) {
            z3.d.x("startWriteStream() called when shouldStartWriteStream() is false.", h(), new Object[0]);
            n0Var.g();
        }
    }

    public final void d(j1 j1Var) {
        Integer valueOf = Integer.valueOf(j1Var.f4494b);
        HashMap hashMap = this.f873f;
        if (hashMap.containsKey(valueOf)) {
            return;
        }
        hashMap.put(valueOf, j1Var);
        if (g()) {
            i();
        } else if (this.f876i.c()) {
            f(j1Var);
        }
    }

    public final void e(int i5) {
        this.f878k.a(i5).f912a++;
        m0 m0Var = this.f876i;
        z3.d.x("Unwatching targets requires an open stream", m0Var.c(), new Object[0]);
        m2.e0 A = m2.g0.A();
        String str = m0Var.f955t.f997b;
        A.d();
        m2.g0.w((m2.g0) A.f671d, str);
        A.d();
        m2.g0.y((m2.g0) A.f671d, i5);
        m0Var.i((m2.g0) A.b());
    }

    public final void f(j1 j1Var) {
        String str;
        this.f878k.a(j1Var.f4494b).f912a++;
        if (!j1Var.f4498g.isEmpty() || j1Var.f4496e.compareTo(a2.q.f52d) > 0) {
            j1Var = new j1(j1Var.f4493a, j1Var.f4494b, j1Var.c, j1Var.f4495d, j1Var.f4496e, j1Var.f4497f, j1Var.f4498g, Integer.valueOf(this.f870b.e(j1Var.f4494b).c.size()));
        }
        m0 m0Var = this.f876i;
        z3.d.x("Watching queries requires an open stream", m0Var.c(), new Object[0]);
        m2.e0 A = m2.g0.A();
        x xVar = m0Var.f955t;
        String str2 = xVar.f997b;
        A.d();
        m2.g0.w((m2.g0) A.f671d, str2);
        v1 B = a2.B();
        o0 o0Var = j1Var.f4493a;
        if (o0Var.f()) {
            w1 z5 = x1.z();
            String k5 = x.k(xVar.f996a, o0Var.f3497d);
            z5.d();
            x1.v((x1) z5.f671d, k5);
            B.d();
            a2.w((a2) B.f671d, (x1) z5.b());
        } else {
            z1 j5 = xVar.j(o0Var);
            B.d();
            a2.v((a2) B.f671d, j5);
        }
        B.d();
        a2.z((a2) B.f671d, j1Var.f4494b);
        com.google.protobuf.n nVar = j1Var.f4498g;
        boolean isEmpty = nVar.isEmpty();
        a2.q qVar = j1Var.f4496e;
        if (isEmpty && qVar.compareTo(a2.q.f52d) > 0) {
            f2 l5 = x.l(qVar.c);
            B.d();
            a2.y((a2) B.f671d, l5);
        } else {
            B.d();
            a2.x((a2) B.f671d, nVar);
        }
        Integer num = j1Var.f4499h;
        if (num != null && (!nVar.isEmpty() || qVar.compareTo(a2.q.f52d) > 0)) {
            com.google.protobuf.h0 y5 = com.google.protobuf.i0.y();
            int intValue = num.intValue();
            y5.d();
            com.google.protobuf.i0.v((com.google.protobuf.i0) y5.f671d, intValue);
            B.d();
            a2.A((a2) B.f671d, (com.google.protobuf.i0) y5.b());
        }
        A.d();
        m2.g0.x((m2.g0) A.f671d, (a2) B.b());
        z1.k0 k0Var = j1Var.f4495d;
        int ordinal = k0Var.ordinal();
        HashMap hashMap = null;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        str = "limbo-document";
                    } else {
                        z3.d.q("Unrecognized query purpose: %s", k0Var);
                        throw null;
                    }
                } else {
                    str = "existence-filter-mismatch-bloom";
                }
            } else {
                str = "existence-filter-mismatch";
            }
        } else {
            str = null;
        }
        if (str != null) {
            hashMap = new HashMap(1);
            hashMap.put("goog-listen-tags", str);
        }
        if (hashMap != null) {
            A.d();
            m2.g0.v((m2.g0) A.f671d).putAll(hashMap);
        }
        m0Var.i((m2.g0) A.b());
    }

    public final boolean g() {
        if (this.f875h && !this.f876i.d() && !this.f873f.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (this.f875h && !this.f877j.d() && !this.f879l.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void i() {
        z3.d.x("startWatchStream() called when shouldStartWatchStream() is false.", g(), new Object[0]);
        this.f878k = new l0(this.f869a, this);
        this.f876i.g();
        w wVar = this.f874g;
        if (wVar.f992b == 0) {
            boolean z5 = true;
            wVar.b(1);
            if (wVar.c != null) {
                z5 = false;
            }
            z3.d.x("onlineStateTimer shouldn't be started yet", z5, new Object[0]);
            wVar.c = wVar.f994e.b(e2.f.f1069h, 10000L, new b.a(11, wVar));
        }
    }

    public final void j(int i5) {
        boolean z5;
        HashMap hashMap = this.f873f;
        if (((j1) hashMap.remove(Integer.valueOf(i5))) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("stopListening called on target no currently watched: %d", z5, Integer.valueOf(i5));
        m0 m0Var = this.f876i;
        if (m0Var.c()) {
            e(i5);
        }
        if (hashMap.isEmpty()) {
            if (m0Var.c()) {
                if (m0Var.c() && m0Var.f886b == null) {
                    m0Var.f886b = m0Var.f889f.b(m0Var.f890g, c.p, m0Var.f888e);
                }
            } else if (this.f875h) {
                this.f874g.c(1);
            }
        }
    }
}
