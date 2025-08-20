package v3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import x3.p4;
/* loaded from: classes.dex */
public final class z0 {
    public static final Logger c;

    /* renamed from: d  reason: collision with root package name */
    public static z0 f3330d;

    /* renamed from: e  reason: collision with root package name */
    public static final List f3331e;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f3332a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f3333b = new LinkedHashMap();

    static {
        Logger logger = Logger.getLogger(z0.class.getName());
        c = logger;
        ArrayList arrayList = new ArrayList();
        try {
            boolean z5 = p4.f3973j;
            arrayList.add(p4.class);
        } catch (ClassNotFoundException e6) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e6);
        }
        try {
            arrayList.add(e4.a0.class);
        } catch (ClassNotFoundException e7) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e7);
        }
        f3331e = Collections.unmodifiableList(arrayList);
    }

    public static synchronized z0 b() {
        z0 z0Var;
        synchronized (z0.class) {
            try {
                if (f3330d == null) {
                    List<y0> N = z3.d.N(y0.class, f3331e, y0.class.getClassLoader(), new x0(1));
                    f3330d = new z0();
                    for (y0 y0Var : N) {
                        Logger logger = c;
                        logger.fine("Service loader found " + y0Var);
                        f3330d.a(y0Var);
                    }
                    f3330d.d();
                }
                z0Var = f3330d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z0Var;
    }

    public final synchronized void a(y0 y0Var) {
        m2.d0.d("isAvailable() returned false", y0Var.H());
        this.f3332a.add(y0Var);
    }

    public final synchronized y0 c(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.f3333b;
        m2.d0.j(str, "policy");
        return (y0) linkedHashMap.get(str);
    }

    public final synchronized void d() {
        try {
            this.f3333b.clear();
            Iterator it = this.f3332a.iterator();
            while (it.hasNext()) {
                y0 y0Var = (y0) it.next();
                String F = y0Var.F();
                y0 y0Var2 = (y0) this.f3333b.get(F);
                if (y0Var2 != null && y0Var2.G() >= y0Var.G()) {
                }
                this.f3333b.put(F, y0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
