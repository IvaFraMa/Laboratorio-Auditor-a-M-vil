package f0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import d0.m;
import h4.i;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class d implements e0.a {

    /* renamed from: a  reason: collision with root package name */
    public final WindowLayoutComponent f1228a;

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f1229b = new ReentrantLock();
    public final LinkedHashMap c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f1230d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f1228a = windowLayoutComponent;
    }

    @Override // e0.a
    public final void a(n.a aVar) {
        i.g(aVar, "callback");
        ReentrantLock reentrantLock = this.f1229b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f1230d;
        try {
            Context context = (Context) linkedHashMap.get(aVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.c;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(aVar);
            linkedHashMap.remove(aVar);
            if (fVar.c()) {
                linkedHashMap2.remove(context);
                this.f1228a.removeWindowLayoutInfoListener(fVar);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // e0.a
    public final void b(Activity activity, d.a aVar, m mVar) {
        g4.i iVar;
        i.g(activity, "context");
        ReentrantLock reentrantLock = this.f1229b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.c;
        try {
            f fVar = (f) linkedHashMap.get(activity);
            LinkedHashMap linkedHashMap2 = this.f1230d;
            if (fVar != null) {
                fVar.b(mVar);
                linkedHashMap2.put(mVar, activity);
                iVar = g4.i.f1357a;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                f fVar2 = new f(activity);
                linkedHashMap.put(activity, fVar2);
                linkedHashMap2.put(mVar, activity);
                fVar2.b(mVar);
                this.f1228a.addWindowLayoutInfoListener(activity, fVar2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
