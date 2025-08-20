package o0;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static j f2261a;

    public static final void a(long j5, int i5) {
        if (i5 >= 0 && i5 < 1000000000) {
            if (-62135596800L <= j5 && j5 < 253402300800L) {
                return;
            }
            throw new IllegalArgumentException(("Timestamp seconds out of range: " + j5).toString());
        }
        throw new IllegalArgumentException(q.c0.c("Timestamp nanoseconds out of range: ", i5).toString());
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o0.j] */
    public static synchronized j b() {
        j jVar;
        synchronized (j.class) {
            try {
                if (f2261a == null) {
                    f2261a = new Object();
                }
                jVar = f2261a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }
}
