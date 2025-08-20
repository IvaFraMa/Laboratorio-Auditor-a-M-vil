package o0;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class j0 extends x0.a implements u {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            if (i5 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(((l0.n) this).f1901b);
        } else {
            u0.b bVar = new u0.b(((l0.n) this).c());
            parcel2.writeNoException();
            x0.b.c(parcel2, bVar);
        }
        return true;
    }
}
