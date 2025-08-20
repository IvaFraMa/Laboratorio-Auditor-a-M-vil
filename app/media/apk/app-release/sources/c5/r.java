package c5;

import java.util.Iterator;
import java.util.List;
import x4.z0;
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final z0 f559a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [v4.a] */
    static {
        String str;
        Object next;
        int i5 = z.f567a;
        z0 z0Var = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        Iterator t5 = a2.l.t();
        h4.i.g(t5, "<this>");
        v4.d dVar = new v4.d(t5);
        if (!(dVar instanceof v4.a)) {
            dVar = new v4.a(dVar);
        }
        List b02 = v4.c.b0(dVar);
        Iterator it = b02.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int a6 = ((q) next).a();
                do {
                    Object next2 = it.next();
                    int a7 = ((q) next2).a();
                    if (a6 < a7) {
                        next = next2;
                        a6 = a7;
                    }
                } while (it.hasNext());
            }
        }
        q qVar = (q) next;
        if (qVar != null) {
            try {
                z0Var = qVar.c(b02);
            } catch (Throwable unused2) {
                qVar.b();
            }
            if (z0Var != null) {
                f559a = z0Var;
                return;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
