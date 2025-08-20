package x1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: l  reason: collision with root package name */
    public static final g0 f3436l;

    /* renamed from: m  reason: collision with root package name */
    public static final g0 f3437m;

    /* renamed from: a  reason: collision with root package name */
    public final List f3438a;

    /* renamed from: b  reason: collision with root package name */
    public List f3439b;
    public o0 c;

    /* renamed from: d  reason: collision with root package name */
    public o0 f3440d;

    /* renamed from: e  reason: collision with root package name */
    public final List f3441e;

    /* renamed from: f  reason: collision with root package name */
    public final a2.p f3442f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3443g;

    /* renamed from: h  reason: collision with root package name */
    public final long f3444h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3445i;

    /* renamed from: j  reason: collision with root package name */
    public final f f3446j;

    /* renamed from: k  reason: collision with root package name */
    public final f f3447k;

    static {
        a2.m mVar = a2.m.f43d;
        f3436l = new g0(1, mVar);
        f3437m = new g0(2, mVar);
    }

    public i0(a2.p pVar, String str) {
        this(pVar, str, Collections.emptyList(), Collections.emptyList(), -1L, 1, null, null);
    }

    public final h0 a() {
        return new h0(d());
    }

    public final i0 b(q qVar) {
        z3.d.x("No filter is allowed for document query", !e(), new Object[0]);
        ArrayList arrayList = new ArrayList(this.f3441e);
        arrayList.add(qVar);
        return new i0(this.f3442f, this.f3443g, arrayList, this.f3438a, this.f3444h, this.f3445i, this.f3446j, this.f3447k);
    }

    public final TreeSet c() {
        TreeSet treeSet = new TreeSet();
        for (q qVar : this.f3441e) {
            for (p pVar : qVar.c()) {
                if (pVar.f()) {
                    treeSet.add(pVar.c);
                }
            }
        }
        return treeSet;
    }

    public final synchronized List d() {
        int i5;
        g0 g0Var;
        try {
            if (this.f3439b == null) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (g0 g0Var2 : this.f3438a) {
                    arrayList.add(g0Var2);
                    hashSet.add(g0Var2.f3427b.c());
                }
                if (this.f3438a.size() > 0) {
                    List list = this.f3438a;
                    i5 = ((g0) list.get(list.size() - 1)).f3426a;
                } else {
                    i5 = 1;
                }
                Iterator it = c().iterator();
                while (it.hasNext()) {
                    a2.m mVar = (a2.m) it.next();
                    if (!hashSet.contains(mVar.c()) && !mVar.equals(a2.m.f43d)) {
                        arrayList.add(new g0(i5, mVar));
                    }
                }
                if (!hashSet.contains(a2.m.f43d.c())) {
                    if (q.c0.b(i5, 1)) {
                        g0Var = f3436l;
                    } else {
                        g0Var = f3437m;
                    }
                    arrayList.add(g0Var);
                }
                this.f3439b = Collections.unmodifiableList(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3439b;
    }

    public final boolean e() {
        return a2.i.e(this.f3442f) && this.f3443g == null && this.f3441e.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        if (this.f3445i != i0Var.f3445i) {
            return false;
        }
        return i().equals(i0Var.i());
    }

    public final i0 f(long j5) {
        return new i0(this.f3442f, this.f3443g, this.f3441e, this.f3438a, j5, 1, this.f3446j, this.f3447k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
        if (r2.i(r0) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
        r0 = d().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        if (r0.hasNext() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
        r2 = (x1.g0) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
        if (r2.f3427b.equals(a2.m.f43d) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
        if (r8.f48f.f(r2.f3427b) != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
        r0 = r7.f3441e.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
        if (r0.hasNext() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
        if (((x1.q) r0.next()).d(r8) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
        r0 = r7.f3446j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
        if (r0 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
        r2 = r0.a(d(), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
        if (r0.f3408a == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00aa, code lost:
        if (r2 > 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
        if (r2 >= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00af, code lost:
        r0 = r7.f3447k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b3, code lost:
        r8 = r0.a(d(), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bd, code lost:
        if (r0.f3408a == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
        if (r8 < 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:
        if (r8 <= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(a2.g r8) {
        /*
            r7 = this;
            a2.n r8 = (a2.n) r8
            boolean r0 = r8.d()
            if (r0 == 0) goto Lc5
            a2.i r0 = r8.f45b
            a2.p r0 = r0.c
            r1 = 1
            a2.p r2 = r7.f3442f
            java.lang.String r3 = r7.f3443g
            if (r3 == 0) goto L36
            java.util.List r4 = r0.c
            int r4 = r4.size()
            r5 = 2
            if (r4 < r5) goto Lc5
            java.util.List r4 = r0.c
            int r6 = r4.size()
            int r6 = r6 - r5
            java.lang.Object r4 = r4.get(r6)
            java.lang.String r4 = (java.lang.String) r4
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Lc5
            boolean r0 = r2.i(r0)
            if (r0 == 0) goto Lc5
            goto L58
        L36:
            boolean r3 = a2.i.e(r2)
            if (r3 == 0) goto L43
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc5
            goto L58
        L43:
            boolean r3 = r2.i(r0)
            if (r3 == 0) goto Lc5
            java.util.List r2 = r2.c
            int r2 = r2.size()
            java.util.List r0 = r0.c
            int r0 = r0.size()
            int r0 = r0 - r1
            if (r2 != r0) goto Lc5
        L58:
            java.util.List r0 = r7.d()
            java.util.Iterator r0 = r0.iterator()
        L60:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L81
            java.lang.Object r2 = r0.next()
            x1.g0 r2 = (x1.g0) r2
            a2.m r3 = r2.f3427b
            a2.m r4 = a2.m.f43d
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L60
            a2.o r3 = r8.f48f
            a2.m r2 = r2.f3427b
            m2.h2 r2 = r3.f(r2)
            if (r2 != 0) goto L60
            goto Lc5
        L81:
            java.util.List r0 = r7.f3441e
            java.util.Iterator r0 = r0.iterator()
        L87:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r0.next()
            x1.q r2 = (x1.q) r2
            boolean r2 = r2.d(r8)
            if (r2 != 0) goto L87
            goto Lc5
        L9a:
            x1.f r0 = r7.f3446j
            if (r0 == 0) goto Laf
            java.util.List r2 = r7.d()
            int r2 = r0.a(r2, r8)
            boolean r0 = r0.f3408a
            if (r0 == 0) goto Lad
            if (r2 > 0) goto Lc5
            goto Laf
        Lad:
            if (r2 >= 0) goto Lc5
        Laf:
            x1.f r0 = r7.f3447k
            if (r0 == 0) goto Lc6
            java.util.List r2 = r7.d()
            int r8 = r0.a(r2, r8)
            boolean r0 = r0.f3408a
            if (r0 == 0) goto Lc2
            if (r8 < 0) goto Lc5
            goto Lc6
        Lc2:
            if (r8 <= 0) goto Lc5
            goto Lc6
        Lc5:
            r1 = 0
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.i0.g(a2.g):boolean");
    }

    public final boolean h() {
        if (!this.f3441e.isEmpty() || this.f3444h != -1 || this.f3446j != null || this.f3447k != null) {
            return false;
        }
        List list = this.f3438a;
        if (!list.isEmpty() && (list.size() != 1 || !((g0) list.get(0)).f3427b.equals(a2.m.f43d))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return q.c0.d(this.f3445i) + (i().hashCode() * 31);
    }

    public final synchronized o0 i() {
        try {
            if (this.c == null) {
                this.c = j(d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final synchronized o0 j(List list) {
        f fVar;
        if (this.f3445i == 1) {
            return new o0(this.f3442f, this.f3443g, this.f3441e, list, this.f3444h, this.f3446j, this.f3447k);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            int i5 = 2;
            if (g0Var.f3426a == 2) {
                i5 = 1;
            }
            arrayList.add(new g0(i5, g0Var.f3427b));
        }
        f fVar2 = this.f3447k;
        f fVar3 = null;
        if (fVar2 != null) {
            fVar = new f(fVar2.f3409b, fVar2.f3408a);
        } else {
            fVar = null;
        }
        f fVar4 = this.f3446j;
        if (fVar4 != null) {
            fVar3 = new f(fVar4.f3409b, fVar4.f3408a);
        }
        return new o0(this.f3442f, this.f3443g, this.f3441e, arrayList, this.f3444h, fVar, fVar3);
    }

    public final String toString() {
        return "Query(target=" + i().toString() + ";limitType=" + o3.e0.h(this.f3445i) + ")";
    }

    public i0(a2.p pVar, String str, List list, List list2, long j5, int i5, f fVar, f fVar2) {
        this.f3442f = pVar;
        this.f3443g = str;
        this.f3438a = list2;
        this.f3441e = list;
        this.f3444h = j5;
        this.f3445i = i5;
        this.f3446j = fVar;
        this.f3447k = fVar2;
    }
}
