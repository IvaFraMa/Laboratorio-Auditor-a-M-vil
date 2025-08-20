package u0;

import a1.q;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import x4.x;
import y0.p;
import z0.s;
import z0.t;
/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bundle f2993a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f2994b;

    public c(t tVar, Bundle bundle) {
        this.f2994b = tVar;
        this.f2993a = bundle;
    }

    @Override // u0.f
    public final void a() {
        s sVar = this.f2994b.f4409a;
        Bundle bundle = this.f2993a;
        ViewGroup viewGroup = sVar.f4407a;
        q qVar = sVar.f4408b;
        try {
            Bundle bundle2 = new Bundle();
            x.T(bundle, bundle2);
            Parcel c = qVar.c();
            p.c(c, bundle2);
            qVar.d(c, 2);
            x.T(bundle2, bundle);
            Parcel b6 = qVar.b(qVar.c(), 8);
            a b7 = b.b(b6.readStrongBinder());
            b6.recycle();
            sVar.c = (View) b.c(b7);
            viewGroup.removeAllViews();
            viewGroup.addView(sVar.c);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // u0.f
    public final int b() {
        return 1;
    }
}
