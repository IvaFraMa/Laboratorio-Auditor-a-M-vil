package d2;

import com.google.protobuf.e2;
import com.google.protobuf.f2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import m2.a1;
import m2.b1;
import m2.c1;
import m2.d1;
import m2.e1;
import m2.f1;
import m2.g1;
import m2.h1;
import m2.h2;
import m2.i1;
import m2.i2;
import m2.j1;
import m2.k1;
import m2.k2;
import m2.l1;
import m2.n1;
import m2.o1;
import m2.p1;
import m2.p2;
import m2.r1;
import m2.s1;
import m2.t1;
import m2.u1;
import m2.y1;
import m2.z0;
import m2.z1;
import x1.o0;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final a2.f f996a;

    /* renamed from: b  reason: collision with root package name */
    public final String f997b;

    public x(a2.f fVar) {
        a2.e eVar;
        this.f996a = fVar;
        List asList = Arrays.asList("projects", fVar.c, "databases", fVar.f35d);
        a2.p pVar = a2.p.f51d;
        if (asList.isEmpty()) {
            eVar = a2.p.f51d;
        } else {
            eVar = new a2.e(asList);
        }
        this.f997b = eVar.c();
    }

    public static x1.q a(n1 n1Var) {
        h2 h2Var;
        h2 h2Var2;
        int ordinal = n1Var.B().ordinal();
        int i5 = 1;
        if (ordinal != 0) {
            x1.o oVar = x1.o.f3487g;
            x1.o oVar2 = x1.o.f3486f;
            if (ordinal != 1) {
                if (ordinal == 2) {
                    t1 C = n1Var.C();
                    a2.m l5 = a2.m.l(C.y().x());
                    int ordinal2 = C.z().ordinal();
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                if (ordinal2 == 4) {
                                    h2Var2 = a2.r.f54b;
                                } else {
                                    z3.d.q("Unrecognized UnaryFilter.operator %d", C.z());
                                    throw null;
                                }
                            } else {
                                h2Var2 = a2.r.f53a;
                            }
                            return x1.p.e(l5, oVar, h2Var2);
                        }
                        h2Var = a2.r.f54b;
                    } else {
                        h2Var = a2.r.f53a;
                    }
                    return x1.p.e(l5, oVar2, h2Var);
                }
                z3.d.q("Unrecognized Filter.filterType %d", n1Var.B());
                throw null;
            }
            i1 A = n1Var.A();
            a2.m l6 = a2.m.l(A.z().x());
            h1 A2 = A.A();
            switch (A2.ordinal()) {
                case 1:
                    oVar = x1.o.f3484d;
                    break;
                case 2:
                    oVar = x1.o.f3485e;
                    break;
                case 3:
                    oVar = x1.o.f3488h;
                    break;
                case 4:
                    oVar = x1.o.f3489i;
                    break;
                case 5:
                    oVar = oVar2;
                    break;
                case 6:
                    break;
                case 7:
                    oVar = x1.o.f3490j;
                    break;
                case 8:
                    oVar = x1.o.f3492l;
                    break;
                case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    oVar = x1.o.f3491k;
                    break;
                case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    oVar = x1.o.f3493m;
                    break;
                default:
                    z3.d.q("Unhandled FieldFilter.operator %d", A2);
                    throw null;
            }
            return x1.p.e(l6, oVar, A.B());
        }
        e1 y5 = n1Var.y();
        ArrayList arrayList = new ArrayList();
        for (n1 n1Var2 : y5.y()) {
            arrayList.add(a(n1Var2));
        }
        int ordinal3 = y5.z().ordinal();
        if (ordinal3 != 1) {
            if (ordinal3 == 2) {
                i5 = 2;
            } else {
                z3.d.q("Only AND and OR composite filter types are supported.", new Object[0]);
                throw null;
            }
        }
        return new x1.h(arrayList, i5);
    }

    public static b2.j d(p2 p2Var, a2.q qVar) {
        a2.q f6 = f(p2Var.y());
        if (!a2.q.f52d.equals(f6)) {
            qVar = f6;
        }
        int x5 = p2Var.x();
        ArrayList arrayList = new ArrayList(x5);
        for (int i5 = 0; i5 < x5; i5++) {
            arrayList.add(p2Var.w(i5));
        }
        return new b2.j(qVar, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static x1.o0 e(java.lang.String r13, m2.u1 r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.x.e(java.lang.String, m2.u1):x1.o0");
    }

    public static a2.q f(f2 f2Var) {
        if (f2Var.z() == 0 && f2Var.y() == 0) {
            return a2.q.f52d;
        }
        return new a2.q(new l1.p(f2Var.z(), f2Var.y()));
    }

    public static n1 g(x1.q qVar) {
        d1 d1Var;
        Object b6;
        s1 s1Var;
        l1 D;
        s1 s1Var2;
        h1 h1Var;
        if (qVar instanceof x1.p) {
            x1.p pVar = (x1.p) qVar;
            x1.o oVar = pVar.f3502a;
            x1.o oVar2 = x1.o.f3486f;
            a2.m mVar = pVar.c;
            h2 h2Var = pVar.f3503b;
            if (oVar == oVar2 || oVar == x1.o.f3487g) {
                r1 A = t1.A();
                j1 y5 = k1.y();
                String c = mVar.c();
                y5.d();
                k1.v((k1) y5.f671d, c);
                A.d();
                t1.w((t1) A.f671d, (k1) y5.b());
                h2 h2Var2 = a2.r.f53a;
                if (h2Var != null && Double.isNaN(h2Var.K())) {
                    if (oVar == oVar2) {
                        s1Var2 = s1.f2018e;
                    } else {
                        s1Var2 = s1.f2020g;
                    }
                    A.d();
                    t1.v((t1) A.f671d, s1Var2);
                    D = n1.D();
                } else if (h2Var != null && h2Var.R() == 1) {
                    if (oVar == oVar2) {
                        s1Var = s1.f2019f;
                    } else {
                        s1Var = s1.f2021h;
                    }
                    A.d();
                    t1.v((t1) A.f671d, s1Var);
                    D = n1.D();
                }
                D.d();
                n1.w((n1) D.f671d, (t1) A.b());
                return (n1) D.b();
            }
            g1 C = i1.C();
            j1 y6 = k1.y();
            String c6 = mVar.c();
            y6.d();
            k1.v((k1) y6.f671d, c6);
            C.d();
            i1.v((i1) C.f671d, (k1) y6.b());
            switch (oVar.ordinal()) {
                case 0:
                    h1Var = h1.f1994e;
                    break;
                case 1:
                    h1Var = h1.f1995f;
                    break;
                case 2:
                    h1Var = h1.f1998i;
                    break;
                case 3:
                    h1Var = h1.f1999j;
                    break;
                case 4:
                    h1Var = h1.f1996g;
                    break;
                case 5:
                    h1Var = h1.f1997h;
                    break;
                case 6:
                    h1Var = h1.f2000k;
                    break;
                case 7:
                    h1Var = h1.f2002m;
                    break;
                case 8:
                    h1Var = h1.f2001l;
                    break;
                case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    h1Var = h1.f2003n;
                    break;
                default:
                    z3.d.q("Unknown operator %d", oVar);
                    throw null;
            }
            C.d();
            i1.w((i1) C.f671d, h1Var);
            C.d();
            i1.x((i1) C.f671d, h2Var);
            D = n1.D();
            D.d();
            n1.v((n1) D.f671d, (i1) C.b());
            return (n1) D.b();
        } else if (qVar instanceof x1.h) {
            x1.h hVar = (x1.h) qVar;
            ArrayList arrayList = new ArrayList(Collections.unmodifiableList(hVar.f3428a).size());
            for (x1.q qVar2 : Collections.unmodifiableList(hVar.f3428a)) {
                arrayList.add(g(qVar2));
            }
            if (arrayList.size() == 1) {
                b6 = arrayList.get(0);
            } else {
                c1 A2 = e1.A();
                int d6 = q.c0.d(hVar.f3429b);
                if (d6 != 0) {
                    if (d6 == 1) {
                        d1Var = d1.f1984f;
                    } else {
                        z3.d.q("Unrecognized composite filter type.", new Object[0]);
                        throw null;
                    }
                } else {
                    d1Var = d1.f1983e;
                }
                A2.d();
                e1.v((e1) A2.f671d, d1Var);
                A2.d();
                e1.w((e1) A2.f671d, arrayList);
                l1 D2 = n1.D();
                D2.d();
                n1.x((n1) D2.f671d, (e1) A2.b());
                b6 = D2.b();
            }
            return (n1) b6;
        } else {
            z3.d.q("Unrecognized filter type %s", qVar.toString());
            throw null;
        }
    }

    public static String k(a2.f fVar, a2.p pVar) {
        a2.e eVar;
        List asList = Arrays.asList("projects", fVar.c, "databases", fVar.f35d);
        a2.p pVar2 = a2.p.f51d;
        if (asList.isEmpty()) {
            eVar = a2.p.f51d;
        } else {
            eVar = new a2.e(asList);
        }
        return ((a2.p) ((a2.p) eVar.b("documents")).a(pVar)).c();
    }

    public static f2 l(l1.p pVar) {
        e2 A = f2.A();
        A.f(pVar.c);
        A.d();
        f2.w((f2) A.f671d, pVar.f1943d);
        return (f2) A.b();
    }

    public static a2.p m(a2.p pVar) {
        boolean z5;
        if (pVar.c.size() > 4 && pVar.g(4).equals("documents")) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Tried to deserialize invalid key %s", z5, pVar);
        return (a2.p) pVar.j();
    }

    public static boolean n(a2.p pVar) {
        if (pVar.c.size() < 4 || !pVar.g(0).equals("projects") || !pVar.g(2).equals("databases")) {
            return false;
        }
        return true;
    }

    public final a2.i b(String str) {
        a2.p l5 = a2.p.l(str);
        z3.d.x("Tried to deserialize invalid key %s", n(l5), l5);
        String g5 = l5.g(1);
        a2.f fVar = this.f996a;
        z3.d.x("Tried to deserialize key from different project.", g5.equals(fVar.c), new Object[0]);
        z3.d.x("Tried to deserialize key from different database.", l5.g(3).equals(fVar.f35d), new Object[0]);
        return new a2.i(m(l5));
    }

    public final b2.h c(k2 k2Var) {
        b2.m mVar;
        boolean z5;
        b2.g gVar;
        if (k2Var.J()) {
            m2.m0 B = k2Var.B();
            int d6 = q.c0.d(B.x());
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 == 2) {
                        mVar = b2.m.c;
                    } else {
                        z3.d.q("Unknown precondition", new Object[0]);
                        throw null;
                    }
                } else {
                    mVar = new b2.m(f(B.A()), null);
                }
            } else {
                mVar = b2.m.a(B.z());
            }
        } else {
            mVar = b2.m.c;
        }
        b2.m mVar2 = mVar;
        ArrayList arrayList = new ArrayList();
        for (m2.a0 a0Var : k2Var.H()) {
            int d7 = q.c0.d(a0Var.F());
            if (d7 != 0) {
                if (d7 != 1) {
                    if (d7 != 4) {
                        if (d7 == 5) {
                            gVar = new b2.g(a2.m.l(a0Var.B()), new b2.c(a0Var.D().a()));
                        } else {
                            z3.d.q("Unknown FieldTransform proto: %s", a0Var);
                            throw null;
                        }
                    } else {
                        gVar = new b2.g(a2.m.l(a0Var.B()), new b2.c(a0Var.A().a()));
                    }
                } else {
                    gVar = new b2.g(a2.m.l(a0Var.B()), new b2.k(a0Var.C()));
                }
            } else {
                if (a0Var.E() == m2.z.f2025e) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Unknown transform setToServerValue: %s", z5, a0Var.E());
                gVar = new b2.g(a2.m.l(a0Var.B()), b2.n.f421a);
            }
            arrayList.add(gVar);
        }
        int ordinal = k2Var.D().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return new b2.h(b(k2Var.I()), mVar2);
                }
                z3.d.q("Unknown mutation operation: %d", k2Var.D());
                throw null;
            }
            return new b2.h(b(k2Var.C()), mVar2);
        } else if (k2Var.M()) {
            a2.i b6 = b(k2Var.F().A());
            a2.o e6 = a2.o.e(k2Var.F().z());
            m2.w G = k2Var.G();
            int y5 = G.y();
            HashSet hashSet = new HashSet(y5);
            for (int i5 = 0; i5 < y5; i5++) {
                hashSet.add(a2.m.l(G.x(i5)));
            }
            return new b2.l(b6, e6, new b2.f(hashSet), mVar2, arrayList);
        } else {
            return new b2.o(b(k2Var.F().A()), a2.o.e(k2Var.F().z()), mVar2, arrayList);
        }
    }

    public final String h(a2.i iVar) {
        return k(this.f996a, iVar.c);
    }

    public final k2 i(b2.h hVar) {
        boolean z5;
        m2.y G;
        com.google.protobuf.g0 b6;
        i2 N = k2.N();
        boolean z6 = hVar instanceof b2.o;
        a2.f fVar = this.f996a;
        if (z6) {
            a2.i iVar = hVar.f409a;
            m2.q C = m2.s.C();
            String k5 = k(fVar, iVar.c);
            C.d();
            m2.s.v((m2.s) C.f671d, k5);
            Map y5 = ((b2.o) hVar).f422d.b().N().y();
            C.d();
            m2.s.w((m2.s) C.f671d).putAll(y5);
            N.d();
            k2.x((k2) N.f671d, (m2.s) C.b());
        } else if (hVar instanceof b2.l) {
            a2.i iVar2 = hVar.f409a;
            m2.q C2 = m2.s.C();
            String k6 = k(fVar, iVar2.c);
            C2.d();
            m2.s.v((m2.s) C2.f671d, k6);
            Map y6 = ((b2.l) hVar).f417d.b().N().y();
            C2.d();
            m2.s.w((m2.s) C2.f671d).putAll(y6);
            N.d();
            k2.x((k2) N.f671d, (m2.s) C2.b());
            b2.f d6 = hVar.d();
            m2.v z7 = m2.w.z();
            for (a2.m mVar : d6.f406a) {
                String c = mVar.c();
                z7.d();
                m2.w.v((m2.w) z7.f671d, c);
            }
            N.d();
            k2.v((k2) N.f671d, (m2.w) z7.b());
        } else if (hVar instanceof b2.e) {
            String h5 = h(hVar.f409a);
            N.d();
            k2.z((k2) N.f671d, h5);
        } else if (hVar instanceof b2.q) {
            String h6 = h(hVar.f409a);
            N.d();
            k2.A((k2) N.f671d, h6);
        } else {
            z3.d.q("unknown mutation type %s", hVar.getClass());
            throw null;
        }
        for (b2.g gVar : hVar.c) {
            b2.p pVar = gVar.f408b;
            boolean z8 = pVar instanceof b2.n;
            a2.m mVar2 = gVar.f407a;
            if (z8) {
                m2.y G2 = m2.a0.G();
                String c6 = mVar2.c();
                G2.d();
                m2.a0.w((m2.a0) G2.f671d, c6);
                G2.d();
                m2.a0.y((m2.a0) G2.f671d);
                b6 = G2.b();
            } else {
                if (pVar instanceof b2.b) {
                    G = m2.a0.G();
                    String c7 = mVar2.c();
                    G.d();
                    m2.a0.w((m2.a0) G.f671d, c7);
                    m2.d B = m2.e.B();
                    List list = ((b2.b) pVar).f402a;
                    B.d();
                    m2.e.w((m2.e) B.f671d, list);
                    G.d();
                    m2.a0.v((m2.a0) G.f671d, (m2.e) B.b());
                } else if (pVar instanceof b2.a) {
                    G = m2.a0.G();
                    String c8 = mVar2.c();
                    G.d();
                    m2.a0.w((m2.a0) G.f671d, c8);
                    m2.d B2 = m2.e.B();
                    List list2 = ((b2.a) pVar).f402a;
                    B2.d();
                    m2.e.w((m2.e) B2.f671d, list2);
                    G.d();
                    m2.a0.x((m2.a0) G.f671d, (m2.e) B2.b());
                } else if (pVar instanceof b2.k) {
                    G = m2.a0.G();
                    String c9 = mVar2.c();
                    G.d();
                    m2.a0.w((m2.a0) G.f671d, c9);
                    h2 h2Var = ((b2.k) pVar).f416a;
                    G.d();
                    m2.a0.z((m2.a0) G.f671d, h2Var);
                } else {
                    z3.d.q("Unknown transform: %s", pVar);
                    throw null;
                }
                b6 = G.b();
            }
            m2.a0 a0Var = (m2.a0) b6;
            N.d();
            k2.w((k2) N.f671d, a0Var);
        }
        b2.m mVar3 = hVar.f410b;
        a2.q qVar = mVar3.f419a;
        Boolean bool = mVar3.f420b;
        if (qVar != null || bool != null) {
            if (qVar == null && bool == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            z3.d.x("Can't serialize an empty precondition", !z5, new Object[0]);
            m2.l0 B3 = m2.m0.B();
            a2.q qVar2 = mVar3.f419a;
            if (qVar2 != null) {
                f2 l5 = l(qVar2.c);
                B3.d();
                m2.m0.w((m2.m0) B3.f671d, l5);
            } else if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                B3.d();
                m2.m0.v((m2.m0) B3.f671d, booleanValue);
            } else {
                z3.d.q("Unknown Precondition", new Object[0]);
                throw null;
            }
            m2.m0 m0Var = (m2.m0) B3.b();
            N.d();
            k2.y((k2) N.f671d, m0Var);
        }
        return (k2) N.b();
    }

    public final z1 j(o0 o0Var) {
        boolean z5;
        f1 f1Var;
        boolean z6;
        y1 A = z1.A();
        z0 O = u1.O();
        a2.p pVar = o0Var.f3497d;
        a2.f fVar = this.f996a;
        String str = o0Var.f3498e;
        if (str != null) {
            if (pVar.c.size() % 2 == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            z3.d.x("Collection Group queries should be within a document path or root.", z6, new Object[0]);
            String k5 = k(fVar, pVar);
            A.d();
            z1.w((z1) A.f671d, k5);
            a1 z7 = b1.z();
            z7.d();
            b1.v((b1) z7.f671d, str);
            z7.d();
            b1.w((b1) z7.f671d);
            O.d();
            u1.v((u1) O.f671d, (b1) z7.b());
        } else {
            if (pVar.c.size() % 2 != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z3.d.x("Document queries with filters are not supported.", z5, new Object[0]);
            String k6 = k(fVar, (a2.p) pVar.k());
            A.d();
            z1.w((z1) A.f671d, k6);
            a1 z8 = b1.z();
            String f6 = pVar.f();
            z8.d();
            b1.v((b1) z8.f671d, f6);
            O.d();
            u1.v((u1) O.f671d, (b1) z8.b());
        }
        List list = o0Var.c;
        if (list.size() > 0) {
            n1 g5 = g(new x1.h(list, 1));
            O.d();
            u1.w((u1) O.f671d, g5);
        }
        for (x1.g0 g0Var : o0Var.f3496b) {
            o1 z9 = p1.z();
            if (q.c0.b(g0Var.f3426a, 1)) {
                f1Var = f1.f1989e;
            } else {
                f1Var = f1.f1990f;
            }
            z9.d();
            p1.w((p1) z9.f671d, f1Var);
            j1 y5 = k1.y();
            String c = g0Var.f3427b.c();
            y5.d();
            k1.v((k1) y5.f671d, c);
            z9.d();
            p1.v((p1) z9.f671d, (k1) y5.b());
            O.d();
            u1.x((u1) O.f671d, (p1) z9.b());
        }
        if (o0Var.e()) {
            com.google.protobuf.h0 y6 = com.google.protobuf.i0.y();
            int i5 = (int) o0Var.f3499f;
            y6.d();
            com.google.protobuf.i0.v((com.google.protobuf.i0) y6.f671d, i5);
            O.d();
            u1.A((u1) O.f671d, (com.google.protobuf.i0) y6.b());
        }
        x1.f fVar2 = o0Var.f3500g;
        if (fVar2 != null) {
            m2.o z10 = m2.p.z();
            z10.d();
            m2.p.v((m2.p) z10.f671d, fVar2.f3409b);
            z10.d();
            m2.p.w((m2.p) z10.f671d, fVar2.f3408a);
            O.d();
            u1.y((u1) O.f671d, (m2.p) z10.b());
        }
        x1.f fVar3 = o0Var.f3501h;
        if (fVar3 != null) {
            m2.o z11 = m2.p.z();
            z11.d();
            m2.p.v((m2.p) z11.f671d, fVar3.f3409b);
            z11.d();
            m2.p.w((m2.p) z11.f671d, !fVar3.f3408a);
            O.d();
            u1.z((u1) O.f671d, (m2.p) z11.b());
        }
        A.d();
        z1.v((z1) A.f671d, (u1) O.b());
        return (z1) A.b();
    }
}
