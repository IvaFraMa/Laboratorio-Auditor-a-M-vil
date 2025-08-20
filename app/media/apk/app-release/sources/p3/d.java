package p3;

import com.google.firebase.firestore.FirebaseFirestore;
import e2.m;
import j3.g;
import j3.h;
import p1.r;
import u1.r0;
/* loaded from: classes.dex */
public final class d implements h {

    /* renamed from: a  reason: collision with root package name */
    public r0 f2444a;

    /* renamed from: b  reason: collision with root package name */
    public FirebaseFirestore f2445b;

    @Override // j3.h
    public final void a(g gVar) {
        final b.a aVar = new b.a(18, gVar);
        FirebaseFirestore firebaseFirestore = this.f2445b;
        firebaseFirestore.getClass();
        this.f2444a = (r0) firebaseFirestore.f643k.F(new r(new x1.e(m.f1088a, new u1.r() { // from class: u1.e0
            @Override // u1.r
            public final void a(Object obj, j0 j0Var) {
                boolean z5;
                Void r22 = (Void) obj;
                if (j0Var == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("snapshots-in-sync listeners should never get errors.", z5, new Object[0]);
                aVar.run();
            }
        }), 0, null));
    }

    @Override // j3.h
    public final void b() {
        r0 r0Var = this.f2444a;
        if (r0Var != null) {
            r0Var.remove();
            this.f2444a = null;
        }
    }
}
