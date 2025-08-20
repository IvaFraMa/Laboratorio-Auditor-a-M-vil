package o0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class v implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f2287a;

    public v(IBinder iBinder) {
        this.f2287a = iBinder;
    }

    public final void a(y yVar, g gVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(yVar);
            obtain.writeInt(1);
            y.a.a(gVar, obtain, 0);
            this.f2287a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2287a;
    }
}
