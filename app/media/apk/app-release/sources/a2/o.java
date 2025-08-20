package a2;

import com.google.protobuf.e0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import m2.g2;
import m2.h2;
import m2.i0;
import m2.k0;
/* loaded from: classes.dex */
public final class o implements Cloneable {
    public h2 c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f50d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o() {
        /*
            r2 = this;
            m2.g2 r0 = m2.h2.S()
            m2.k0 r1 = m2.k0.w()
            r0.j(r1)
            com.google.protobuf.g0 r0 = r0.b()
            m2.h2 r0 = (m2.h2) r0
            r2.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.o.<init>():void");
    }

    public static b2.f c(k0 k0Var) {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : k0Var.y().entrySet()) {
            e eVar = new e(Collections.singletonList((String) entry.getKey()));
            h2 h2Var = (h2) entry.getValue();
            h2 h2Var2 = r.f53a;
            if (h2Var != null && h2Var.R() == 11) {
                Set<m> set = c(((h2) entry.getValue()).N()).f406a;
                if (!set.isEmpty()) {
                    for (m mVar : set) {
                        hashSet.add((m) eVar.a(mVar));
                    }
                }
            }
            hashSet.add(eVar);
        }
        return new b2.f(hashSet);
    }

    public static h2 d(m mVar, h2 h2Var) {
        if (mVar.h()) {
            return h2Var;
        }
        int i5 = 0;
        while (true) {
            int size = mVar.c.size() - 1;
            k0 N = h2Var.N();
            if (i5 < size) {
                h2Var = N.z(mVar.g(i5));
                h2 h2Var2 = r.f53a;
                if (h2Var != null && h2Var.R() == 11) {
                    i5++;
                } else {
                    return null;
                }
            } else {
                return N.z(mVar.f());
            }
        }
    }

    public static o e(Map map) {
        g2 S = h2.S();
        i0 B = k0.B();
        B.d();
        k0.v((k0) B.f671d).putAll(map);
        S.i(B);
        return new o((h2) S.b());
    }

    public final k0 a(m mVar, Map map) {
        i0 B;
        boolean z5;
        h2 d6 = d(mVar, this.c);
        h2 h2Var = r.f53a;
        if (d6 != null && d6.R() == 11) {
            k0 N = d6.N();
            e0 e0Var = (e0) N.j(5);
            if (!e0Var.c.equals(N)) {
                e0Var.d();
                e0.e(e0Var.f671d, N);
            }
            B = (i0) e0Var;
        } else {
            B = k0.B();
        }
        boolean z6 = false;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                k0 a6 = a((m) mVar.b(str), (Map) value);
                if (a6 != null) {
                    g2 S = h2.S();
                    S.j(a6);
                    B.f((h2) S.b(), str);
                    z6 = true;
                }
            } else {
                if (value instanceof h2) {
                    B.f((h2) value, str);
                } else {
                    B.getClass();
                    str.getClass();
                    if (((k0) B.f671d).y().containsKey(str)) {
                        if (value == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z3.d.x("Expected entry to be a Map, a Value or null", z5, new Object[0]);
                        B.d();
                        k0.v((k0) B.f671d).remove(str);
                    }
                }
                z6 = true;
            }
        }
        if (z6) {
            return (k0) B.b();
        }
        return null;
    }

    public final h2 b() {
        synchronized (this.f50d) {
            try {
                k0 a6 = a(m.f44e, this.f50d);
                if (a6 != null) {
                    g2 S = h2.S();
                    S.j(a6);
                    this.c = (h2) S.b();
                    this.f50d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.c;
    }

    public final Object clone() {
        return new o(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return r.e(b(), ((o) obj).b());
        }
        return false;
    }

    public final h2 f(m mVar) {
        return d(mVar, b());
    }

    public final void g(m mVar, h2 h2Var) {
        z3.d.x("Cannot set field for empty path on ObjectValue", !mVar.h(), new Object[0]);
        i(mVar, h2Var);
    }

    public final void h(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            m mVar = (m) entry.getKey();
            if (entry.getValue() == null) {
                z3.d.x("Cannot delete field for empty path on ObjectValue", !mVar.h(), new Object[0]);
                i(mVar, null);
            } else {
                g(mVar, (h2) entry.getValue());
            }
        }
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final void i(m mVar, h2 h2Var) {
        Map hashMap;
        Map map = this.f50d;
        for (int i5 = 0; i5 < mVar.c.size() - 1; i5++) {
            String g5 = mVar.g(i5);
            Object obj = map.get(g5);
            if (obj instanceof Map) {
                hashMap = (Map) obj;
            } else {
                if (obj instanceof h2) {
                    h2 h2Var2 = (h2) obj;
                    if (h2Var2.R() == 11) {
                        HashMap hashMap2 = new HashMap(h2Var2.N().y());
                        map.put(g5, hashMap2);
                        map = hashMap2;
                    }
                }
                hashMap = new HashMap();
                map.put(g5, hashMap);
            }
            map = hashMap;
        }
        map.put(mVar.f(), h2Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObjectValue{internalValue=");
        h2 b6 = b();
        h2 h2Var = r.f53a;
        StringBuilder sb2 = new StringBuilder();
        r.a(sb2, b6);
        sb.append(sb2.toString());
        sb.append('}');
        return sb.toString();
    }

    public o(h2 h2Var) {
        this.f50d = new HashMap();
        z3.d.x("ObjectValues should be backed by a MapValue", h2Var.R() == 11, new Object[0]);
        z3.d.x("ServerTimestamps should not be used as an ObjectValue", !t0.a.I(h2Var), new Object[0]);
        this.c = h2Var;
    }
}
