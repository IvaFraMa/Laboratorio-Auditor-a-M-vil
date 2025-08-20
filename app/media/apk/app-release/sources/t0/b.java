package t0;

import android.content.Context;
import o.a0;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    public static final b f2916b;

    /* renamed from: a  reason: collision with root package name */
    public a0 f2917a;

    /* JADX WARN: Type inference failed for: r0v0, types: [t0.b, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f2917a = null;
        f2916b = obj;
    }

    public static a0 a(Context context) {
        a0 a0Var;
        b bVar = f2916b;
        synchronized (bVar) {
            try {
                if (bVar.f2917a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f2917a = new a0(2, context);
                }
                a0Var = bVar.f2917a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a0Var;
    }
}
