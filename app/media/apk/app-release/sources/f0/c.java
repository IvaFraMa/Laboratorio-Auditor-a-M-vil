package f0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import d0.m;
import h4.i;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import l0.j;
import q4.n;
/* loaded from: classes.dex */
public final class c implements e0.a {

    /* renamed from: a  reason: collision with root package name */
    public final WindowLayoutComponent f1223a;

    /* renamed from: b  reason: collision with root package name */
    public final j f1224b;
    public final ReentrantLock c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f1225d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashMap f1226e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f1227f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, j jVar) {
        this.f1223a = windowLayoutComponent;
        this.f1224b = jVar;
    }

    @Override // e0.a
    public final void a(n.a aVar) {
        i.g(aVar, "callback");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f1226e;
        try {
            Context context = (Context) linkedHashMap.get(aVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f1225d;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(aVar);
            linkedHashMap.remove(aVar);
            if (fVar.f1233d.isEmpty()) {
                linkedHashMap2.remove(context);
                a0.d dVar = (a0.d) this.f1227f.remove(fVar);
                if (dVar != null) {
                    dVar.f7a.invoke(dVar.f8b, dVar.c);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // e0.a
    public final void b(Activity activity, d.a aVar, m mVar) {
        g4.i iVar;
        i.g(activity, "context");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f1225d;
        try {
            f fVar = (f) linkedHashMap.get(activity);
            LinkedHashMap linkedHashMap2 = this.f1226e;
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
                this.f1227f.put(fVar2, this.f1224b.s(this.f1223a, n.a(WindowLayoutInfo.class), activity, new b(fVar2)));
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
