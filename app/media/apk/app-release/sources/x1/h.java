package x1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class h extends q {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3428a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3429b;
    public ArrayList c;

    public h(List list, int i5) {
        this.f3428a = new ArrayList(list);
        this.f3429b = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        r2 = false;
     */
    @Override // x1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.ArrayList r1 = r4.f3428a
            java.util.Iterator r2 = r1.iterator()
        Lb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1c
            java.lang.Object r3 = r2.next()
            x1.q r3 = (x1.q) r3
            boolean r3 = r3 instanceof x1.h
            if (r3 == 0) goto Lb
            goto L24
        L1c:
            boolean r2 = r4.e()
            if (r2 == 0) goto L24
            r2 = 1
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L44
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            x1.q r2 = (x1.q) r2
            java.lang.String r2 = r2.a()
            r0.append(r2)
            goto L2b
        L3f:
            java.lang.String r0 = r0.toString()
            return r0
        L44:
            int r2 = r4.f3429b
            java.lang.String r2 = o3.e0.c(r2)
            java.lang.String r3 = "("
            java.lang.String r2 = r2.concat(r3)
            r0.append(r2)
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.h.a():java.lang.String");
    }

    @Override // x1.q
    public final List b() {
        return Collections.unmodifiableList(this.f3428a);
    }

    @Override // x1.q
    public final List c() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        this.c = new ArrayList();
        Iterator it = this.f3428a.iterator();
        while (it.hasNext()) {
            this.c.addAll(((q) it.next()).c());
        }
        return Collections.unmodifiableList(this.c);
    }

    @Override // x1.q
    public final boolean d(a2.g gVar) {
        boolean e6 = e();
        ArrayList arrayList = this.f3428a;
        if (e6) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((q) it.next()).d(gVar)) {
                    return false;
                }
            }
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((q) it2.next()).d(gVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return this.f3429b == 1;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3429b == hVar.f3429b && this.f3428a.equals(hVar.f3428a);
    }

    public final int hashCode() {
        return this.f3428a.hashCode() + ((q.c0.d(this.f3429b) + 1147) * 31);
    }

    public final String toString() {
        return a();
    }
}
