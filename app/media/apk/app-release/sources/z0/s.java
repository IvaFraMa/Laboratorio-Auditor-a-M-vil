package z0;

import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f4407a;

    /* renamed from: b  reason: collision with root package name */
    public final a1.q f4408b;
    public View c;

    public s(ViewGroup viewGroup, a1.q qVar) {
        this.f4408b = qVar;
        if (viewGroup != null) {
            this.f4407a = viewGroup;
            return;
        }
        throw new NullPointerException("null reference");
    }

    public final void a(s3.i iVar) {
        try {
            a1.q qVar = this.f4408b;
            r rVar = new r(iVar);
            Parcel c = qVar.c();
            y0.p.d(c, rVar);
            qVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
