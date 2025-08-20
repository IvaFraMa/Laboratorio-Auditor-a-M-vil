package b1;

import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final y0.v f320a;

    public e(y0.v vVar) {
        if (vVar != null) {
            this.f320a = vVar;
            return;
        }
        throw new NullPointerException("null reference");
    }

    public final String a() {
        try {
            y0.t tVar = (y0.t) this.f320a;
            Parcel b6 = tVar.b(tVar.c(), 2);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof e)) {
            return false;
        }
        try {
            y0.v vVar = this.f320a;
            y0.v vVar2 = ((e) obj).f320a;
            y0.t tVar = (y0.t) vVar;
            Parcel c = tVar.c();
            y0.p.d(c, vVar2);
            Parcel b6 = tVar.b(c, 17);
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
            y0.t tVar = (y0.t) this.f320a;
            Parcel b6 = tVar.b(tVar.c(), 18);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
