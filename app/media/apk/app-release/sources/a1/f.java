package a1;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class f extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            y0.c b6 = y0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            boolean s5 = ((z0.p) this).f4404b.s(new b1.n(b6));
            parcel2.writeNoException();
            parcel2.writeInt(s5 ? 1 : 0);
            return true;
        }
        return false;
    }
}
