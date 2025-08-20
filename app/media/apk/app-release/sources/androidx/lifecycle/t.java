package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class t extends m {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f285a;

    /* renamed from: b  reason: collision with root package name */
    public e.a f286b;
    public l c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f287d;

    /* renamed from: e  reason: collision with root package name */
    public int f288e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f289f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f290g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f291h;

    /* renamed from: i  reason: collision with root package name */
    public final a5.g f292i;

    public t(r rVar) {
        h4.i.g(rVar, "provider");
        new AtomicReference();
        this.f285a = true;
        this.f286b = new e.a();
        l lVar = l.f275d;
        this.c = lVar;
        this.f291h = new ArrayList();
        this.f287d = new WeakReference(rVar);
        g1.d dVar = a5.h.f228a;
        this.f292i = new a5.g(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.s, java.lang.Object] */
    @Override // androidx.lifecycle.m
    public final void a(q qVar) {
        p eVar;
        r rVar;
        h4.i.g(qVar, "observer");
        d("addObserver");
        l lVar = this.c;
        l lVar2 = l.c;
        if (lVar != lVar2) {
            lVar2 = l.f275d;
        }
        ?? obj = new Object();
        HashMap hashMap = u.f293a;
        boolean z5 = qVar instanceof p;
        boolean z6 = qVar instanceof DefaultLifecycleObserver;
        boolean z7 = false;
        if (z5 && z6) {
            eVar = new e((DefaultLifecycleObserver) qVar, (p) qVar);
        } else if (z6) {
            eVar = new e((DefaultLifecycleObserver) qVar, null);
        } else if (z5) {
            eVar = (p) qVar;
        } else {
            Class<?> cls = qVar.getClass();
            if (u.b(cls) == 2) {
                Object obj2 = u.f294b.get(cls);
                h4.i.d(obj2);
                List list = (List) obj2;
                if (list.size() != 1) {
                    int size = list.size();
                    g[] gVarArr = new g[size];
                    if (size <= 0) {
                        eVar = new q.p(gVarArr);
                    } else {
                        u.a((Constructor) list.get(0), qVar);
                        throw null;
                    }
                } else {
                    u.a((Constructor) list.get(0), qVar);
                    throw null;
                }
            } else {
                eVar = new e(qVar);
            }
        }
        obj.f284b = eVar;
        obj.f283a = lVar2;
        if (((s) this.f286b.h(qVar, obj)) != null || (rVar = (r) this.f287d.get()) == null) {
            return;
        }
        z7 = (this.f288e != 0 || this.f289f) ? true : true;
        l c = c(qVar);
        this.f288e++;
        while (obj.f283a.compareTo(c) < 0 && this.f286b.f1039g.containsKey(qVar)) {
            this.f291h.add(obj.f283a);
            i iVar = k.Companion;
            l lVar3 = obj.f283a;
            iVar.getClass();
            k a6 = i.a(lVar3);
            if (a6 != null) {
                obj.a(rVar, a6);
                ArrayList arrayList = this.f291h;
                arrayList.remove(arrayList.size() - 1);
                c = c(qVar);
            } else {
                throw new IllegalStateException("no event up from " + obj.f283a);
            }
        }
        if (!z7) {
            f();
        }
        this.f288e--;
    }

    @Override // androidx.lifecycle.m
    public final void b(q qVar) {
        h4.i.g(qVar, "observer");
        d("removeObserver");
        this.f286b.g(qVar);
    }

    public final l c(q qVar) {
        e.c cVar;
        l lVar;
        s sVar;
        HashMap hashMap = this.f286b.f1039g;
        l lVar2 = null;
        if (hashMap.containsKey(qVar)) {
            cVar = ((e.c) hashMap.get(qVar)).f1043f;
        } else {
            cVar = null;
        }
        if (cVar != null && (sVar = (s) cVar.f1041d) != null) {
            lVar = sVar.f283a;
        } else {
            lVar = null;
        }
        ArrayList arrayList = this.f291h;
        if (!arrayList.isEmpty()) {
            lVar2 = (l) arrayList.get(arrayList.size() - 1);
        }
        l lVar3 = this.c;
        h4.i.g(lVar3, "state1");
        if (lVar == null || lVar.compareTo(lVar3) >= 0) {
            lVar = lVar3;
        }
        if (lVar2 == null || lVar2.compareTo(lVar) >= 0) {
            return lVar;
        }
        return lVar2;
    }

    public final void d(String str) {
        if (this.f285a) {
            d.b.W().f831a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(a2.l.n("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(k kVar) {
        h4.i.g(kVar, "event");
        d("handleLifecycleEvent");
        l a6 = kVar.a();
        l lVar = this.c;
        if (lVar != a6) {
            l lVar2 = l.f275d;
            l lVar3 = l.c;
            if (lVar == lVar2 && a6 == lVar3) {
                throw new IllegalStateException(("no event down from " + this.c + " in component " + this.f287d.get()).toString());
            }
            this.c = a6;
            if (!this.f289f && this.f288e == 0) {
                this.f289f = true;
                f();
                this.f289f = false;
                if (this.c == lVar3) {
                    this.f286b = new e.a();
                    return;
                }
                return;
            }
            this.f290g = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
        r8.f290g = false;
        r8.f292i.d(r8.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.t.f():void");
    }
}
