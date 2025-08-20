package o0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
/* loaded from: classes.dex */
public final class y extends x0.a {

    /* renamed from: b  reason: collision with root package name */
    public com.google.android.gms.common.internal.a f2291b;
    public final int c;

    public y(com.google.android.gms.common.internal.a aVar, int i5) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 0);
        this.f2291b = aVar;
        this.c = i5;
    }

    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                c0 c0Var = (c0) x0.b.a(parcel, c0.CREATOR);
                x0.b.b(parcel);
                com.google.android.gms.common.internal.a aVar = this.f2291b;
                t0.a.j(aVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                t0.a.k(c0Var);
                aVar.f605u = c0Var;
                Bundle bundle = c0Var.c;
                t0.a.j(this.f2291b, "onPostInitComplete can be called only once per call to getRemoteService");
                com.google.android.gms.common.internal.a aVar2 = this.f2291b;
                aVar2.getClass();
                a0 a0Var = new a0(aVar2, readInt, readStrongBinder, bundle);
                x xVar = aVar2.f590e;
                xVar.sendMessage(xVar.obtainMessage(1, this.c, -1, a0Var));
                this.f2291b = null;
            } else {
                parcel.readInt();
                Bundle bundle2 = (Bundle) x0.b.a(parcel, Bundle.CREATOR);
                x0.b.b(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            x0.b.b(parcel);
            t0.a.j(this.f2291b, "onPostInitComplete can be called only once per call to getRemoteService");
            com.google.android.gms.common.internal.a aVar3 = this.f2291b;
            aVar3.getClass();
            a0 a0Var2 = new a0(aVar3, parcel.readInt(), parcel.readStrongBinder(), (Bundle) x0.b.a(parcel, Bundle.CREATOR));
            x xVar2 = aVar3.f590e;
            xVar2.sendMessage(xVar2.obtainMessage(1, this.c, -1, a0Var2));
            this.f2291b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
