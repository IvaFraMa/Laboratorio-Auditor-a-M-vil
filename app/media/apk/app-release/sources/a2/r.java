package a2;

import com.google.protobuf.e2;
import com.google.protobuf.f2;
import e2.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import m2.d0;
import m2.g2;
import m2.h2;
import m2.i0;
import m2.k0;
import q.c0;
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final h2 f53a;

    /* renamed from: b  reason: collision with root package name */
    public static final h2 f54b;
    public static final h2 c;

    /* renamed from: d  reason: collision with root package name */
    public static final h2 f55d;

    /* renamed from: e  reason: collision with root package name */
    public static final h2 f56e;

    /* renamed from: f  reason: collision with root package name */
    public static final h2 f57f;

    /* renamed from: g  reason: collision with root package name */
    public static final h2 f58g;

    /* renamed from: h  reason: collision with root package name */
    public static final h2 f59h;

    /* renamed from: i  reason: collision with root package name */
    public static final h2 f60i;

    /* renamed from: j  reason: collision with root package name */
    public static final h2 f61j;

    /* renamed from: k  reason: collision with root package name */
    public static final h2 f62k;

    /* renamed from: l  reason: collision with root package name */
    public static final h2 f63l;

    /* renamed from: m  reason: collision with root package name */
    public static final h2 f64m;

    /* renamed from: n  reason: collision with root package name */
    public static final h2 f65n;

    /* renamed from: o  reason: collision with root package name */
    public static final h2 f66o;
    public static final h2 p;

    static {
        g2 S = h2.S();
        S.g(Double.NaN);
        f53a = (h2) S.b();
        g2 S2 = h2.S();
        S2.d();
        h2.C((h2) S2.f671d);
        h2 h2Var = (h2) S2.b();
        f54b = h2Var;
        c = h2Var;
        g2 S3 = h2.S();
        S3.k("__max__");
        h2 h2Var2 = (h2) S3.b();
        f55d = h2Var2;
        g2 S4 = h2.S();
        i0 B = k0.B();
        B.f(h2Var2, "__type__");
        S4.i(B);
        f56e = (h2) S4.b();
        g2 S5 = h2.S();
        S5.k("__vector__");
        h2 h2Var3 = (h2) S5.b();
        f57f = h2Var3;
        g2 S6 = h2.S();
        i0 B2 = k0.B();
        B2.f(h2Var3, "__type__");
        g2 S7 = h2.S();
        S7.f(m2.e.B());
        B2.f((h2) S7.b(), "value");
        S6.i(B2);
        f58g = (h2) S6.b();
        g2 S8 = h2.S();
        S8.d();
        h2.D((h2) S8.f671d, false);
        f59h = (h2) S8.b();
        g2 S9 = h2.S();
        S9.g(Double.NaN);
        f60i = (h2) S9.b();
        g2 S10 = h2.S();
        e2 A = f2.A();
        A.f(Long.MIN_VALUE);
        S10.l(A);
        f61j = (h2) S10.b();
        g2 S11 = h2.S();
        S11.k("");
        f62k = (h2) S11.b();
        g2 S12 = h2.S();
        com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
        S12.d();
        h2.x((h2) S12.f671d, mVar);
        f63l = (h2) S12.b();
        i b6 = i.b();
        g2 S13 = h2.S();
        String format = String.format("projects/%s/databases/%s/documents/%s", "", "", b6.c.c());
        S13.d();
        h2.y((h2) S13.f671d, format);
        f64m = (h2) S13.b();
        g2 S14 = h2.S();
        y2.a A2 = y2.b.A();
        A2.d();
        y2.b.v((y2.b) A2.f671d, -90.0d);
        A2.d();
        y2.b.w((y2.b) A2.f671d, -180.0d);
        S14.d();
        h2.z((h2) S14.f671d, (y2.b) A2.b());
        f65n = (h2) S14.b();
        g2 S15 = h2.S();
        m2.e y5 = m2.e.y();
        S15.d();
        h2.A(y5, (h2) S15.f671d);
        f66o = (h2) S15.b();
        g2 S16 = h2.S();
        S16.j(k0.w());
        p = (h2) S16.b();
    }

    public static void a(StringBuilder sb, h2 h2Var) {
        String str;
        boolean z5 = true;
        switch (c0.d(h2Var.R())) {
            case 0:
                str = "null";
                break;
            case 1:
                sb.append(h2Var.H());
                return;
            case 2:
                sb.append(h2Var.M());
                return;
            case 3:
                sb.append(h2Var.K());
                return;
            case 4:
                f2 Q = h2Var.Q();
                sb.append(String.format("time(%s,%s)", Long.valueOf(Q.z()), Integer.valueOf(Q.y())));
                return;
            case 5:
                str = h2Var.P();
                break;
            case 6:
                str = s.j(h2Var.I());
                break;
            case 7:
                z3.d.x("Value should be a ReferenceValue", i(h2Var), new Object[0]);
                sb.append(i.c(h2Var.O()));
                return;
            case 8:
                y2.b L = h2Var.L();
                sb.append(String.format("geo(%s,%s)", Double.valueOf(L.y()), Double.valueOf(L.z())));
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                m2.e G = h2Var.G();
                sb.append("[");
                for (int i5 = 0; i5 < G.A(); i5++) {
                    a(sb, G.z(i5));
                    if (i5 != G.A() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("]");
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                k0 N = h2Var.N();
                ArrayList arrayList = new ArrayList(N.y().keySet());
                Collections.sort(arrayList);
                sb.append("{");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!z5) {
                        sb.append(",");
                    } else {
                        z5 = false;
                    }
                    sb.append(str2);
                    sb.append(":");
                    a(sb, N.A(str2));
                }
                sb.append("}");
                return;
            default:
                z3.d.q("Invalid value type: ".concat(l.B(h2Var.R())), new Object[0]);
                throw null;
        }
        sb.append(str);
    }

    public static int b(h2 h2Var, h2 h2Var2) {
        int l5 = l(h2Var);
        int l6 = l(h2Var2);
        if (l5 != l6) {
            return s.d(l5, l6);
        }
        int i5 = 0;
        if (l5 != Integer.MAX_VALUE) {
            switch (l5) {
                case 0:
                    return 0;
                case 1:
                    boolean H = h2Var.H();
                    boolean H2 = h2Var2.H();
                    o.c cVar = s.f1098a;
                    if (H == H2) {
                        return 0;
                    }
                    if (H) {
                        return 1;
                    }
                    return -1;
                case 2:
                    if (h2Var.R() == 4) {
                        double K = h2Var.K();
                        if (h2Var2.R() == 4) {
                            double K2 = h2Var2.K();
                            o.c cVar2 = s.f1098a;
                            return d0.o(K, K2);
                        } else if (h2Var2.R() == 3) {
                            return s.e(K, h2Var2.M());
                        }
                    } else if (h2Var.R() == 3) {
                        long M = h2Var.M();
                        if (h2Var2.R() == 3) {
                            long M2 = h2Var2.M();
                            o.c cVar3 = s.f1098a;
                            return Long.compare(M, M2);
                        } else if (h2Var2.R() == 4) {
                            return s.e(h2Var2.K(), M) * (-1);
                        }
                    }
                    z3.d.q("Unexpected values: %s vs %s", h2Var, h2Var2);
                    throw null;
                case 3:
                    f2 Q = h2Var.Q();
                    f2 Q2 = h2Var2.Q();
                    long z5 = Q.z();
                    long z6 = Q2.z();
                    o.c cVar4 = s.f1098a;
                    int compare = Long.compare(z5, z6);
                    if (compare == 0) {
                        return s.d(Q.y(), Q2.y());
                    }
                    return compare;
                case 4:
                    f2 z7 = t0.a.z(h2Var);
                    f2 z8 = t0.a.z(h2Var2);
                    long z9 = z7.z();
                    long z10 = z8.z();
                    o.c cVar5 = s.f1098a;
                    int compare2 = Long.compare(z9, z10);
                    if (compare2 == 0) {
                        return s.d(z7.y(), z8.y());
                    }
                    return compare2;
                case 5:
                    return s.f(h2Var.P(), h2Var2.P());
                case 6:
                    return s.c(h2Var.I(), h2Var2.I());
                case 7:
                    String O = h2Var.O();
                    String O2 = h2Var2.O();
                    String[] split = O.split("/", -1);
                    String[] split2 = O2.split("/", -1);
                    int min = Math.min(split.length, split2.length);
                    while (i5 < min) {
                        int compareTo = split[i5].compareTo(split2[i5]);
                        if (compareTo == 0) {
                            i5++;
                        } else {
                            return compareTo;
                        }
                    }
                    return s.d(split.length, split2.length);
                case 8:
                    y2.b L = h2Var.L();
                    y2.b L2 = h2Var2.L();
                    double y5 = L.y();
                    double y6 = L2.y();
                    o.c cVar6 = s.f1098a;
                    int o5 = d0.o(y5, y6);
                    if (o5 == 0) {
                        return d0.o(L.z(), L2.z());
                    }
                    return o5;
                case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    return c(h2Var.G(), h2Var2.G());
                case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    k0 N = h2Var.N();
                    k0 N2 = h2Var2.N();
                    Map y7 = N.y();
                    Map y8 = N2.y();
                    m2.e G = ((h2) y7.get("value")).G();
                    m2.e G2 = ((h2) y8.get("value")).G();
                    int d6 = s.d(G.A(), G2.A());
                    if (d6 == 0) {
                        return c(G, G2);
                    }
                    return d6;
                case 11:
                    k0 N3 = h2Var.N();
                    k0 N4 = h2Var2.N();
                    Iterator it = new TreeMap(N3.y()).entrySet().iterator();
                    Iterator it2 = new TreeMap(N4.y()).entrySet().iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        int f6 = s.f((String) entry.getKey(), (String) entry2.getKey());
                        if (f6 == 0) {
                            int b6 = b((h2) entry.getValue(), (h2) entry2.getValue());
                            if (b6 != 0) {
                                return b6;
                            }
                        } else {
                            return f6;
                        }
                    }
                    boolean hasNext = it.hasNext();
                    boolean hasNext2 = it2.hasNext();
                    o.c cVar7 = s.f1098a;
                    if (hasNext != hasNext2) {
                        if (hasNext) {
                            i5 = 1;
                        } else {
                            i5 = -1;
                        }
                    }
                    return i5;
                default:
                    z3.d.q(c0.c("Invalid value type: ", l5), new Object[0]);
                    throw null;
            }
        }
        return 0;
    }

    public static int c(m2.e eVar, m2.e eVar2) {
        int min = Math.min(eVar.A(), eVar2.A());
        for (int i5 = 0; i5 < min; i5++) {
            int b6 = b(eVar.z(i5), eVar2.z(i5));
            if (b6 != 0) {
                return b6;
            }
        }
        return s.d(eVar.A(), eVar2.A());
    }

    public static boolean d(m2.f fVar, h2 h2Var) {
        for (h2 h2Var2 : fVar.a()) {
            if (e(h2Var2, h2Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c3, code lost:
        if (r5.M() == r6.M()) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e7, code lost:
        if (java.lang.Double.doubleToLongBits(r5.K()) == java.lang.Double.doubleToLongBits(r6.K())) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean e(m2.h2 r5, m2.h2 r6) {
        /*
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto Lea
            if (r6 != 0) goto Lb
            goto Lea
        Lb:
            int r2 = l(r5)
            int r3 = l(r6)
            if (r2 == r3) goto L16
            return r1
        L16:
            r3 = 2
            r4 = 4
            if (r2 == r3) goto Lac
            if (r2 == r4) goto L9f
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r3) goto L9e
            switch(r2) {
                case 9: goto L71;
                case 10: goto L29;
                case 11: goto L29;
                default: goto L24;
            }
        L24:
            boolean r5 = r5.equals(r6)
            return r5
        L29:
            m2.k0 r5 = r5.N()
            m2.k0 r6 = r6.N()
            int r2 = r5.x()
            int r3 = r6.x()
            if (r2 == r3) goto L3d
        L3b:
            r0 = 0
            goto L70
        L3d:
            java.util.Map r5 = r5.y()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Map r3 = r6.y()
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r3 = r3.get(r4)
            m2.h2 r3 = (m2.h2) r3
            java.lang.Object r2 = r2.getValue()
            m2.h2 r2 = (m2.h2) r2
            boolean r2 = e(r2, r3)
            if (r2 != 0) goto L49
            goto L3b
        L70:
            return r0
        L71:
            m2.e r5 = r5.G()
            m2.e r6 = r6.G()
            int r2 = r5.A()
            int r3 = r6.A()
            if (r2 == r3) goto L85
        L83:
            r0 = 0
            goto L9e
        L85:
            r2 = 0
        L86:
            int r3 = r5.A()
            if (r2 >= r3) goto L9e
            m2.h2 r3 = r5.z(r2)
            m2.h2 r4 = r6.z(r2)
            boolean r3 = e(r3, r4)
            if (r3 != 0) goto L9b
            goto L83
        L9b:
            int r2 = r2 + 1
            goto L86
        L9e:
            return r0
        L9f:
            com.google.protobuf.f2 r5 = t0.a.z(r5)
            com.google.protobuf.f2 r6 = t0.a.z(r6)
            boolean r5 = r5.equals(r6)
            return r5
        Lac:
            int r2 = r5.R()
            r3 = 3
            if (r2 != r3) goto Lc9
            int r2 = r6.R()
            if (r2 != r3) goto Lc9
            long r2 = r5.M()
            long r5 = r6.M()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 != 0) goto Lc6
            goto Lc7
        Lc6:
            r0 = 0
        Lc7:
            r1 = r0
            goto Lea
        Lc9:
            int r2 = r5.R()
            if (r2 != r4) goto Lea
            int r2 = r6.R()
            if (r2 != r4) goto Lea
            double r2 = r5.K()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            double r5 = r6.K()
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 != 0) goto Lc6
            goto Lc7
        Lea:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.r.e(m2.h2, m2.h2):boolean");
    }

    public static boolean f(h2 h2Var) {
        return h2Var != null && h2Var.R() == 10;
    }

    public static boolean g(h2 h2Var) {
        return h2Var != null && h2Var.R() == 4;
    }

    public static boolean h(h2 h2Var) {
        return h2Var != null && h2Var.R() == 3;
    }

    public static boolean i(h2 h2Var) {
        return h2Var != null && h2Var.R() == 8;
    }

    public static boolean j(h2 h2Var) {
        return f57f.equals(h2Var.N().y().get("__type__"));
    }

    public static h2 k(f fVar, i iVar) {
        g2 S = h2.S();
        String format = String.format("projects/%s/databases/%s/documents/%s", fVar.c, fVar.f35d, iVar.c.c());
        S.d();
        h2.y((h2) S.f671d, format);
        return (h2) S.b();
    }

    public static int l(h2 h2Var) {
        switch (c0.d(h2Var.R())) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return 9;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                if (t0.a.I(h2Var)) {
                    return 4;
                }
                if (f55d.equals(h2Var.N().y().get("__type__"))) {
                    return Integer.MAX_VALUE;
                }
                if (j(h2Var)) {
                    return 10;
                }
                return 11;
            default:
                z3.d.q("Invalid value type: ".concat(l.B(h2Var.R())), new Object[0]);
                throw null;
        }
    }
}
