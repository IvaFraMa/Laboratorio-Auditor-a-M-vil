package x1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3538a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3539b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3540d;

    /* renamed from: e  reason: collision with root package name */
    public Object f3541e;

    /* renamed from: f  reason: collision with root package name */
    public Object f3542f;

    /* renamed from: g  reason: collision with root package name */
    public Object f3543g;

    public u0(String str, String str2, String str3, String str4, String str5, String str6, boolean z5) {
        this.f3539b = str == null ? "libapp.so" : str;
        this.c = str2 == null ? "vm_snapshot_data" : str2;
        this.f3540d = str3 == null ? "isolate_snapshot_data" : str3;
        this.f3541e = str4 == null ? "flutter_assets" : str4;
        this.f3543g = str6;
        this.f3542f = str5 == null ? "" : str5;
        this.f3538a = z5;
    }

    public static int b(k kVar) {
        int ordinal = kVar.f3457a.ordinal();
        if (ordinal != 0) {
            int i5 = 1;
            if (ordinal != 1) {
                i5 = 2;
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return 2;
                    }
                    throw new IllegalArgumentException("Unknown change type: " + kVar.f3457a);
                }
            }
            return i5;
        }
        return 0;
    }

    public final f.e a(i iVar, d2.e0 e0Var, boolean z5) {
        List list;
        a2.g gVar;
        v0 v0Var;
        boolean z6;
        boolean z7;
        boolean z8;
        w0 w0Var;
        z3.d.x("Cannot apply changes that need a refill", !iVar.f3433b, new Object[0]);
        a2.k kVar = (a2.k) this.f3540d;
        this.f3540d = (a2.k) iVar.c;
        r1.g gVar2 = (r1.g) iVar.f3435e;
        this.f3543g = gVar2;
        o.k kVar2 = (o.k) iVar.f3434d;
        kVar2.getClass();
        ArrayList arrayList = new ArrayList(((TreeMap) kVar2.f2173b).values());
        Collections.sort(arrayList, new a2.j(2, this));
        if (e0Var != null) {
            Iterator it = e0Var.c.iterator();
            while (true) {
                r1.f fVar = (r1.f) it;
                if (!fVar.hasNext()) {
                    break;
                }
                this.f3541e = ((r1.g) this.f3541e).f((a2.i) fVar.next());
            }
            Iterator it2 = e0Var.f908d.iterator();
            while (true) {
                r1.f fVar2 = (r1.f) it2;
                if (!fVar2.hasNext()) {
                    break;
                }
                a2.i iVar2 = (a2.i) fVar2.next();
                z3.d.x("Modified document %s not found in view.", ((r1.g) this.f3541e).c.f(iVar2), iVar2);
            }
            Iterator it3 = e0Var.f909e.iterator();
            while (true) {
                r1.f fVar3 = (r1.f) it3;
                if (!fVar3.hasNext()) {
                    break;
                }
                this.f3541e = ((r1.g) this.f3541e).h((a2.i) fVar3.next());
            }
            this.f3538a = e0Var.f907b;
        }
        if (z5) {
            list = Collections.emptyList();
        } else if (!this.f3538a) {
            list = Collections.emptyList();
        } else {
            r1.g gVar3 = (r1.g) this.f3542f;
            this.f3542f = a2.i.f39e;
            Iterator it4 = ((a2.k) this.f3540d).f42d.iterator();
            while (true) {
                r1.f fVar4 = (r1.f) it4;
                if (!fVar4.hasNext()) {
                    break;
                }
                a2.n nVar = (a2.n) ((a2.g) fVar4.next());
                a2.i iVar3 = nVar.f45b;
                if (!((r1.g) this.f3541e).c.f(iVar3) && (gVar = (a2.g) ((a2.k) this.f3540d).c.g(iVar3)) != null && !((a2.n) gVar).c()) {
                    this.f3542f = ((r1.g) this.f3542f).f(nVar.f45b);
                }
            }
            ArrayList arrayList2 = new ArrayList(((r1.g) this.f3542f).c.size() + gVar3.c.size());
            Iterator it5 = gVar3.iterator();
            while (true) {
                r1.f fVar5 = (r1.f) it5;
                if (!fVar5.hasNext()) {
                    break;
                }
                a2.i iVar4 = (a2.i) fVar5.next();
                if (!((r1.g) this.f3542f).c.f(iVar4)) {
                    arrayList2.add(new e0(d0.f3402d, iVar4));
                }
            }
            Iterator it6 = ((r1.g) this.f3542f).iterator();
            while (true) {
                r1.f fVar6 = (r1.f) it6;
                if (!fVar6.hasNext()) {
                    break;
                }
                a2.i iVar5 = (a2.i) fVar6.next();
                if (!gVar3.c.f(iVar5)) {
                    arrayList2.add(new e0(d0.c, iVar5));
                }
            }
            list = arrayList2;
        }
        int size = ((r1.g) this.f3542f).c.size();
        v0 v0Var2 = v0.f3546d;
        if (size == 0 && this.f3538a && !z5) {
            v0Var = v0.f3547e;
        } else {
            v0Var = v0Var2;
        }
        if (v0Var != ((v0) this.c)) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.c = v0Var;
        if (arrayList.size() == 0 && !z6) {
            w0Var = null;
        } else {
            if (v0Var == v0Var2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (e0Var == null || e0Var.f906a.isEmpty()) {
                z8 = false;
            } else {
                z8 = true;
            }
            w0Var = new w0((i0) this.f3539b, (a2.k) iVar.c, kVar, arrayList, z7, gVar2, z6, false, z8);
        }
        return new f.e(w0Var, 13, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
        if (q.c0.b(r15.f49g, 2) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0113, code lost:
        if (r11.c() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012b, code lost:
        if (r5.a().compare(r10, r6) > 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0137, code lost:
        if (r5.a().compare(r10, r9) < 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
        if (r9 == null) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final x1.i c(r1.d r20, x1.i r21) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.u0.c(r1.d, x1.i):x1.i");
    }

    public u0(i0 i0Var, r1.g gVar) {
        this.f3539b = i0Var;
        this.c = v0.c;
        this.f3540d = new a2.k(a2.h.f37a, new r1.g(Collections.emptyList(), new a2.j(0, i0Var.a())));
        this.f3541e = gVar;
        r1.g gVar2 = a2.i.f39e;
        this.f3542f = gVar2;
        this.f3543g = gVar2;
    }
}
