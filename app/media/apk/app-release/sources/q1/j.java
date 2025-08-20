package q1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j implements Executor {
    public static final j c;

    /* renamed from: d  reason: collision with root package name */
    public static final Handler f2537d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ j[] f2538e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, q1.j] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        c = r02;
        f2538e = new j[]{r02};
        f2537d = new Handler(Looper.getMainLooper());
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f2538e.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f2537d.post(runnable);
    }
}
