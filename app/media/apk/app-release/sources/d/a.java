package d;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {
    public final /* synthetic */ int c;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i5 = this.c;
        runnable.run();
    }
}
