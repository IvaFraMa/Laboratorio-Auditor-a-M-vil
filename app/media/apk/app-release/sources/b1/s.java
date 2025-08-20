package b1;

import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final y0.i f378a;

    public s(y0.i iVar) {
        if (iVar != null) {
            this.f378a = iVar;
            return;
        }
        throw new NullPointerException("null reference");
    }

    public final String a() {
        try {
            y0.g gVar = (y0.g) this.f378a;
            Parcel b6 = gVar.b(gVar.c(), 2);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof s)) {
            return false;
        }
        try {
            y0.i iVar = this.f378a;
            y0.i iVar2 = ((s) obj).f378a;
            y0.g gVar = (y0.g) iVar;
            Parcel c = gVar.c();
            y0.p.d(c, iVar2);
            Parcel b6 = gVar.b(c, 15);
            if (b6.readInt() != 0) {
                z5 = true;
            }
            b6.recycle();
            return z5;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final int hashCode() {
        try {
            y0.g gVar = (y0.g) this.f378a;
            Parcel b6 = gVar.b(gVar.c(), 16);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
