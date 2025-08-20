package v3;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3304a = Logger.getLogger(x.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final x f3305b = new Object();

    public static x b() {
        ((e2) v.f3281a).getClass();
        x xVar = (x) e2.f3188b.get();
        x xVar2 = f3305b;
        if (xVar == null) {
            xVar = xVar2;
        }
        if (xVar == null) {
            return xVar2;
        }
        return xVar;
    }

    public final x a() {
        ((e2) v.f3281a).getClass();
        ThreadLocal threadLocal = e2.f3188b;
        x xVar = (x) threadLocal.get();
        x xVar2 = f3305b;
        if (xVar == null) {
            xVar = xVar2;
        }
        threadLocal.set(this);
        if (xVar == null) {
            return xVar2;
        }
        return xVar;
    }

    public final void c(x xVar) {
        if (xVar != null) {
            ((e2) v.f3281a).getClass();
            ThreadLocal threadLocal = e2.f3188b;
            x xVar2 = (x) threadLocal.get();
            x xVar3 = f3305b;
            if (xVar2 == null) {
                xVar2 = xVar3;
            }
            if (xVar2 != this) {
                e2.f3187a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
            }
            if (xVar == xVar3) {
                xVar = null;
            }
            threadLocal.set(xVar);
            return;
        }
        throw new NullPointerException("toAttach");
    }
}
