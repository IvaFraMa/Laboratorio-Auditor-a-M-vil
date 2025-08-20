package d5;

import c5.z;
import java.util.concurrent.Executor;
import q.c0;
import x4.j0;
import x4.s;
/* loaded from: classes.dex */
public final class c extends j0 implements Executor {

    /* renamed from: e  reason: collision with root package name */
    public static final c f1020e = new s();

    /* renamed from: f  reason: collision with root package name */
    public static final s f1021f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x4.s, d5.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [c5.j] */
    static {
        k kVar = k.f1034e;
        int i5 = z.f567a;
        if (64 >= i5) {
            i5 = 64;
        }
        int z5 = h4.i.z("kotlinx.coroutines.io.parallelism", i5, 0, 0, 12);
        kVar.getClass();
        if (z5 >= 1) {
            if (z5 < j.f1029d) {
                if (z5 >= 1) {
                    kVar = new c5.j(kVar, z5);
                } else {
                    throw new IllegalArgumentException(c0.c("Expected positive parallelism level, but got ", z5).toString());
                }
            }
            f1021f = kVar;
            return;
        }
        throw new IllegalArgumentException(c0.c("Expected positive parallelism level, but got ", z5).toString());
    }

    @Override // x4.s
    public final void O(i4.j jVar, Runnable runnable) {
        f1021f.O(jVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        O(i4.k.c, runnable);
    }

    @Override // x4.s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
