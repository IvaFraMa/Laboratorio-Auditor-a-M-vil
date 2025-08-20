package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final d1 f3010a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3011b;

    public e(d1 d1Var, c1 c1Var) {
        this.f3010a = d1Var;
        this.f3011b = c1Var;
    }

    public final f1.p a() {
        o3.e0.d(1, "AggregateSource must not be null");
        f1.i iVar = new f1.i();
        FirebaseFirestore firebaseFirestore = this.f3010a.f3009b;
        ((f1.h) firebaseFirestore.f643k.F(new p1.a(0, this))).f(e2.m.f1089b, new p1.r(this, 1, iVar));
        return iVar.f1234a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f3010a.equals(eVar.f3010a) && this.f3011b.equals(eVar.f3011b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f3010a, this.f3011b);
    }
}
