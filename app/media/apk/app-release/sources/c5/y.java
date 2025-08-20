package c5;
/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f566a = 0;

    static {
        Object t5;
        Object t6;
        Exception exc = new Exception();
        String simpleName = t0.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            t5 = k4.a.class.getCanonicalName();
        } catch (Throwable th) {
            t5 = t0.a.t(th);
        }
        if (g4.e.a(t5) != null) {
            t5 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) t5;
        try {
            t6 = y.class.getCanonicalName();
        } catch (Throwable th2) {
            t6 = t0.a.t(th2);
        }
        if (g4.e.a(t6) != null) {
            t6 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) t6;
    }
}
