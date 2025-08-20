package g0;

import android.app.Activity;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import q.s;
/* loaded from: classes.dex */
public final class o implements e0.a {
    public static volatile o c;

    /* renamed from: d  reason: collision with root package name */
    public static final ReentrantLock f1335d = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final b f1336a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f1337b = new CopyOnWriteArrayList();

    public o(l lVar) {
        this.f1336a = lVar;
        if (lVar != null) {
            lVar.h(new m(this));
        }
    }

    @Override // e0.a
    public final void a(n.a aVar) {
        h4.i.g(aVar, "callback");
        synchronized (f1335d) {
            try {
                if (this.f1336a == null) {
                    return;
                }
                ArrayList<n> arrayList = new ArrayList();
                Iterator it = this.f1337b.iterator();
                while (it.hasNext()) {
                    n nVar = (n) it.next();
                    if (nVar.c == aVar) {
                        arrayList.add(nVar);
                    }
                }
                this.f1337b.removeAll(arrayList);
                for (n nVar2 : arrayList) {
                    Activity activity = nVar2.f1332a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f1337b;
                    if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            if (h4.i.b(((n) it2.next()).f1332a, activity)) {
                                break;
                            }
                        }
                    }
                    b bVar = this.f1336a;
                    if (bVar != null) {
                        ((l) bVar).f(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e0.a
    public final void b(Activity activity, d.a aVar, d0.m mVar) {
        Object obj;
        WindowManager.LayoutParams attributes;
        h4.i.g(activity, "context");
        h4.o oVar = h4.o.c;
        ReentrantLock reentrantLock = f1335d;
        reentrantLock.lock();
        try {
            b bVar = this.f1336a;
            if (bVar == null) {
                mVar.accept(new d0.o(oVar));
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f1337b;
            boolean z5 = false;
            if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (h4.i.b(((n) it.next()).f1332a, activity)) {
                        z5 = true;
                        break;
                    }
                }
            }
            n nVar = new n(activity, aVar, mVar);
            copyOnWriteArrayList.add(nVar);
            d0.o oVar2 = null;
            r8 = null;
            IBinder iBinder = null;
            if (!z5) {
                l lVar = (l) bVar;
                Window window = activity.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    lVar.g(iBinder, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new s(lVar, activity));
                }
            } else {
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (h4.i.b(activity, ((n) obj).f1332a)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                n nVar2 = (n) obj;
                if (nVar2 != null) {
                    oVar2 = nVar2.f1334d;
                }
                if (oVar2 != null) {
                    nVar.f1334d = oVar2;
                    nVar.f1333b.execute(new q.b(nVar, 5, oVar2));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
