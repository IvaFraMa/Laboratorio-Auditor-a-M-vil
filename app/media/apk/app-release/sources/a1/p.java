package a1;

import android.os.Parcel;
import java.util.Map;
import z0.x;
/* loaded from: classes.dex */
public abstract class p extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        u0.b bVar;
        if (i5 != 1) {
            if (i5 != 2) {
                return false;
            }
            y0.c b6 = y0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            r2.a aVar = (r2.a) ((Map) ((x) this).f4420b.c).get(new b1.n(b6));
            bVar = new u0.b(null);
        } else {
            y0.c b7 = y0.b.b(parcel.readStrongBinder());
            y0.p.b(parcel);
            r2.a aVar2 = (r2.a) ((Map) ((x) this).f4420b.c).get(new b1.n(b7));
            bVar = new u0.b(null);
        }
        parcel2.writeNoException();
        y0.p.d(parcel2, bVar);
        return true;
    }
}
