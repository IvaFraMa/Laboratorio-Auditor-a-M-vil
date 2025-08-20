package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    public final FirebaseFirestore f3081a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.i f3082b;
    public final a2.g c;

    /* renamed from: d  reason: collision with root package name */
    public final j1 f3083d;

    public q(FirebaseFirestore firebaseFirestore, a2.i iVar, a2.g gVar, boolean z5, boolean z6) {
        firebaseFirestore.getClass();
        this.f3081a = firebaseFirestore;
        iVar.getClass();
        this.f3082b = iVar;
        this.c = gVar;
        this.f3083d = new j1(z6, z5);
    }

    public HashMap a(p pVar) {
        if (pVar != null) {
            f.e eVar = new f.e(this.f3081a, 11, pVar);
            a2.g gVar = this.c;
            if (gVar == null) {
                return null;
            }
            return eVar.p(((a2.n) gVar).f48f.b().N().y());
        }
        throw new NullPointerException("Provided serverTimestampBehavior value must not be null.");
    }

    public Map b() {
        return a(p.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f3081a.equals(qVar.f3081a) && this.f3082b.equals(qVar.f3082b) && this.f3083d.equals(qVar.f3083d)) {
            a2.g gVar = qVar.c;
            a2.g gVar2 = this.c;
            if (gVar2 == null) {
                if (gVar == null) {
                    return true;
                }
            } else if (gVar != null && ((a2.n) gVar2).f48f.equals(((a2.n) gVar).f48f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5;
        int hashCode = (this.f3082b.c.hashCode() + (this.f3081a.hashCode() * 31)) * 31;
        int i6 = 0;
        a2.g gVar = this.c;
        if (gVar != null) {
            i5 = ((a2.n) gVar).f45b.c.hashCode();
        } else {
            i5 = 0;
        }
        int i7 = (hashCode + i5) * 31;
        if (gVar != null) {
            i6 = ((a2.n) gVar).f48f.hashCode();
        }
        return this.f3083d.hashCode() + ((i7 + i6) * 31);
    }

    public final String toString() {
        return "DocumentSnapshot{key=" + this.f3082b + ", metadata=" + this.f3083d + ", doc=" + this.c + '}';
    }
}
