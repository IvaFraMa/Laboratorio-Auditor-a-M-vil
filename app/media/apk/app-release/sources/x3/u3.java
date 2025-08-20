package x3;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class u3 {

    /* renamed from: a  reason: collision with root package name */
    public final s3 f4064a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f4065b;
    public final Map c;

    /* renamed from: d  reason: collision with root package name */
    public final n5 f4066d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f4067e;

    /* renamed from: f  reason: collision with root package name */
    public final Map f4068f;

    public u3(s3 s3Var, HashMap hashMap, HashMap hashMap2, n5 n5Var, Object obj, Map map) {
        this.f4064a = s3Var;
        this.f4065b = Collections.unmodifiableMap(new HashMap(hashMap));
        this.c = Collections.unmodifiableMap(new HashMap(hashMap2));
        this.f4066d = n5Var;
        this.f4067e = obj;
        this.f4068f = map != null ? Collections.unmodifiableMap(new HashMap(map)) : null;
    }

    public static u3 a(Map map, boolean z5, int i5, int i6, Object obj) {
        n5 n5Var;
        Map g5;
        boolean z6;
        Map g6;
        boolean z7;
        boolean z8;
        n5 n5Var2;
        if (z5) {
            if (map == null || (g6 = o2.g("retryThrottling", map)) == null) {
                n5Var2 = null;
            } else {
                float floatValue = o2.e("maxTokens", g6).floatValue();
                float floatValue2 = o2.e("tokenRatio", g6).floatValue();
                if (floatValue > 0.0f) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                m2.d0.n("maxToken should be greater than zero", z7);
                if (floatValue2 > 0.0f) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                m2.d0.n("tokenRatio should be greater than zero", z8);
                n5Var2 = new n5(floatValue, floatValue2);
            }
            n5Var = n5Var2;
        } else {
            n5Var = null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (map == null) {
            g5 = null;
        } else {
            g5 = o2.g("healthCheckConfig", map);
        }
        List<Map> c = o2.c("methodConfig", map);
        if (c == null) {
            c = null;
        } else {
            o2.a(c);
        }
        if (c == null) {
            return new u3(null, hashMap, hashMap2, n5Var, obj, g5);
        }
        s3 s3Var = null;
        for (Map map2 : c) {
            s3 s3Var2 = new s3(map2, z5, i5, i6);
            List<Map> c6 = o2.c("name", map2);
            if (c6 == null) {
                c6 = null;
            } else {
                o2.a(c6);
            }
            if (c6 != null && !c6.isEmpty()) {
                for (Map map3 : c6) {
                    String h5 = o2.h("service", map3);
                    String h6 = o2.h("method", map3);
                    if (x4.x.s(h5)) {
                        m2.d0.c(h6, "missing service name for method %s", x4.x.s(h6));
                        if (s3Var == null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        m2.d0.c(map, "Duplicate default method config in service config %s", z6);
                        s3Var = s3Var2;
                    } else if (x4.x.s(h6)) {
                        m2.d0.c(h5, "Duplicate service %s", !hashMap2.containsKey(h5));
                        hashMap2.put(h5, s3Var2);
                    } else {
                        String a6 = v3.n1.a(h5, h6);
                        m2.d0.c(a6, "Duplicate method name %s", !hashMap.containsKey(a6));
                        hashMap.put(a6, s3Var2);
                    }
                }
            }
        }
        return new u3(s3Var, hashMap, hashMap2, n5Var, obj, g5);
    }

    public final t3 b() {
        if (this.c.isEmpty() && this.f4065b.isEmpty() && this.f4064a == null) {
            return null;
        }
        return new t3(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u3.class != obj.getClass()) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return x4.x.n(this.f4064a, u3Var.f4064a) && x4.x.n(this.f4065b, u3Var.f4065b) && x4.x.n(this.c, u3Var.c) && x4.x.n(this.f4066d, u3Var.f4066d) && x4.x.n(this.f4067e, u3Var.f4067e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4064a, this.f4065b, this.c, this.f4066d, this.f4067e});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f4064a, "defaultMethodConfig");
        C.b(this.f4065b, "serviceMethodMap");
        C.b(this.c, "serviceMap");
        C.b(this.f4066d, "retryThrottling");
        C.b(this.f4067e, "loadBalancingConfig");
        return C.toString();
    }
}
