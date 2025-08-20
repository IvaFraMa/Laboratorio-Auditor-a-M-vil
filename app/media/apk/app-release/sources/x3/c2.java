package x3;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class c2 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ v3.y1 f3639d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l2 f3640e;

    public /* synthetic */ c2(l2 l2Var, v3.y1 y1Var, int i5) {
        this.c = i5;
        this.f3640e = l2Var;
        this.f3639d = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                v3.t tVar = this.f3640e.f3856x.f3279a;
                v3.t tVar2 = v3.t.f3273g;
                if (tVar != tVar2) {
                    l2 l2Var = this.f3640e;
                    l2Var.f3857y = this.f3639d;
                    w3 w3Var = l2Var.f3855w;
                    l2 l2Var2 = this.f3640e;
                    p0 p0Var = l2Var2.f3854v;
                    l2Var2.f3855w = null;
                    l2 l2Var3 = this.f3640e;
                    l2Var3.f3854v = null;
                    l2.h(l2Var3, tVar2);
                    this.f3640e.f3846m.d();
                    if (this.f3640e.f3852t.isEmpty()) {
                        l2 l2Var4 = this.f3640e;
                        l2Var4.getClass();
                        l2Var4.f3845l.execute(new b2(l2Var4, 2));
                    }
                    l2 l2Var5 = this.f3640e;
                    l2Var5.f3845l.d();
                    s3.h1 h1Var = l2Var5.f3849q;
                    if (h1Var != null) {
                        h1Var.a();
                        l2Var5.f3849q = null;
                        l2Var5.f3848o = null;
                    }
                    s3.h1 h1Var2 = this.f3640e.f3850r;
                    if (h1Var2 != null) {
                        h1Var2.a();
                        this.f3640e.f3851s.a(this.f3639d);
                        l2 l2Var6 = this.f3640e;
                        l2Var6.f3850r = null;
                        l2Var6.f3851s = null;
                    }
                    if (w3Var != null) {
                        w3Var.a(this.f3639d);
                    }
                    if (p0Var != null) {
                        p0Var.a(this.f3639d);
                        return;
                    }
                    return;
                }
                return;
            default:
                Iterator it = new ArrayList(this.f3640e.f3852t).iterator();
                while (it.hasNext()) {
                    ((w3) it.next()).c(this.f3639d);
                }
                return;
        }
    }
}
