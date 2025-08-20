package z1;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeSet;
import m2.h2;
/* loaded from: classes.dex */
public final class t0 implements h {

    /* renamed from: k  reason: collision with root package name */
    public static final byte[] f4554k = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    public final b1 f4555a;

    /* renamed from: b  reason: collision with root package name */
    public final l0.j f4556b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f4557d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final o.a0 f4558e = new o.a0(7);

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f4559f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final PriorityQueue f4560g = new PriorityQueue(10, new c(3));

    /* renamed from: h  reason: collision with root package name */
    public boolean f4561h = false;

    /* renamed from: i  reason: collision with root package name */
    public int f4562i = -1;

    /* renamed from: j  reason: collision with root package name */
    public long f4563j = -1;

    public t0(b1 b1Var, l0.j jVar, v1.f fVar) {
        this.f4555a = b1Var;
        this.f4556b = jVar;
        String str = fVar.f3141a;
        this.c = str == null ? "" : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
        if (a2.r.f(r5) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
        r7 = new java.util.ArrayList(r0);
        r0 = new java.util.ArrayList();
        r8 = r5.G().a().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
        if (r8.hasNext() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        r10 = (m2.h2) r8.next();
        r11 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
        if (r11.hasNext() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
        r14 = new y1.c();
        r13 = ((y1.c) r11.next()).f4261a;
        r13 = java.util.Arrays.copyOf(r13.f4264a, r13.f4265b);
        r15 = r14.f4261a;
        r15.getClass();
        r15.a(r13.length);
        r4 = r13.length;
        r22 = r1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d4, code lost:
        if (r1 >= r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d6, code lost:
        r16 = r13[r1];
        r17 = r2;
        r2 = r15.f4264a;
        r18 = r3;
        r3 = r15.f4265b;
        r15.f4265b = r3 + 1;
        r2[r3] = r16;
        r1 = r1 + 1;
        r2 = r17;
        r3 = r18;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
        r1 = r14.a(r12);
        t0.a.Y(r10, r1);
        r1.H();
        r0.add(r14);
        r1 = r22;
        r2 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0109, code lost:
        r22 = r1;
        r17 = r2;
        r18 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] p(a2.a r20, x1.o0 r21, java.util.Collection r22) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.t0.p(a2.a, x1.o0, java.util.Collection):java.lang.Object[]");
    }

    public static a2.b s(Collection collection) {
        z3.d.x("Found empty index group when looking for least recent index offset.", !collection.isEmpty(), new Object[0]);
        Iterator it = collection.iterator();
        a2.b bVar = ((a2.a) it.next()).f27d.f33b;
        int i5 = bVar.f31e;
        while (it.hasNext()) {
            a2.b bVar2 = ((a2.a) it.next()).f27d.f33b;
            if (bVar2.compareTo(bVar) < 0) {
                bVar = bVar2;
            }
            i5 = Math.max(bVar2.f31e, i5);
        }
        return new a2.b(bVar.c, bVar.f30d, i5);
    }

    @Override // z1.h
    public final void a() {
        HashMap hashMap = new HashMap();
        b1 b1Var = this.f4555a;
        androidx.lifecycle.l0 x5 = b1Var.x("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?");
        x5.E(this.c);
        x5.L(new b0(2, hashMap));
        b1Var.x("SELECT index_id, collection_group, index_proto FROM index_configuration").L(new s0(this, 0, hashMap));
        this.f4561h = true;
    }

    @Override // z1.h
    public final a2.b b(x1.o0 o0Var) {
        ArrayList arrayList = new ArrayList();
        for (x1.o0 o0Var2 : t(o0Var)) {
            a2.a q3 = q(o0Var2);
            if (q3 != null) {
                arrayList.add(q3);
            }
        }
        return s(arrayList);
    }

    @Override // z1.h
    public final List c(String str) {
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        ArrayList arrayList = new ArrayList();
        androidx.lifecycle.l0 x5 = this.f4555a.x("SELECT parent FROM collection_parents WHERE collection_id = ?");
        x5.E(str);
        x5.L(new b0(1, arrayList));
        return arrayList;
    }

    @Override // z1.h
    public final a2.b d(String str) {
        Collection r5 = r(str);
        z3.d.x("minOffset was called for collection without indexes", !r5.isEmpty(), new Object[0]);
        return s(r5);
    }

    @Override // z1.h
    public final void e(a2.a aVar) {
        Object[] objArr = {Integer.valueOf(aVar.f25a)};
        b1 b1Var = this.f4555a;
        b1Var.w("DELETE FROM index_configuration WHERE index_id = ?", objArr);
        int i5 = aVar.f25a;
        b1Var.w("DELETE FROM index_entries WHERE index_id = ?", Integer.valueOf(i5));
        b1Var.w("DELETE FROM index_state WHERE index_id = ?", Integer.valueOf(i5));
        this.f4560g.remove(aVar);
        Map map = (Map) this.f4559f.get(aVar.f26b);
        if (map != null) {
            map.remove(Integer.valueOf(i5));
        }
    }

    @Override // z1.h
    public final void f(a2.p pVar) {
        boolean z5;
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        if (pVar.c.size() % 2 == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Expected a collection path.", z5, new Object[0]);
        if (this.f4558e.g(pVar)) {
            this.f4555a.w("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", pVar.f(), h4.i.k((a2.p) pVar.k()));
        }
    }

    @Override // z1.h
    public final void g(a2.a aVar) {
        k2.d dVar;
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        int i5 = this.f4562i + 1;
        String str = aVar.f26b;
        a2.c cVar = aVar.f27d;
        List<a2.d> list = aVar.c;
        a2.a aVar2 = new a2.a(i5, str, list, cVar);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i5);
        objArr[1] = str;
        this.f4556b.getClass();
        k2.a y5 = k2.g.y();
        y5.d();
        k2.g.v((k2.g) y5.f671d);
        for (a2.d dVar2 : list) {
            k2.c B = k2.e.B();
            String c = dVar2.c.c();
            B.d();
            k2.e.v((k2.e) B.f671d, c);
            int i6 = dVar2.f34d;
            if (i6 == 3) {
                B.d();
                k2.e.x((k2.e) B.f671d);
            } else {
                if (i6 == 1) {
                    dVar = k2.d.f1869e;
                } else {
                    dVar = k2.d.f1870f;
                }
                B.d();
                k2.e.w((k2.e) B.f671d, dVar);
            }
            y5.d();
            k2.g.w((k2.g) y5.f671d, (k2.e) B.b());
        }
        objArr[2] = ((k2.g) y5.b()).d();
        this.f4555a.w("INSERT INTO index_configuration (index_id, collection_group, index_proto) VALUES(?, ?, ?)", objArr);
        u(aVar2);
    }

    @Override // z1.h
    public final void h() {
        b1 b1Var = this.f4555a;
        b1Var.w("DELETE FROM index_configuration", new Object[0]);
        b1Var.w("DELETE FROM index_entries", new Object[0]);
        b1Var.w("DELETE FROM index_state", new Object[0]);
        this.f4560g.clear();
        this.f4559f.clear();
    }

    @Override // z1.h
    public final int i(x1.o0 o0Var) {
        List t5 = t(o0Var);
        Iterator it = t5.iterator();
        int i5 = 3;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x1.o0 o0Var2 = (x1.o0) it.next();
            a2.a q3 = q(o0Var2);
            if (q3 == null) {
                i5 = 1;
                break;
            }
            int size = q3.c.size();
            HashSet hashSet = new HashSet();
            int i6 = 0;
            for (x1.q qVar : o0Var2.c) {
                for (x1.p pVar : qVar.c()) {
                    if (!pVar.c.equals(a2.m.f43d)) {
                        x1.o oVar = x1.o.f3490j;
                        x1.o oVar2 = pVar.f3502a;
                        if (!oVar2.equals(oVar) && !oVar2.equals(x1.o.f3491k)) {
                            hashSet.add(pVar.c);
                        } else {
                            i6 = 1;
                        }
                    }
                }
            }
            for (x1.g0 g0Var : o0Var2.f3496b) {
                if (!g0Var.f3427b.equals(a2.m.f43d)) {
                    hashSet.add(g0Var.f3427b);
                }
            }
            if (size < hashSet.size() + i6) {
                i5 = 2;
            }
        }
        if (o0Var.e() && t5.size() > 1 && i5 == 3) {
            return 2;
        }
        return i5;
    }

    @Override // z1.h
    public final Collection j() {
        ArrayList arrayList = new ArrayList();
        for (Map map : this.f4559f.values()) {
            arrayList.addAll(map.values());
        }
        return arrayList;
    }

    @Override // z1.h
    public final void k(x1.o0 o0Var) {
        a2.a aVar;
        int i5;
        a2.d dVar;
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        for (x1.o0 o0Var2 : t(o0Var)) {
            int i6 = i(o0Var2);
            if (i6 == 1 || i6 == 2) {
                String str = o0Var2.f3498e;
                if (str == null) {
                    str = o0Var2.f3497d.f();
                }
                TreeSet treeSet = new TreeSet(new c(9));
                ArrayList arrayList = new ArrayList();
                for (x1.q qVar : o0Var2.c) {
                    x1.p pVar = (x1.p) qVar;
                    if (pVar.f()) {
                        treeSet.add(pVar);
                    } else {
                        arrayList.add(pVar);
                    }
                }
                if (treeSet.size() > 1) {
                    aVar = null;
                } else {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        x1.p pVar2 = (x1.p) it.next();
                        if (!pVar2.c.equals(a2.m.f43d)) {
                            x1.o oVar = x1.o.f3490j;
                            x1.o oVar2 = pVar2.f3502a;
                            boolean equals = oVar2.equals(oVar);
                            a2.m mVar = pVar2.c;
                            if (!equals && !oVar2.equals(x1.o.f3491k)) {
                                if (!hashSet.contains(mVar)) {
                                    hashSet.add(mVar);
                                    dVar = new a2.d(mVar, 1);
                                }
                            } else {
                                dVar = new a2.d(mVar, 3);
                            }
                            arrayList2.add(dVar);
                        }
                    }
                    for (x1.g0 g0Var : o0Var2.f3496b) {
                        if (!g0Var.f3427b.equals(a2.m.f43d)) {
                            a2.m mVar2 = g0Var.f3427b;
                            if (!hashSet.contains(mVar2)) {
                                hashSet.add(mVar2);
                                if (g0Var.f3426a == 1) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                                arrayList2.add(new a2.d(mVar2, i5));
                            }
                        }
                    }
                    aVar = new a2.a(-1, str, arrayList2, a2.a.f23e);
                }
                if (aVar != null) {
                    g(aVar);
                }
            }
        }
    }

    @Override // z1.h
    public final List l(x1.o0 o0Var) {
        String str;
        boolean z5;
        Iterator it;
        Collection collection;
        String str2;
        String str3;
        int i5;
        int i6;
        int i7;
        List list;
        int i8;
        byte[] bArr;
        Pair a6;
        Pair c;
        t0 t0Var = this;
        z3.d.x("IndexManager not started", t0Var.f4561h, new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = t(o0Var).iterator();
        while (true) {
            List list2 = null;
            if (it2.hasNext()) {
                x1.o0 o0Var2 = (x1.o0) it2.next();
                a2.a q3 = t0Var.q(o0Var2);
                if (q3 == null) {
                    return null;
                }
                arrayList3.add(Pair.create(o0Var2, q3));
            } else {
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Pair pair = (Pair) it3.next();
                    x1.o0 o0Var3 = (x1.o0) pair.first;
                    a2.a aVar = (a2.a) pair.second;
                    o0Var3.getClass();
                    a2.d a7 = aVar.a();
                    if (a7 != null) {
                        Iterator it4 = o0Var3.d(a7.c).iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                x1.p pVar = (x1.p) it4.next();
                                int ordinal = pVar.f3502a.ordinal();
                                h2 h2Var = pVar.f3503b;
                                if (ordinal != 6) {
                                    if (ordinal == 7) {
                                        list2 = h2Var.G().a();
                                        break;
                                    }
                                } else {
                                    list2 = Collections.singletonList(h2Var);
                                    break;
                                }
                            } else {
                                list2 = null;
                                break;
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it5 = aVar.b().iterator();
                    while (it5.hasNext()) {
                        a2.d dVar = (a2.d) it5.next();
                        Iterator it6 = o0Var3.d(dVar.c).iterator();
                        while (it6.hasNext()) {
                            x1.p pVar2 = (x1.p) it6.next();
                            it = it3;
                            int ordinal2 = pVar2.f3502a.ordinal();
                            Iterator it7 = it6;
                            a2.m mVar = dVar.c;
                            h2 h2Var2 = pVar2.f3503b;
                            Iterator it8 = it5;
                            if (ordinal2 != 2) {
                                if (ordinal2 != 3) {
                                    if (ordinal2 != 8) {
                                        if (ordinal2 != 9) {
                                            it3 = it;
                                            it6 = it7;
                                            it5 = it8;
                                        }
                                    }
                                }
                                linkedHashMap.put(mVar, h2Var2);
                                collection = linkedHashMap.values();
                                break;
                            }
                            linkedHashMap.put(mVar, h2Var2);
                            it3 = it;
                            it6 = it7;
                            it5 = it8;
                        }
                    }
                    it = it3;
                    collection = null;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it9 = aVar.b().iterator();
                    boolean z6 = true;
                    while (it9.hasNext()) {
                        a2.d dVar2 = (a2.d) it9.next();
                        Iterator it10 = it9;
                        boolean b6 = q.c0.b(dVar2.f34d, 1);
                        x1.f fVar = o0Var3.f3500g;
                        if (b6) {
                            c = o0Var3.a(dVar2, fVar);
                        } else {
                            c = o0Var3.c(dVar2, fVar);
                        }
                        arrayList4.add((h2) c.first);
                        z6 &= ((Boolean) c.second).booleanValue();
                        it9 = it10;
                    }
                    x1.f fVar2 = new x1.f(arrayList4, z6);
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it11 = aVar.b().iterator();
                    boolean z7 = true;
                    while (it11.hasNext()) {
                        a2.d dVar3 = (a2.d) it11.next();
                        Iterator it12 = it11;
                        boolean b7 = q.c0.b(dVar3.f34d, 1);
                        x1.f fVar3 = o0Var3.f3501h;
                        if (b7) {
                            a6 = o0Var3.c(dVar3, fVar3);
                        } else {
                            a6 = o0Var3.a(dVar3, fVar3);
                        }
                        arrayList5.add((h2) a6.first);
                        z7 &= ((Boolean) a6.second).booleanValue();
                        it11 = it12;
                    }
                    x1.f fVar4 = new x1.f(arrayList5, z7);
                    if (z3.d.I()) {
                        z3.d.p(1, "t0", "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", aVar, o0Var3, list2, fVar2, fVar4);
                    }
                    Object[] p = p(aVar, o0Var3, fVar2.f3409b);
                    if (fVar2.f3408a) {
                        str2 = ">=";
                    } else {
                        str2 = ">";
                    }
                    Object[] p5 = p(aVar, o0Var3, arrayList5);
                    if (z7) {
                        str3 = "<=";
                    } else {
                        str3 = "<";
                    }
                    Object[] p6 = p(aVar, o0Var3, collection);
                    if (list2 != null) {
                        i5 = list2.size();
                    } else {
                        i5 = 1;
                    }
                    int max = Math.max(p.length, p5.length) * i5;
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT document_key, directional_value FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value ");
                    sb.append(str2);
                    sb.append(" ? AND directional_value ");
                    sb.append(str3);
                    sb.append(" ? ");
                    StringBuilder i9 = e2.s.i(sb, max, " UNION ");
                    if (p6 != null) {
                        StringBuilder sb2 = new StringBuilder("SELECT document_key, directional_value FROM (");
                        sb2.append((CharSequence) i9);
                        sb2.append(") WHERE directional_value NOT IN (");
                        sb2.append((CharSequence) e2.s.i("?", p6.length, ", "));
                        sb2.append(")");
                        i9 = sb2;
                    }
                    if (list2 != null) {
                        i6 = list2.size();
                    } else {
                        i6 = 1;
                    }
                    int i10 = max / i6;
                    int i11 = max * 5;
                    if (p6 != null) {
                        i7 = p6.length;
                    } else {
                        i7 = 0;
                    }
                    Object[] objArr = new Object[i11 + i7];
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < max) {
                        objArr[i13] = Integer.valueOf(aVar.f25a);
                        int i14 = i13 + 2;
                        a2.a aVar2 = aVar;
                        objArr[i13 + 1] = t0Var.c;
                        int i15 = i13 + 3;
                        if (list2 != null) {
                            list = list2;
                            y1.c cVar = new y1.c();
                            i8 = max;
                            y1.b a8 = cVar.a(1);
                            t0.a.Y((h2) list2.get(i12 / i10), a8);
                            a8.H();
                            y1.e eVar = cVar.f4261a;
                            bArr = Arrays.copyOf(eVar.f4264a, eVar.f4265b);
                        } else {
                            list = list2;
                            i8 = max;
                            bArr = f4554k;
                        }
                        objArr[i14] = bArr;
                        int i16 = i13 + 4;
                        int i17 = i12 % i10;
                        objArr[i15] = p[i17];
                        i13 += 5;
                        objArr[i16] = p5[i17];
                        i12++;
                        t0Var = this;
                        aVar = aVar2;
                        list2 = list;
                        max = i8;
                    }
                    if (p6 != null) {
                        int length = p6.length;
                        int i18 = 0;
                        while (i18 < length) {
                            objArr[i13] = p6[i18];
                            i18++;
                            i13++;
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(i9.toString());
                    arrayList6.addAll(Arrays.asList(objArr));
                    Object[] array = arrayList6.toArray();
                    arrayList.add(String.valueOf(array[0]));
                    arrayList2.addAll(Arrays.asList(array).subList(1, array.length));
                    t0Var = this;
                    it3 = it;
                    list2 = null;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(TextUtils.join(" UNION ", arrayList));
                sb3.append("ORDER BY directional_value, document_key ");
                List list3 = o0Var.f3496b;
                if (q.c0.b(((x1.g0) list3.get(list3.size() - 1)).f3426a, 1)) {
                    str = "asc ";
                } else {
                    str = "desc ";
                }
                sb3.append(str);
                String n5 = a2.l.n("SELECT DISTINCT document_key FROM (", sb3.toString(), ")");
                if (o0Var.e()) {
                    n5 = n5 + " LIMIT " + o0Var.f3499f;
                }
                if (arrayList2.size() < 1000) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Cannot perform query with more than 999 bind elements", z5, new Object[0]);
                androidx.lifecycle.l0 x5 = this.f4555a.x(n5);
                x5.E(arrayList2.toArray());
                ArrayList arrayList7 = new ArrayList();
                x5.L(new p0(0, arrayList7));
                z3.d.p(1, "t0", "Index scan returned %s documents", Integer.valueOf(arrayList7.size()));
                return arrayList7;
            }
        }
    }

    @Override // z1.h
    public final void m(String str, a2.b bVar) {
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        this.f4563j++;
        for (a2.a aVar : r(str)) {
            a2.a aVar2 = new a2.a(aVar.f25a, aVar.f26b, aVar.c, new a2.c(this.f4563j, bVar));
            a2.q qVar = bVar.c;
            this.f4555a.w("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(aVar.f25a), this.c, Long.valueOf(this.f4563j), Long.valueOf(qVar.c.c), Integer.valueOf(qVar.c.f1943d), h4.i.k(bVar.f30d.c), Integer.valueOf(bVar.f31e));
            u(aVar2);
        }
    }

    @Override // z1.h
    public final String n() {
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        a2.a aVar = (a2.a) this.f4560g.peek();
        if (aVar != null) {
            return aVar.f26b;
        }
        return null;
    }

    @Override // z1.h
    public final void o(r1.d dVar) {
        byte[] copyOf;
        Comparator cVar;
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        Iterator it = dVar.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            a2.p pVar = ((a2.i) entry.getKey()).c;
            for (a2.a aVar : r(pVar.g(pVar.c.size() - 2))) {
                a2.i iVar = (a2.i) entry.getKey();
                TreeSet treeSet = new TreeSet();
                androidx.lifecycle.l0 x5 = this.f4555a.x("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?");
                x5.E(Integer.valueOf(aVar.f25a), iVar.c.c(), this.c);
                x5.L(new r0(treeSet, aVar, iVar, 0));
                a2.g gVar = (a2.g) entry.getValue();
                TreeSet treeSet2 = new TreeSet();
                y1.c cVar2 = new y1.c();
                Iterator it2 = aVar.b().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        a2.d dVar2 = (a2.d) it2.next();
                        h2 f6 = ((a2.n) gVar).f48f.f(dVar2.c);
                        if (f6 == null) {
                            copyOf = null;
                            break;
                        }
                        y1.b a6 = cVar2.a(dVar2.f34d);
                        t0.a.Y(f6, a6);
                        a6.H();
                    } else {
                        y1.e eVar = cVar2.f4261a;
                        copyOf = Arrays.copyOf(eVar.f4264a, eVar.f4265b);
                        break;
                    }
                }
                if (copyOf != null) {
                    a2.d a7 = aVar.a();
                    int i5 = aVar.f25a;
                    a2.n nVar = (a2.n) gVar;
                    if (a7 != null) {
                        h2 f7 = nVar.f48f.f(a7.c);
                        if (a2.r.f(f7)) {
                            for (h2 h2Var : f7.G().a()) {
                                y1.c cVar3 = new y1.c();
                                y1.b a8 = cVar3.a(1);
                                t0.a.Y(h2Var, a8);
                                a8.H();
                                y1.e eVar2 = cVar3.f4261a;
                                treeSet2.add(new y1.a(i5, nVar.f45b, Arrays.copyOf(eVar2.f4264a, eVar2.f4265b), copyOf));
                            }
                        }
                    } else {
                        treeSet2.add(new y1.a(i5, nVar.f45b, new byte[0], copyOf));
                    }
                }
                if (!treeSet.equals(treeSet2)) {
                    final a2.g gVar2 = (a2.g) entry.getValue();
                    z3.d.p(1, "t0", "Updating index entries for document '%s'", ((a2.n) gVar2).f45b);
                    e2.i iVar2 = new e2.i(this) { // from class: z1.q0

                        /* renamed from: b  reason: collision with root package name */
                        public final /* synthetic */ t0 f4531b;

                        {
                            this.f4531b = this;
                        }

                        @Override // e2.i
                        public final void accept(Object obj) {
                            int i6 = r3;
                            a2.g gVar3 = gVar2;
                            t0 t0Var = this.f4531b;
                            switch (i6) {
                                case 0:
                                    y1.a aVar2 = (y1.a) obj;
                                    t0Var.getClass();
                                    t0Var.f4555a.w("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(aVar2.c), t0Var.c, aVar2.f4257e, aVar2.f4258f, ((a2.n) gVar3).f45b.c.c());
                                    return;
                                default:
                                    y1.a aVar3 = (y1.a) obj;
                                    t0Var.getClass();
                                    t0Var.f4555a.w("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(aVar3.c), t0Var.c, aVar3.f4257e, aVar3.f4258f, ((a2.n) gVar3).f45b.c.c());
                                    return;
                            }
                        }
                    };
                    e2.i iVar3 = new e2.i(this) { // from class: z1.q0

                        /* renamed from: b  reason: collision with root package name */
                        public final /* synthetic */ t0 f4531b;

                        {
                            this.f4531b = this;
                        }

                        @Override // e2.i
                        public final void accept(Object obj) {
                            int i6 = r3;
                            a2.g gVar3 = gVar2;
                            t0 t0Var = this.f4531b;
                            switch (i6) {
                                case 0:
                                    y1.a aVar2 = (y1.a) obj;
                                    t0Var.getClass();
                                    t0Var.f4555a.w("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(aVar2.c), t0Var.c, aVar2.f4257e, aVar2.f4258f, ((a2.n) gVar3).f45b.c.c());
                                    return;
                                default:
                                    y1.a aVar3 = (y1.a) obj;
                                    t0Var.getClass();
                                    t0Var.f4555a.w("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(aVar3.c), t0Var.c, aVar3.f4257e, aVar3.f4258f, ((a2.n) gVar3).f45b.c.c());
                                    return;
                            }
                        }
                    };
                    o.c cVar4 = e2.s.f1098a;
                    Iterator it3 = treeSet.iterator();
                    Iterator it4 = treeSet2.iterator();
                    if (treeSet.comparator() != null) {
                        cVar = treeSet.comparator();
                    } else {
                        cVar = new c(11);
                    }
                    e2.s.g(it3, it4, cVar, iVar2, iVar3);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d0, code lost:
        r9.add(((a2.d) r8.get(r10)).c.c());
        r10 = r10 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final a2.a q(x1.o0 r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.t0.q(x1.o0):a2.a");
    }

    public final Collection r(String str) {
        z3.d.x("IndexManager not started", this.f4561h, new Object[0]);
        Map map = (Map) this.f4559f.get(str);
        return map == null ? Collections.emptyList() : map.values();
    }

    public final List t(x1.o0 o0Var) {
        List<x1.q> singletonList;
        HashMap hashMap = this.f4557d;
        if (hashMap.containsKey(o0Var)) {
            return (List) hashMap.get(o0Var);
        }
        ArrayList arrayList = new ArrayList();
        if (o0Var.c.isEmpty()) {
            arrayList.add(o0Var);
        } else {
            x1.h hVar = new x1.h(o0Var.c, 1);
            if (Collections.unmodifiableList(hVar.f3428a).isEmpty()) {
                singletonList = Collections.emptyList();
            } else {
                x1.q o5 = t0.a.o(t0.a.p(hVar));
                z3.d.x("computeDistributedNormalForm did not result in disjunctive normal form", t0.a.G(o5), new Object[0]);
                if (!(o5 instanceof x1.p) && !t0.a.H(o5)) {
                    singletonList = o5.b();
                } else {
                    singletonList = Collections.singletonList(o5);
                }
            }
            for (x1.q qVar : singletonList) {
                arrayList.add(new x1.o0(o0Var.f3497d, o0Var.f3498e, qVar.b(), o0Var.f3496b, o0Var.f3499f, o0Var.f3500g, o0Var.f3501h));
            }
        }
        hashMap.put(o0Var, arrayList);
        return arrayList;
    }

    public final void u(a2.a aVar) {
        HashMap hashMap = this.f4559f;
        String str = aVar.f26b;
        Map map = (Map) hashMap.get(str);
        if (map == null) {
            map = new HashMap();
            hashMap.put(str, map);
        }
        int i5 = aVar.f25a;
        a2.a aVar2 = (a2.a) map.get(Integer.valueOf(i5));
        PriorityQueue priorityQueue = this.f4560g;
        if (aVar2 != null) {
            priorityQueue.remove(aVar2);
        }
        map.put(Integer.valueOf(i5), aVar);
        priorityQueue.add(aVar);
        this.f4562i = Math.max(this.f4562i, i5);
        this.f4563j = Math.max(this.f4563j, aVar.f27d.f32a);
    }
}
