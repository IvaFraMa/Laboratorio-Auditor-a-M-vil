package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final /* synthetic */ class d0 implements e2.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3006a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f3007b;

    public /* synthetic */ d0(FirebaseFirestore firebaseFirestore, int i5) {
        this.f3006a = i5;
        this.f3007b = firebaseFirestore;
    }

    @Override // e2.o
    public final Object apply(Object obj) {
        x1.a0 a0Var;
        switch (this.f3006a) {
            case 0:
                FirebaseFirestore firebaseFirestore = this.f3007b;
                e2.g gVar = (e2.g) obj;
                synchronized (firebaseFirestore.f643k) {
                    a2.f fVar = firebaseFirestore.c;
                    String str = firebaseFirestore.f636d;
                    l0 l0Var = firebaseFirestore.f642j;
                    a0Var = new x1.a0(firebaseFirestore.f635b, new x1.i(fVar, str, l0Var.f3056a, l0Var.f3057b, 0), firebaseFirestore.f637e, firebaseFirestore.f638f, gVar, firebaseFirestore.f644l, (x1.f0) firebaseFirestore.f634a.apply(l0Var));
                }
                return a0Var;
            default:
                FirebaseFirestore firebaseFirestore2 = this.f3007b;
                firebaseFirestore2.getClass();
                f1.i iVar = new f1.i();
                ((Executor) obj).execute(new q.b(firebaseFirestore2, 11, iVar));
                return iVar.f1234a;
        }
    }
}
