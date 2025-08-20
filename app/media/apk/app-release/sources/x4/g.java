package x4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class g extends m {
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(g.class, "_resumed");
    private volatile int _resumed;

    public g(i4.e eVar, Throwable th, boolean z5) {
        super(th, z5);
        this._resumed = 0;
    }
}
