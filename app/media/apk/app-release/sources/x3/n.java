package x3;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract /* synthetic */ class n implements g6 {

    /* renamed from: a  reason: collision with root package name */
    public static final v3.b f3883a = new v3.b("io.grpc.internal.GrpcAttributes.securityLevel");

    /* renamed from: b  reason: collision with root package name */
    public static final v3.b f3884b = new v3.b("io.grpc.internal.GrpcAttributes.clientEagAttrs");

    public static u2 p() {
        if (x4.f4114e == null) {
            return new x4();
        }
        return new q(0);
    }

    public static Set r(String str, Map map) {
        v3.v1 valueOf;
        boolean z5;
        List c = o2.c(str, map);
        if (c == null) {
            return null;
        }
        EnumSet noneOf = EnumSet.noneOf(v3.v1.class);
        for (Object obj : c) {
            if (obj instanceof Double) {
                Double d6 = (Double) obj;
                int intValue = d6.intValue();
                boolean z6 = false;
                if (intValue == d6.doubleValue()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                t0.a.V(obj, "Status code %s is not integral", z5);
                valueOf = v3.y1.c(intValue).f3326a;
                if (valueOf.c == d6.intValue()) {
                    z6 = true;
                }
                t0.a.V(obj, "Status code %s is not valid", z6);
            } else if (obj instanceof String) {
                try {
                    valueOf = v3.v1.valueOf((String) obj);
                } catch (IllegalArgumentException e6) {
                    throw new RuntimeException("Status code " + obj + " is not valid", e6);
                }
            } else {
                throw new RuntimeException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
            }
            noneOf.add(valueOf);
        }
        return Collections.unmodifiableSet(noneOf);
    }

    public static List s(Map map) {
        String h5;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List c = o2.c("loadBalancingConfig", map);
            if (c == null) {
                c = null;
            } else {
                o2.a(c);
            }
            arrayList.addAll(c);
        }
        if (arrayList.isEmpty() && (h5 = o2.h("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(h5.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static v3.o1 v(List list, v3.z0 z0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y5 y5Var = (y5) it.next();
            String str = y5Var.f4134a;
            v3.y0 c = z0Var.c(str);
            if (c == null) {
                arrayList.add(str);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(n.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                v3.o1 I = c.I(y5Var.f4135b);
                if (I.f3243a != null) {
                    return I;
                }
                return new v3.o1(new z5(c, I.f3244b));
            }
        }
        v3.y1 y1Var = v3.y1.f3317g;
        return new v3.o1(y1Var.g("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List x(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() == 1) {
                String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
                arrayList.add(new y5(str, o2.g(str, map)));
            } else {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // x3.g6
    public void a(int i5) {
        y3.k w5 = w();
        w5.getClass();
        f4.b.c();
        w5.q(new e(w5, i5));
    }

    @Override // x3.g6
    public void c(v3.o oVar) {
        p1 q3 = q();
        m2.d0.j(oVar, "compressor");
        q3.c(oVar);
    }

    @Override // x3.g6
    public boolean e() {
        return w().e();
    }

    @Override // x3.g6
    public void flush() {
        if (q().d()) {
            return;
        }
        q().flush();
    }

    @Override // x3.g6
    public void g(InputStream inputStream) {
        m2.d0.j(inputStream, "message");
        try {
            if (!q().d()) {
                q().e(inputStream);
            }
        } finally {
            t1.b(inputStream);
        }
    }

    @Override // x3.g6
    public void l() {
        y3.k w5 = w();
        z3 z3Var = w5.f3699d;
        z3Var.c = w5;
        w5.f3697a = z3Var;
    }

    public abstract p1 q();

    public abstract boolean t(x5 x5Var);

    public abstract void u(x5 x5Var);

    public abstract y3.k w();
}
