package o;

import android.database.Cursor;
import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import u1.a1;
import u1.i0;
import u1.j0;
import u1.l0;
import u1.v0;
import x1.f0;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements j2.e, p1.g, g2.a, f1.a, e2.p, f1.f, u3.b, p1.f, e2.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2162a;

    public /* synthetic */ c(int i5) {
        this.f2162a = i5;
    }

    @Override // e2.p
    public void a() {
        String str = (String) v1.f.f3140b;
    }

    @Override // e2.o
    public Object apply(Object obj) {
        boolean z5;
        switch (this.f2162a) {
            case 0:
                l0 l0Var = (l0) obj;
                v0 v0Var = l0Var.f3059e;
                if (v0Var != null) {
                    z5 = v0Var instanceof a1;
                } else {
                    z5 = l0Var.c;
                }
                if (z5) {
                    return new f0(l0Var);
                }
                return new f0(l0Var);
            case 1:
                x1.a0 a0Var = (x1.a0) obj;
                a0Var.d();
                f1.i iVar = new f1.i();
                a0Var.f3388d.a(new q.b(a0Var, 16, iVar));
                return iVar.f1234a;
            case 2:
                x1.a0 a0Var2 = (x1.a0) obj;
                a0Var2.d();
                return a0Var2.f3388d.a(new x1.t(a0Var2, 3));
            case 3:
                x1.a0 a0Var3 = (x1.a0) obj;
                a0Var3.d();
                return a0Var3.f3388d.a(new x1.t(a0Var3, 2));
            case 4:
                Executor executor = (Executor) obj;
                return x4.x.p(new j0("Persistence cannot be cleared while the firestore instance is running.", i0.f3037j));
            case 5:
                return Long.valueOf(((Cursor) obj).getLong(0));
            case 6:
                return Integer.valueOf(((Cursor) obj).getInt(0));
            case 7:
                return Long.valueOf(((Cursor) obj).getLong(0));
            case 8:
                return Long.valueOf(((Cursor) obj).getLong(0));
            default:
                return Long.valueOf(((Cursor) obj).getLong(0));
        }
    }

    @Override // p1.g
    public List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, j2.c] */
    @Override // p1.f
    public Object d(l1.k kVar) {
        switch (this.f2162a) {
            case 0:
                return (ScheduledExecutorService) ExecutorsRegistrar.f631a.get();
            case 1:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 2:
                return (ScheduledExecutorService) ExecutorsRegistrar.f632b.get();
            case 3:
                p1.p pVar = ExecutorsRegistrar.f631a;
                return q1.j.c;
            case 4:
                return FirestoreRegistrar.a(kVar);
            default:
                Set h5 = kVar.h(j2.a.class);
                j2.c cVar = j2.c.f1830b;
                j2.c cVar2 = cVar;
                if (cVar == null) {
                    synchronized (j2.c.class) {
                        try {
                            j2.c cVar3 = j2.c.f1830b;
                            j2.c cVar4 = cVar3;
                            if (cVar3 == null) {
                                ?? obj = new Object();
                                obj.f1831a = new HashSet();
                                j2.c.f1830b = obj;
                                cVar4 = obj;
                            }
                        } finally {
                        }
                    }
                }
                return new j2.b(h5, cVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // f1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(f1.h r4) {
        /*
            r3 = this;
            int r0 = r3.f2162a
            r1 = 0
            switch(r0) {
                case 10: goto L56;
                case 11: goto L40;
                default: goto L6;
            }
        L6:
            o.c r0 = e2.s.f1098a
            boolean r0 = r4.m()
            if (r0 == 0) goto L15
            java.lang.Object r4 = r4.j()
            java.lang.Void r4 = (java.lang.Void) r4
            return r4
        L15:
            java.lang.Exception r4 = r4.i()
            boolean r0 = r4 instanceof v3.z1
            if (r0 == 0) goto L26
            v3.z1 r4 = (v3.z1) r4
            v3.y1 r4 = r4.c
        L21:
            u1.j0 r4 = e2.s.h(r4)
            goto L2f
        L26:
            boolean r0 = r4 instanceof v3.a2
            if (r0 == 0) goto L2f
            v3.a2 r4 = (v3.a2) r4
            v3.y1 r4 = r4.c
            goto L21
        L2f:
            boolean r0 = r4 instanceof u1.j0
            if (r0 == 0) goto L34
            throw r4
        L34:
            u1.j0 r0 = new u1.j0
            java.lang.String r1 = r4.getMessage()
            u1.i0 r2 = u1.i0.f3033f
            r0.<init>(r1, r2, r4)
            throw r0
        L40:
            java.util.concurrent.ThreadPoolExecutor r0 = x1.q0.f3506g
            boolean r0 = r4.m()
            if (r0 == 0) goto L4d
            f1.p r4 = x4.x.q(r1)
            goto L55
        L4d:
            java.lang.Exception r4 = r4.i()
            f1.p r4 = x4.x.p(r4)
        L55:
            return r4
        L56:
            java.lang.Object r4 = r4.j()
            a2.g r4 = (a2.g) r4
            a2.n r4 = (a2.n) r4
            boolean r0 = r4.d()
            if (r0 == 0) goto L66
            r1 = r4
            goto L6c
        L66:
            boolean r4 = r4.e()
            if (r4 == 0) goto L6d
        L6c:
            return r1
        L6d:
            u1.j0 r4 = new u1.j0
            u1.i0 r0 = u1.i0.f3040m
            java.lang.String r1 = "Failed to get document from cache. (However, this document may exist on the server. Run again without setting source to CACHE to attempt to retrieve the document from the server.)"
            r4.<init>(r1, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.c.e(f1.h):java.lang.Object");
    }

    @Override // u3.b
    public boolean f(View view) {
        return view.hasFocus();
    }

    @Override // g2.a
    public void g(g2.c cVar) {
    }

    @Override // f1.f
    public void m(Object obj) {
        ((v3.g) obj).b();
    }
}
