package x4;
/* loaded from: classes.dex */
public abstract class g1 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f4187a = new ThreadLocal();

    public static h0 a() {
        ThreadLocal threadLocal = f4187a;
        h0 h0Var = (h0) threadLocal.get();
        if (h0Var == null) {
            c cVar = new c(Thread.currentThread());
            threadLocal.set(cVar);
            return cVar;
        }
        return h0Var;
    }
}
