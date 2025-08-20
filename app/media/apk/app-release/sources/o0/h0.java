package o0;

import androidx.lifecycle.l0;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import u1.i1;
import x1.s0;
import x1.t0;
import x3.h6;
/* loaded from: classes.dex */
public class h0 implements h6 {
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2251d;

    /* renamed from: e  reason: collision with root package name */
    public Object f2252e;

    public h0() {
        this.f2251d = new Object();
    }

    public final void B(u1.o oVar, Map map, i1 i1Var) {
        s0 r5;
        FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f2251d;
        firebaseFirestore.j(oVar);
        if (i1Var != null) {
            Q();
            if (i1Var.f3044a) {
                r5 = firebaseFirestore.f640h.p(map, i1Var.f3045b);
            } else {
                r5 = firebaseFirestore.f640h.r(map);
            }
            ((ArrayList) this.f2252e).add(r5.a(oVar.f3075a, b2.m.c));
            return;
        }
        throw new NullPointerException("Provided options must not be null.");
    }

    public final void O(ScheduledFuture scheduledFuture) {
        synchronized (this.f2251d) {
            try {
                if (!this.c) {
                    this.f2252e = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P(String str) {
        if (str.isEmpty()) {
            throw p("Document fields must not be empty");
        }
        if (q() && str.startsWith("__") && str.endsWith("__")) {
            throw p("Document fields cannot begin and end with \"__\"");
        }
    }

    public final void Q() {
        if (this.c) {
            throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
        }
    }

    public final void R(f1.n nVar) {
        synchronized (this.f2251d) {
            try {
                if (((Queue) this.f2252e) == null) {
                    this.f2252e = new ArrayDeque();
                }
                ((Queue) this.f2252e).add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void S(f1.h hVar) {
        f1.n nVar;
        synchronized (this.f2251d) {
            if (((Queue) this.f2252e) != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.f2251d) {
                        try {
                            nVar = (f1.n) ((Queue) this.f2252e).poll();
                            if (nVar == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    nVar.a(hVar);
                }
            }
        }
    }

    public final void a(a2.m mVar) {
        ((Set) ((l0) this.f2251d).f281b).add(mVar);
    }

    public final void b(a2.m mVar, b2.p pVar) {
        ((ArrayList) ((l0) this.f2251d).c).add(new b2.g(mVar, pVar));
    }

    public final h0 d(a2.m mVar) {
        a2.m mVar2;
        Object obj = this.f2252e;
        if (((a2.m) obj) == null) {
            mVar2 = null;
        } else {
            mVar2 = (a2.m) ((a2.m) obj).a(mVar);
        }
        h0 h0Var = new h0((l0) this.f2251d, mVar2, false);
        if (mVar2 != null) {
            for (int i5 = 0; i5 < ((a2.m) h0Var.f2252e).c.size(); i5++) {
                h0Var.P(((a2.m) h0Var.f2252e).g(i5));
            }
        }
        return h0Var;
    }

    @Override // x3.h6
    public final InputStream next() {
        if (!this.c) {
            ((Runnable) this.f2251d).run();
            this.c = true;
        }
        return (InputStream) ((x3.m) ((x3.k) this.f2252e).f3809d).c.poll();
    }

    public final IllegalArgumentException p(String str) {
        String str2;
        a2.m mVar = (a2.m) this.f2252e;
        if (mVar != null && !mVar.h()) {
            str2 = " (found in field " + ((a2.m) this.f2252e).c() + ")";
        } else {
            str2 = "";
        }
        return new IllegalArgumentException(a2.l.n("Invalid data. ", str, str2));
    }

    public final boolean q() {
        l0 l0Var = (l0) this.f2251d;
        int ordinal = ((t0) l0Var.f280a).ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return true;
        }
        if (ordinal == 3 || ordinal == 4) {
            return false;
        }
        z3.d.q("Unexpected case for UserDataSource: %s", ((t0) l0Var.f280a).name());
        throw null;
    }

    public h0(l0 l0Var, a2.m mVar, boolean z5) {
        this.f2251d = l0Var;
        this.f2252e = mVar;
        this.c = z5;
    }

    public h0(FirebaseFirestore firebaseFirestore) {
        this.f2252e = new ArrayList();
        this.c = false;
        this.f2251d = firebaseFirestore;
    }

    public h0(Object obj) {
        this.f2251d = obj;
    }

    public h0(String str, boolean z5) {
        this.f2252e = "com.google.android.gms";
        this.f2251d = str;
        this.c = z5;
    }

    public h0(x3.k kVar, Runnable runnable) {
        this.f2252e = kVar;
        this.c = false;
        this.f2251d = runnable;
    }
}
