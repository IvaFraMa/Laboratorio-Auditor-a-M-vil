package u1;

import android.app.Activity;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import m2.g2;
import m2.h2;
/* loaded from: classes.dex */
public class d1 {

    /* renamed from: a  reason: collision with root package name */
    public final x1.i0 f3008a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3009b;

    public d1(x1.i0 i0Var, FirebaseFirestore firebaseFirestore) {
        i0Var.getClass();
        this.f3008a = i0Var;
        firebaseFirestore.getClass();
        this.f3009b = firebaseFirestore;
    }

    public static void i(Object obj, x1.o oVar) {
        if ((obj instanceof List) && ((List) obj).size() != 0) {
            return;
        }
        throw new IllegalArgumentException(a2.l.o(new StringBuilder("Invalid Query. A non-empty array is required for '"), oVar.c, "' filters."));
    }

    public final r0 a(Executor executor, x1.l lVar, Activity activity, r rVar) {
        x1.i0 i0Var = this.f3008a;
        if (q.c0.b(i0Var.f3445i, 2) && i0Var.f3438a.isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        }
        return (r0) this.f3009b.f643k.F(new l(this, lVar, new x1.e(executor, new k(this, 1, rVar)), activity, 1));
    }

    public final x1.f b(String str, boolean z5, Object[] objArr) {
        h2 q3;
        boolean z6;
        x1.i0 i0Var = this.f3008a;
        List list = i0Var.f3438a;
        if (objArr.length <= list.size()) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < objArr.length; i5++) {
                Object obj = objArr[i5];
                boolean equals = ((x1.g0) list.get(i5)).f3427b.equals(a2.m.f43d);
                FirebaseFirestore firebaseFirestore = this.f3009b;
                if (equals) {
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        if (i0Var.f3443g != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6 && str2.contains("/")) {
                            throw new IllegalArgumentException("Invalid query. When querying a collection and ordering by FieldPath.documentId(), the value passed to " + str + "() must be a plain document ID, but '" + str2 + "' contains a slash.");
                        }
                        a2.p pVar = (a2.p) i0Var.f3442f.a(a2.p.l(str2));
                        if (a2.i.e(pVar)) {
                            q3 = a2.r.k(firebaseFirestore.c, new a2.i(pVar));
                        } else {
                            throw new IllegalArgumentException("Invalid query. When querying a collection group and ordering by FieldPath.documentId(), the value passed to " + str + "() must result in a valid document path, but '" + pVar + "' is not because it contains an odd number of segments.");
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid query. Expected a string for document ID in " + str + "(), but got " + obj + ".");
                    }
                } else {
                    q3 = firebaseFirestore.f640h.q(obj, false);
                }
                arrayList.add(q3);
            }
            return new x1.f(arrayList, z5);
        }
        throw new IllegalArgumentException(a2.l.n("Too many arguments provided to ", str, "(). The number of arguments must be less than or equal to the number of orderBy() clauses."));
    }

    public final f1.h c(int i5) {
        x1.i0 i0Var = this.f3008a;
        if (q.c0.b(i0Var.f3445i, 2) && i0Var.f3438a.isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        }
        if (i5 == 3) {
            return ((f1.h) this.f3009b.f643k.F(new p1.a(2, this))).f(e2.m.f1089b, new p1.a(2, this));
        }
        f1.i iVar = new f1.i();
        f1.i iVar2 = new f1.i();
        x1.l lVar = new x1.l();
        lVar.f3461a = true;
        lVar.f3462b = true;
        lVar.c = true;
        iVar2.b(a(e2.m.f1089b, lVar, null, new n(iVar, iVar2, i5, 1)));
        return iVar.f1234a;
    }

    public final d1 d(long j5) {
        if (j5 > 0) {
            return new d1(this.f3008a.f(j5), this.f3009b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limit (" + j5 + ") is invalid. Limit must be positive.");
    }

    public final d1 e(long j5) {
        if (j5 > 0) {
            x1.i0 i0Var = this.f3008a;
            return new d1(new x1.i0(i0Var.f3442f, i0Var.f3443g, i0Var.f3441e, i0Var.f3438a, j5, 2, i0Var.f3446j, i0Var.f3447k), this.f3009b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limitToLast (" + j5 + ") is invalid. Limit must be positive.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d1) {
            d1 d1Var = (d1) obj;
            return this.f3008a.equals(d1Var.f3008a) && this.f3009b.equals(d1Var.f3009b);
        }
        return false;
    }

    public final d1 f(t tVar, int i5) {
        int i6;
        if (tVar != null) {
            o3.e0.d(i5, "Provided direction must not be null.");
            x1.i0 i0Var = this.f3008a;
            if (i0Var.f3446j == null) {
                if (i0Var.f3447k == null) {
                    if (i5 == 1) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    x1.g0 g0Var = new x1.g0(i6, tVar.f3089a);
                    z3.d.x("No ordering is allowed for document query", !i0Var.e(), new Object[0]);
                    ArrayList arrayList = new ArrayList(i0Var.f3438a);
                    arrayList.add(g0Var);
                    return new d1(new x1.i0(i0Var.f3442f, i0Var.f3443g, i0Var.f3441e, arrayList, i0Var.f3444h, i0Var.f3445i, i0Var.f3446j, i0Var.f3447k), this.f3009b);
                }
                throw new IllegalArgumentException("Invalid query. You must not call Query.endAt() or Query.endBefore() before calling Query.orderBy().");
            }
            throw new IllegalArgumentException("Invalid query. You must not call Query.startAt() or Query.startAfter() before calling Query.orderBy().");
        }
        throw new NullPointerException("Provided field path must not be null.");
    }

    public final h2 g(Object obj) {
        String name;
        boolean z5 = obj instanceof String;
        FirebaseFirestore firebaseFirestore = this.f3009b;
        if (z5) {
            String str = (String) obj;
            if (!str.isEmpty()) {
                x1.i0 i0Var = this.f3008a;
                if (i0Var.f3443g != null || !str.contains("/")) {
                    a2.p pVar = (a2.p) i0Var.f3442f.a(a2.p.l(str));
                    if (a2.i.e(pVar)) {
                        return a2.r.k(firebaseFirestore.c, new a2.i(pVar));
                    }
                    throw new IllegalArgumentException("Invalid query. When querying a collection group by FieldPath.documentId(), the value provided must result in a valid document path, but '" + pVar + "' is not because it has an odd number of segments (" + pVar.c.size() + ").");
                }
                throw new IllegalArgumentException(a2.l.n("Invalid query. When querying a collection by FieldPath.documentId() you must provide a plain document ID, but '", str, "' contains a '/' character."));
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid document ID, but it was an empty string.");
        } else if (obj instanceof o) {
            return a2.r.k(firebaseFirestore.c, ((o) obj).f3075a);
        } else {
            o.c cVar = e2.s.f1098a;
            if (obj == null) {
                name = "null";
            } else {
                name = obj.getClass().getName();
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid String or DocumentReference, but it was of type: ".concat(name));
        }
    }

    public final x1.q h(c0 c0Var) {
        boolean z5;
        h2 q3;
        boolean z6 = c0Var instanceof b0;
        boolean z7 = true;
        if (!z6 && !(c0Var instanceof a0)) {
            z5 = false;
        } else {
            z5 = true;
        }
        z3.d.x("Parsing is only supported for Filter.UnaryFilter and Filter.CompositeFilter.", z5, new Object[0]);
        if (z6) {
            b0 b0Var = (b0) c0Var;
            t tVar = b0Var.f3002a;
            z3.d.j(tVar, "Provided field path must not be null.");
            x1.o oVar = b0Var.f3003b;
            z3.d.j(oVar, "Provided op must not be null.");
            a2.m mVar = a2.m.f43d;
            a2.m mVar2 = tVar.f3089a;
            boolean equals = mVar2.equals(mVar);
            x1.o oVar2 = x1.o.f3492l;
            x1.o oVar3 = x1.o.f3491k;
            x1.o oVar4 = x1.o.f3493m;
            Object obj = b0Var.c;
            if (equals) {
                if (oVar != x1.o.f3490j && oVar != oVar3) {
                    if (oVar != oVar2 && oVar != oVar4) {
                        q3 = g(obj);
                    } else {
                        i(obj, oVar);
                        m2.d B = m2.e.B();
                        for (Object obj2 : (List) obj) {
                            h2 g5 = g(obj2);
                            B.d();
                            m2.e.v((m2.e) B.f671d, g5);
                        }
                        g2 S = h2.S();
                        S.f(B);
                        q3 = (h2) S.b();
                    }
                } else {
                    throw new IllegalArgumentException(a2.l.o(new StringBuilder("Invalid query. You can't perform '"), oVar.c, "' queries on FieldPath.documentId()."));
                }
            } else {
                if (oVar == oVar2 || oVar == oVar4 || oVar == oVar3) {
                    i(obj, oVar);
                }
                o.a0 a0Var = this.f3009b.f640h;
                if (oVar != oVar2 && oVar != oVar4) {
                    z7 = false;
                }
                q3 = a0Var.q(obj, z7);
            }
            return x1.p.e(mVar2, oVar, q3);
        }
        a0 a0Var2 = (a0) c0Var;
        ArrayList arrayList = new ArrayList();
        for (c0 c0Var2 : a0Var2.f2999a) {
            x1.q h5 = h(c0Var2);
            if (!h5.b().isEmpty()) {
                arrayList.add(h5);
            }
        }
        if (arrayList.size() == 1) {
            return (x1.q) arrayList.get(0);
        }
        return new x1.h(arrayList, a0Var2.f3000b);
    }

    public final int hashCode() {
        return this.f3009b.hashCode() + (this.f3008a.hashCode() * 31);
    }

    public final d1 j(c0 c0Var) {
        List asList;
        x1.o oVar;
        x1.q h5 = h(c0Var);
        if (h5.b().isEmpty()) {
            return this;
        }
        x1.i0 i0Var = this.f3008a;
        x1.i0 i0Var2 = i0Var;
        for (x1.p pVar : h5.c()) {
            x1.o oVar2 = pVar.f3502a;
            List list = i0Var2.f3441e;
            int ordinal = oVar2.ordinal();
            x1.o oVar3 = x1.o.f3487g;
            x1.o oVar4 = x1.o.f3493m;
            if (ordinal != 3) {
                if (ordinal != 7 && ordinal != 8) {
                    if (ordinal != 9) {
                        asList = new ArrayList();
                    } else {
                        asList = Arrays.asList(x1.o.f3491k, x1.o.f3492l, oVar4, oVar3);
                    }
                } else {
                    asList = Arrays.asList(oVar4);
                }
            } else {
                asList = Arrays.asList(oVar3, oVar4);
            }
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    for (x1.p pVar2 : ((x1.q) it.next()).c()) {
                        if (asList.contains(pVar2.f3502a)) {
                            oVar = pVar2.f3502a;
                            break;
                        }
                    }
                } else {
                    oVar = null;
                    break;
                }
            }
            if (oVar != null) {
                String str = oVar2.c;
                if (oVar == oVar2) {
                    throw new IllegalArgumentException(a2.l.n("Invalid Query. You cannot use more than one '", str, "' filter."));
                }
                StringBuilder sb = new StringBuilder("Invalid Query. You cannot use '");
                sb.append(str);
                sb.append("' filters with '");
                throw new IllegalArgumentException(a2.l.o(sb, oVar.c, "' filters."));
            }
            i0Var2 = i0Var2.b(pVar);
        }
        return new d1(i0Var.b(h5), this.f3009b);
    }
}
