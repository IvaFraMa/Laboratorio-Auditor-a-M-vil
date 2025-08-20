package a1;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class g extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    return false;
                }
                y0.c b6 = y0.b.b(parcel.readStrongBinder());
                y0.p.b(parcel);
                ((z0.u) this).f4417b.h(new b1.n(b6));
            } else {
                y0.c b7 = y0.b.b(parcel.readStrongBinder());
                y0.p.b(parcel);
                ((z0.u) this).f4417b.g(new b1.n(b7));
            }
        } else {
            y0.c b8 = y0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            ((z0.u) this).f4417b.q(new b1.n(b8));
        }
        parcel2.writeNoException();
        return true;
    }
}
