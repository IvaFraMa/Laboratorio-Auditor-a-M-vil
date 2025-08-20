package u0;

import a1.q;
import android.os.RemoteException;
import z0.s;
import z0.t;
/* loaded from: classes.dex */
public final class e implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2997a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f2998b;

    public /* synthetic */ e(t tVar, int i5) {
        this.f2997a = i5;
        this.f2998b = tVar;
    }

    @Override // u0.f
    public final void a() {
        int i5 = this.f2997a;
        t tVar = this.f2998b;
        switch (i5) {
            case 0:
                s sVar = tVar.f4409a;
                sVar.getClass();
                try {
                    q qVar = sVar.f4408b;
                    qVar.d(qVar.c(), 12);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            default:
                s sVar2 = tVar.f4409a;
                sVar2.getClass();
                try {
                    q qVar2 = sVar2.f4408b;
                    qVar2.d(qVar2.c(), 3);
                    return;
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
        }
    }

    @Override // u0.f
    public final int b() {
        switch (this.f2997a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }
}
