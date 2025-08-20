package x1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final n0 f3468a;
    public final HashSet c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    public int f3470d = 1;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3469b = new HashMap();

    public n(n0 n0Var) {
        this.f3468a = n0Var;
        n0Var.f3483n = this;
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            m mVar = (m) this.f3469b.get(w0Var.f3550a);
            if (mVar != null) {
                Iterator it2 = mVar.f3464a.iterator();
                while (it2.hasNext()) {
                    if (((j0) it2.next()).b(w0Var)) {
                        z5 = true;
                    }
                }
                mVar.f3465b = w0Var;
            }
        }
        if (z5) {
            b();
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((u1.r) it.next()).a(null, null);
        }
    }
}
