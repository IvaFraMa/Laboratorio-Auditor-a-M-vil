package a1;

import android.os.Parcel;
import z0.w;
/* loaded from: classes.dex */
public abstract class b extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            y0.c b6 = y0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            ((w) this).f4419b.a(new b1.n(b6));
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
