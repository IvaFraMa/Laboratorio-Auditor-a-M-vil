package b1;

import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final y0.l f397a;

    public y(y0.l lVar) {
        this.f397a = lVar;
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof y)) {
            return false;
        }
        try {
            y0.l lVar = this.f397a;
            y0.l lVar2 = ((y) obj).f397a;
            y0.j jVar = (y0.j) lVar;
            Parcel c = jVar.c();
            y0.p.d(c, lVar2);
            Parcel b6 = jVar.b(c, 8);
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
            y0.j jVar = (y0.j) this.f397a;
            Parcel b6 = jVar.b(jVar.c(), 9);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
