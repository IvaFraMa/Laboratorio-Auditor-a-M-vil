package x1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class z implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a0 f3561d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ j0 f3562e;

    public /* synthetic */ z(a0 a0Var, j0 j0Var, int i5) {
        this.c = i5;
        this.f3561d = a0Var;
        this.f3562e = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i5 = 3;
        int i6 = this.c;
        boolean z6 = true;
        j0 j0Var = this.f3562e;
        a0 a0Var = this.f3561d;
        switch (i6) {
            case 0:
                n nVar = a0Var.f3394j;
                nVar.getClass();
                i0 i0Var = j0Var.f3452a;
                HashMap hashMap = nVar.f3469b;
                m mVar = (m) hashMap.get(i0Var);
                if (mVar == null) {
                    mVar = new m();
                    hashMap.put(i0Var, mVar);
                    if (j0Var.a()) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                } else {
                    Iterator it = mVar.f3464a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((j0) it.next()).a()) {
                            }
                        } else if (!j0Var.a()) {
                        }
                    }
                    i5 = 4;
                }
                mVar.f3464a.add(j0Var);
                int i7 = nVar.f3470d;
                j0Var.f3455e = i7;
                w0 w0Var = j0Var.f3456f;
                if (w0Var != null && !j0Var.f3454d && j0Var.d(w0Var, i7)) {
                    j0Var.c(j0Var.f3456f);
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", !z5, new Object[0]);
                w0 w0Var2 = mVar.f3465b;
                if (w0Var2 != null && j0Var.b(w0Var2)) {
                    nVar.b();
                }
                int d6 = q.c0.d(i5);
                n0 n0Var = nVar.f3468a;
                if (d6 != 0) {
                    if (d6 != 1) {
                        if (d6 == 2) {
                            n0Var.g("listenToRemoteStore");
                            z3.d.x("This is the first listen to query: %s", n0Var.c.containsKey(i0Var), i0Var);
                            n0Var.f3472b.d(n0Var.f3471a.a(i0Var.i()));
                            return;
                        }
                        return;
                    }
                    n0Var.i(i0Var, false);
                    return;
                }
                n0Var.i(i0Var, true);
                return;
            default:
                n nVar2 = a0Var.f3394j;
                nVar2.getClass();
                i0 i0Var2 = j0Var.f3452a;
                HashMap hashMap2 = nVar2.f3469b;
                m mVar2 = (m) hashMap2.get(i0Var2);
                if (mVar2 != null) {
                    ArrayList arrayList = mVar2.f3464a;
                    arrayList.remove(j0Var);
                    if (arrayList.isEmpty()) {
                        if (j0Var.a()) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((j0) it2.next()).a()) {
                                }
                            } else if (!j0Var.a()) {
                            }
                        }
                        i5 = 4;
                    }
                    int d7 = q.c0.d(i5);
                    n0 n0Var2 = nVar2.f3468a;
                    if (d7 != 0) {
                        if (d7 != 1) {
                            if (d7 == 2) {
                                n0Var2.g("stopListeningToRemoteStore");
                                k0 k0Var = (k0) n0Var2.c.get(i0Var2);
                                if (k0Var == null) {
                                    z6 = false;
                                }
                                z3.d.x("Trying to stop listening to a query not found", z6, new Object[0]);
                                int i8 = k0Var.f3460b;
                                List list = (List) n0Var2.f3473d.get(Integer.valueOf(i8));
                                list.remove(i0Var2);
                                if (list.isEmpty()) {
                                    n0Var2.f3472b.j(i8);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        hashMap2.remove(i0Var2);
                        n0Var2.p(i0Var2, false);
                        return;
                    }
                    hashMap2.remove(i0Var2);
                    n0Var2.p(i0Var2, true);
                    return;
                }
                return;
        }
    }
}
