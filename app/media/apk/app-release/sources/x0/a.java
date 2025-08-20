package x0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class a extends Binder implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3384a;

    public a(String str, int i5) {
        this.f3384a = i5;
        if (i5 != 1) {
            attachInterface(this, str);
        } else {
            attachInterface(this, str);
        }
    }

    public boolean a(int i5, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        switch (this.f3384a) {
            case 0:
                if (i5 > 16777215) {
                    if (super.onTransact(i5, parcel, parcel2, i6)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return a(i5, parcel, parcel2);
            default:
                if (i5 > 16777215) {
                    if (super.onTransact(i5, parcel, parcel2, i6)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return a(i5, parcel, parcel2);
        }
    }
}
