package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public final class e implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f264a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f265b;
    public final Object c;

    public e(DefaultLifecycleObserver defaultLifecycleObserver, p pVar) {
        h4.i.g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f265b = defaultLifecycleObserver;
        this.c = pVar;
    }

    @Override // androidx.lifecycle.p
    public final void m(r rVar, k kVar) {
        int i5 = this.f264a;
        Object obj = this.f265b;
        Object obj2 = this.c;
        switch (i5) {
            case 0:
                switch (d.f263a[kVar.ordinal()]) {
                    case 1:
                        ((DefaultLifecycleObserver) obj).f(rVar);
                        break;
                    case 2:
                        ((DefaultLifecycleObserver) obj).y(rVar);
                        break;
                    case 3:
                        ((DefaultLifecycleObserver) obj).d();
                        break;
                    case 4:
                        ((DefaultLifecycleObserver) obj).u(rVar);
                        break;
                    case 5:
                        ((DefaultLifecycleObserver) obj).w(rVar);
                        break;
                    case 6:
                        ((DefaultLifecycleObserver) obj).e(rVar);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                p pVar = (p) obj2;
                if (pVar != null) {
                    pVar.m(rVar, kVar);
                    return;
                }
                return;
            default:
                HashMap hashMap = ((a) obj2).f248a;
                a.a((List) hashMap.get(kVar), rVar, kVar, obj);
                a.a((List) hashMap.get(k.ON_ANY), rVar, kVar, obj);
                return;
        }
    }

    public e(Object obj) {
        this.f265b = obj;
        this.c = c.c.b(obj.getClass());
    }
}
