package h1;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import m2.d0;
/* loaded from: classes.dex */
public abstract class j implements Map, Serializable {
    public transient o c;

    /* renamed from: d  reason: collision with root package name */
    public transient p f1388d;

    /* renamed from: e  reason: collision with root package name */
    public transient q f1389e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0227  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int[]] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static h1.j a(java.util.HashMap r16) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.j.a(java.util.HashMap):h1.j");
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        q qVar = this.f1389e;
        if (qVar == null) {
            r rVar = (r) this;
            q qVar2 = new q(rVar.f1408g, 1, rVar.f1409h);
            this.f1389e = qVar2;
            qVar = qVar2;
        }
        return qVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        o oVar = this.c;
        if (oVar == null) {
            r rVar = (r) this;
            o oVar2 = new o(rVar, rVar.f1408g, rVar.f1409h);
            this.c = oVar2;
            return oVar2;
        }
        return oVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i5;
        o oVar = this.c;
        if (oVar == null) {
            r rVar = (r) this;
            o oVar2 = new o(rVar, rVar.f1408g, rVar.f1409h);
            this.c = oVar2;
            oVar = oVar2;
        }
        Iterator it = oVar.iterator();
        int i6 = 0;
        while (true) {
            a aVar = (a) it;
            if (aVar.hasNext()) {
                Object next = aVar.next();
                if (next != null) {
                    i5 = next.hashCode();
                } else {
                    i5 = 0;
                }
                i6 = ~(~(i6 + i5));
            } else {
                return i6;
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((r) this).f1409h == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        p pVar = this.f1388d;
        if (pVar == null) {
            r rVar = (r) this;
            p pVar2 = new p(rVar, new q(rVar.f1408g, 0, rVar.f1409h));
            this.f1388d = pVar2;
            return pVar2;
        }
        return pVar;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i5 = ((r) this).f1409h;
        d0.i("size", i5);
        StringBuilder sb = new StringBuilder((int) Math.min(i5 * 8, 1073741824L));
        sb.append('{');
        Iterator it = ((o) entrySet()).iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z5) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z5 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        q qVar = this.f1389e;
        if (qVar == null) {
            r rVar = (r) this;
            q qVar2 = new q(rVar.f1408g, 1, rVar.f1409h);
            this.f1389e = qVar2;
            return qVar2;
        }
        return qVar;
    }
}
