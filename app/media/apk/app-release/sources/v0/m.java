package v0;

import android.os.Parcel;
/* loaded from: classes.dex */
public final class m extends w0.a {
    public final u0.a e(u0.b bVar, String str, int i5, u0.b bVar2) {
        Parcel c = c();
        x0.b.c(c, bVar);
        c.writeString(str);
        c.writeInt(i5);
        x0.b.c(c, bVar2);
        Parcel a6 = a(c, 2);
        u0.a b6 = u0.b.b(a6.readStrongBinder());
        a6.recycle();
        return b6;
    }

    public final u0.a f(u0.b bVar, String str, int i5, u0.b bVar2) {
        Parcel c = c();
        x0.b.c(c, bVar);
        c.writeString(str);
        c.writeInt(i5);
        x0.b.c(c, bVar2);
        Parcel a6 = a(c, 3);
        u0.a b6 = u0.b.b(a6.readStrongBinder());
        a6.recycle();
        return b6;
    }
}
