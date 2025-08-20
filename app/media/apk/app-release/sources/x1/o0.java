package x1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: a  reason: collision with root package name */
    public String f3495a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3496b;
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public final a2.p f3497d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3498e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3499f;

    /* renamed from: g  reason: collision with root package name */
    public final f f3500g;

    /* renamed from: h  reason: collision with root package name */
    public final f f3501h;

    public o0(a2.p pVar, String str, List list, List list2, long j5, f fVar, f fVar2) {
        this.f3497d = pVar;
        this.f3498e = str;
        this.f3496b = list2;
        this.c = list;
        this.f3499f = j5;
        this.f3500g = fVar;
        this.f3501h = fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair a(a2.d r10, x1.f r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.o0.a(a2.d, x1.f):android.util.Pair");
    }

    public final String b() {
        String str;
        String str2;
        String str3 = this.f3495a;
        if (str3 != null) {
            return str3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3497d.c());
        String str4 = this.f3498e;
        if (str4 != null) {
            sb.append("|cg:");
            sb.append(str4);
        }
        sb.append("|f:");
        for (q qVar : this.c) {
            sb.append(qVar.a());
        }
        sb.append("|ob:");
        for (g0 g0Var : this.f3496b) {
            sb.append(g0Var.f3427b.c());
            if (q.c0.b(g0Var.f3426a, 1)) {
                str2 = "asc";
            } else {
                str2 = "desc";
            }
            sb.append(str2);
        }
        if (e()) {
            sb.append("|l:");
            sb.append(this.f3499f);
        }
        String str5 = "a:";
        f fVar = this.f3500g;
        if (fVar != null) {
            sb.append("|lb:");
            if (!fVar.f3408a) {
                str = "a:";
            } else {
                str = "b:";
            }
            sb.append(str);
            sb.append(fVar.b());
        }
        f fVar2 = this.f3501h;
        if (fVar2 != null) {
            sb.append("|ub:");
            if (!fVar2.f3408a) {
                str5 = "b:";
            }
            sb.append(str5);
            sb.append(fVar2.b());
        }
        String sb2 = sb.toString();
        this.f3495a = sb2;
        return sb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final Pair c(a2.d dVar, f fVar) {
        h2 h2Var = a2.r.f56e;
        a2.m mVar = dVar.c;
        Iterator it = d(mVar).iterator();
        boolean z5 = true;
        while (true) {
            int i5 = 0;
            if (it.hasNext()) {
                p pVar = (p) it.next();
                h2 h2Var2 = a2.r.f56e;
                int ordinal = pVar.f3502a.ordinal();
                h2 h2Var3 = pVar.f3503b;
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal != 4 && ordinal != 5) {
                                if (ordinal != 8) {
                                }
                            } else {
                                switch (q.c0.d(h2Var3.R())) {
                                    case 0:
                                        h2Var2 = a2.r.f59h;
                                        break;
                                    case 1:
                                        h2Var2 = a2.r.f60i;
                                        break;
                                    case 2:
                                    case 3:
                                        h2Var2 = a2.r.f61j;
                                        break;
                                    case 4:
                                        h2Var2 = a2.r.f62k;
                                        break;
                                    case 5:
                                        h2Var2 = a2.r.f63l;
                                        break;
                                    case 6:
                                        h2Var2 = a2.r.f64m;
                                        break;
                                    case 7:
                                        h2Var2 = a2.r.f65n;
                                        break;
                                    case 8:
                                        h2Var2 = a2.r.f66o;
                                        break;
                                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                        h2Var2 = a2.r.f58g;
                                        break;
                                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                        if (a2.r.j(h2Var3)) {
                                            h2Var2 = a2.r.p;
                                            break;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Unknown value type: ".concat(a2.l.B(h2Var3.R())));
                                }
                            }
                        }
                        i5 = 1;
                    }
                    h2Var2 = h2Var3;
                    i5 = 1;
                } else {
                    h2Var2 = h2Var3;
                }
                int b6 = a2.r.b(h2Var, h2Var2);
                if (b6 != 0) {
                    if (b6 > 0) {
                        z5 = i5;
                        h2Var = h2Var2;
                    }
                } else if (z5 && i5 == 0) {
                    z5 = i5;
                    h2Var = h2Var2;
                }
            } else {
                if (fVar != null) {
                    while (true) {
                        List list = this.f3496b;
                        if (i5 < list.size()) {
                            if (((g0) list.get(i5)).f3427b.equals(mVar)) {
                                h2 h2Var4 = (h2) fVar.f3409b.get(i5);
                                int b7 = a2.r.b(h2Var, h2Var4);
                                boolean z6 = fVar.f3408a;
                                if (b7 == 0 ? !(!z5 || z6) : b7 > 0) {
                                    h2Var = h2Var4;
                                    z5 = z6;
                                }
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                return new Pair(h2Var, Boolean.valueOf(z5));
            }
        }
    }

    public final ArrayList d(a2.m mVar) {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.c) {
            if (qVar instanceof p) {
                p pVar = (p) qVar;
                if (pVar.c.equals(mVar)) {
                    arrayList.add(pVar);
                }
            }
        }
        return arrayList;
    }

    public final boolean e() {
        return this.f3499f != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        o0 o0Var = (o0) obj;
        String str = o0Var.f3498e;
        String str2 = this.f3498e;
        if (str2 == null ? str == null : str2.equals(str)) {
            if (this.f3499f == o0Var.f3499f && this.f3496b.equals(o0Var.f3496b) && this.c.equals(o0Var.c) && this.f3497d.equals(o0Var.f3497d)) {
                f fVar = o0Var.f3500g;
                f fVar2 = this.f3500g;
                if (fVar2 == null ? fVar == null : fVar2.equals(fVar)) {
                    f fVar3 = o0Var.f3501h;
                    f fVar4 = this.f3501h;
                    return fVar4 != null ? fVar4.equals(fVar3) : fVar3 == null;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        return a2.i.e(this.f3497d) && this.f3498e == null && this.c.isEmpty();
    }

    public final int hashCode() {
        int hashCode = this.f3496b.hashCode() * 31;
        String str = this.f3498e;
        int hashCode2 = str != null ? str.hashCode() : 0;
        int hashCode3 = this.c.hashCode();
        int hashCode4 = this.f3497d.hashCode();
        long j5 = this.f3499f;
        int i5 = (((hashCode4 + ((hashCode3 + ((hashCode + hashCode2) * 31)) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        f fVar = this.f3500g;
        int hashCode5 = (i5 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        f fVar2 = this.f3501h;
        return hashCode5 + (fVar2 != null ? fVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(");
        sb.append(this.f3497d.c());
        String str = this.f3498e;
        if (str != null) {
            sb.append(" collectionGroup=");
            sb.append(str);
        }
        List list = this.c;
        if (!list.isEmpty()) {
            sb.append(" where ");
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (i5 > 0) {
                    sb.append(" and ");
                }
                sb.append(list.get(i5));
            }
        }
        List list2 = this.f3496b;
        if (!list2.isEmpty()) {
            sb.append(" order by ");
            for (int i6 = 0; i6 < list2.size(); i6++) {
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(list2.get(i6));
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
