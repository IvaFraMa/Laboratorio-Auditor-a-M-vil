package v0;

import android.os.Parcel;
/* loaded from: classes.dex */
public final class l extends w0.a {
    public final u0.a e(u0.b bVar, String str, int i5) {
        Parcel c = c();
        x0.b.c(c, bVar);
        c.writeString(str);
        c.writeInt(i5);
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
        Parcel a6 = a(c, 8);
        u0.a b6 = u0.b.b(a6.readStrongBinder());
        a6.recycle();
        return b6;
    }

    public final u0.a g(u0.b bVar, String str, int i5) {
        Parcel c = c();
        x0.b.c(c, bVar);
        c.writeString(str);
        c.writeInt(i5);
        Parcel a6 = a(c, 4);
        u0.a b6 = u0.b.b(a6.readStrongBinder());
        a6.recycle();
        return b6;
    }

    public final u0.a h(u0.b bVar, String str, boolean z5, long j5) {
        Parcel c = c();
        x0.b.c(c, bVar);
        c.writeString(str);
        c.writeInt(z5 ? 1 : 0);
        c.writeLong(j5);
        Parcel a6 = a(c, 7);
        u0.a b6 = u0.b.b(a6.readStrongBinder());
        a6.recycle();
        return b6;
    }
}
