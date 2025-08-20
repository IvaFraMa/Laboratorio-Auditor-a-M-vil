package x1;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import u1.l1;
/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3512d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3513e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3514f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f3515g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f3516h;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i5) {
        this.c = i5;
        this.f3512d = obj;
        this.f3513e = obj2;
        this.f3514f = obj3;
        this.f3515g = obj4;
        this.f3516h = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f3516h;
        Object obj2 = this.f3515g;
        Object obj3 = this.f3514f;
        Object obj4 = this.f3513e;
        Object obj5 = this.f3512d;
        switch (i5) {
            case 0:
                a0 a0Var = (a0) obj5;
                f1.i iVar = (f1.i) obj4;
                Context context = (Context) obj3;
                f0 f0Var = (f0) obj2;
                d2.v vVar = (d2.v) obj;
                a0Var.getClass();
                try {
                    a0Var.a(context, (v1.f) x4.x.a(iVar.f1234a), f0Var, vVar);
                    return;
                } catch (InterruptedException | ExecutionException e6) {
                    throw new RuntimeException(e6);
                }
            default:
                o3.g gVar = (o3.g) obj5;
                o3.r rVar = (o3.r) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                o3.d0 d0Var = (o3.d0) obj;
                HashMap hashMap = o3.g.f2326h;
                gVar.getClass();
                try {
                    u1.o d6 = o3.g.i(rVar).d(str);
                    l1 l1Var = (l1) gVar.f2330d.get(str2);
                    if (l1Var == null) {
                        ((n3.g) d0Var).e(new Exception("Transaction.getDocument(): No transaction handler exists for ID: " + str2));
                    } else {
                        ((n3.g) d0Var).a(x4.x.M(l1Var.a(d6), u1.p.c));
                    }
                    return;
                } catch (Exception e7) {
                    t0.a.O(d0Var, e7);
                    return;
                }
        }
    }
}
