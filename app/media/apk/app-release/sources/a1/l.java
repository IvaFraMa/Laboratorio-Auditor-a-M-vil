package a1;

import android.graphics.Bitmap;
import android.os.Parcel;
import z0.c0;
/* loaded from: classes.dex */
public abstract class l extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            if (i5 != 2) {
                return false;
            }
            u0.a b6 = u0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            ((c0) this).f4393b.a((Bitmap) u0.b.c(b6));
        } else {
            y0.p.b(parcel);
            ((c0) this).f4393b.a((Bitmap) y0.p.a(parcel, Bitmap.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
