package v3;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    public static final c f3155b = new c(new IdentityHashMap());

    /* renamed from: a  reason: collision with root package name */
    public final IdentityHashMap f3156a;

    public c(IdentityHashMap identityHashMap) {
        this.f3156a = identityHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r6 == 0) goto L54
            java.lang.Class r2 = r6.getClass()
            java.lang.Class<v3.c> r3 = v3.c.class
            if (r3 == r2) goto L10
            goto L54
        L10:
            v3.c r6 = (v3.c) r6
            java.util.IdentityHashMap r2 = r5.f3156a
            int r3 = r2.size()
            java.util.IdentityHashMap r6 = r6.f3156a
            int r4 = r6.size()
            if (r3 == r4) goto L21
            return r1
        L21:
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L53
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            boolean r4 = r6.containsKey(r4)
            if (r4 != 0) goto L40
            return r1
        L40:
            java.lang.Object r4 = r3.getValue()
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r6.get(r3)
            boolean r3 = x4.x.n(r4, r3)
            if (r3 != 0) goto L29
            return r1
        L53:
            return r0
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i5 = 0;
        for (Map.Entry entry : this.f3156a.entrySet()) {
            i5 += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return i5;
    }

    public final String toString() {
        return this.f3156a.toString();
    }
}
