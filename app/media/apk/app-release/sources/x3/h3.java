package x3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class h3 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k3 f3772d;

    public /* synthetic */ h3(k3 k3Var, int i5) {
        this.c = i5;
        this.f3772d = k3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        switch (this.c) {
            case 0:
                k3 k3Var = this.f3772d;
                if (k3Var.f3817d.B == null) {
                    if (k3Var.f3815a.get() == n3.f3892j0) {
                        k3Var.f3815a.set(null);
                    }
                    k3Var.f3817d.F.g(n3.f3890g0);
                    return;
                }
                return;
            case 1:
                if (this.f3772d.f3815a.get() == n3.f3892j0) {
                    this.f3772d.f3815a.set(null);
                }
                Collection<j3> collection = this.f3772d.f3817d.B;
                if (collection != null) {
                    for (j3 j3Var : collection) {
                        j3Var.a("Channel is forcefully shutdown", null);
                    }
                }
                q.w wVar = this.f3772d.f3817d.F;
                v3.y1 y1Var = n3.f3889f0;
                wVar.g(y1Var);
                synchronized (wVar.f2501a) {
                    arrayList = new ArrayList((Collection) wVar.f2502b);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((i0) it.next()).f(y1Var);
                }
                ((n3) wVar.f2503d).E.c(y1Var);
                return;
            default:
                this.f3772d.f3817d.D();
                return;
        }
    }
}
