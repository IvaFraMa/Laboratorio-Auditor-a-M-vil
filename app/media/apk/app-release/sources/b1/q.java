package b1;

import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final y0.f f367a;

    public q(y0.f fVar) {
        if (fVar != null) {
            this.f367a = fVar;
            return;
        }
        throw new NullPointerException("null reference");
    }

    public final String a() {
        try {
            y0.d dVar = (y0.d) this.f367a;
            Parcel b6 = dVar.b(dVar.c(), 2);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof q)) {
            return false;
        }
        try {
            y0.f fVar = this.f367a;
            y0.f fVar2 = ((q) obj).f367a;
            y0.d dVar = (y0.d) fVar;
            Parcel c = dVar.c();
            y0.p.d(c, fVar2);
            Parcel b6 = dVar.b(c, 19);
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
            y0.d dVar = (y0.d) this.f367a;
            Parcel b6 = dVar.b(dVar.c(), 20);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
