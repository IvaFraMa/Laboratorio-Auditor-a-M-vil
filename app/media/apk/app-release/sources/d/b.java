package d;

import x4.x;
/* loaded from: classes.dex */
public final class b extends x {

    /* renamed from: b  reason: collision with root package name */
    public static volatile b f830b;

    /* renamed from: a  reason: collision with root package name */
    public final d f831a = new d();

    public static b W() {
        if (f830b != null) {
            return f830b;
        }
        synchronized (b.class) {
            try {
                if (f830b == null) {
                    f830b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f830b;
    }
}
