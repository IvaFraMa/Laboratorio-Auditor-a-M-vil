package e1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import m2.h2;
import n0.a0;
import q.o;
/* loaded from: classes.dex */
public abstract class d extends Binder implements e, IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    /* renamed from: d */
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 > 16777215) {
            if (super.onTransact(i5, parcel, parcel2, i6)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        switch (i5) {
            case 3:
                l0.a aVar = (l0.a) w0.b.a(parcel, l0.a.CREATOR);
                b bVar = (b) w0.b.a(parcel, b.CREATOR);
                w0.b.b(parcel);
                break;
            case 4:
            case 6:
                Status status = (Status) w0.b.a(parcel, Status.CREATOR);
                w0.b.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 7:
                Status status2 = (Status) w0.b.a(parcel, Status.CREATOR);
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) w0.b.a(parcel, GoogleSignInAccount.CREATOR);
                w0.b.b(parcel);
                break;
            case 8:
                w0.b.b(parcel);
                a0 a0Var = (a0) this;
                a0Var.f2037b.post(new o(a0Var, 2, (i) w0.b.a(parcel, i.CREATOR)));
                break;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                g gVar = (g) w0.b.a(parcel, g.CREATOR);
                w0.b.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
