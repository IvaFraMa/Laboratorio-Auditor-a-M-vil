package z2;

import java.util.concurrent.ThreadFactory;
/* loaded from: classes.dex */
public final class a implements ThreadFactory {
    public int c;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder sb = new StringBuilder("flutter-worker-");
        int i5 = this.c;
        this.c = i5 + 1;
        sb.append(i5);
        thread.setName(sb.toString());
        return thread;
    }
}
