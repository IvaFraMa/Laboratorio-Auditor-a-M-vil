package y0;

import android.os.Parcel;
import b1.c0;
/* loaded from: classes.dex */
public abstract class n extends x0.a implements o {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f4251b = 0;

    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        p.b(parcel);
        b1.x a6 = ((c0) this).c.a(readInt, readInt2, readInt3);
        parcel2.writeNoException();
        if (a6 == null) {
            parcel2.writeInt(0);
        } else {
            parcel2.writeInt(1);
            a6.writeToParcel(parcel2, 1);
        }
        return true;
    }
}
