package e;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class g implements Iterable {
    public c c;

    /* renamed from: d  reason: collision with root package name */
    public c f1047d;

    /* renamed from: e  reason: collision with root package name */
    public final WeakHashMap f1048e = new WeakHashMap();

    /* renamed from: f  reason: collision with root package name */
    public int f1049f = 0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((e.e) r7).hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof e.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            e.g r7 = (e.g) r7
            int r1 = r6.f1049f
            int r3 = r7.f1049f
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            e.e r3 = (e.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            e.e r4 = (e.e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            e.e r7 = (e.e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.g.equals(java.lang.Object):boolean");
    }

    public c f(Object obj) {
        c cVar = this.c;
        while (cVar != null && !cVar.c.equals(obj)) {
            cVar = cVar.f1042e;
        }
        return cVar;
    }

    public Object g(Object obj) {
        c f6 = f(obj);
        if (f6 == null) {
            return null;
        }
        this.f1049f--;
        WeakHashMap weakHashMap = this.f1048e;
        if (!weakHashMap.isEmpty()) {
            for (f fVar : weakHashMap.keySet()) {
                fVar.a(f6);
            }
        }
        c cVar = f6.f1043f;
        c cVar2 = f6.f1042e;
        if (cVar != null) {
            cVar.f1042e = cVar2;
        } else {
            this.c = cVar2;
        }
        c cVar3 = f6.f1042e;
        if (cVar3 != null) {
            cVar3.f1043f = cVar;
        } else {
            this.f1047d = cVar;
        }
        f6.f1042e = null;
        f6.f1043f = null;
        return f6.f1041d;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i5 = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return i5;
            }
            i5 += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.c, this.f1047d, 0);
        this.f1048e.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
