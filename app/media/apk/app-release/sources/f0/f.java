package f0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import d0.m;
import d0.o;
import h4.i;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class f implements n.a, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1231a;

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f1232b;
    public o c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashSet f1233d;

    public f(Activity activity) {
        i.g(activity, "context");
        this.f1231a = activity;
        this.f1232b = new ReentrantLock();
        this.f1233d = new LinkedHashSet();
    }

    @Override // n.a
    /* renamed from: a */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        i.g(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f1232b;
        reentrantLock.lock();
        try {
            this.c = e.b(this.f1231a, windowLayoutInfo);
            for (n.a aVar : this.f1233d) {
                aVar.accept(this.c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(m mVar) {
        ReentrantLock reentrantLock = this.f1232b;
        reentrantLock.lock();
        try {
            o oVar = this.c;
            if (oVar != null) {
                mVar.accept(oVar);
            }
            this.f1233d.add(mVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean c() {
        return this.f1233d.isEmpty();
    }

    public final void d(n.a aVar) {
        i.g(aVar, "listener");
        ReentrantLock reentrantLock = this.f1232b;
        reentrantLock.lock();
        try {
            this.f1233d.remove(aVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
