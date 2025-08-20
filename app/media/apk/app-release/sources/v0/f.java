package v0;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import v3.x0;
/* loaded from: classes.dex */
public final class f extends Thread {
    public final /* synthetic */ int c = 0;

    public f(ThreadGroup threadGroup) {
        super(threadGroup, "GmsDynamite");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        e5.d a6;
        switch (this.c) {
            case 0:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
        }
        while (true) {
            try {
                reentrantLock = e5.d.f1191l;
                reentrantLock.lock();
                a6 = x0.a();
            } catch (InterruptedException unused2) {
            }
            if (a6 == e5.d.p) {
                e5.d.p = null;
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            if (a6 != null) {
                a6.H();
            }
        }
    }
}
