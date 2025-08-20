package b1;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final y0.y f333a;

    public j(y0.y yVar) {
        this.f333a = yVar;
    }

    public final LatLngBounds a() {
        try {
            y0.w wVar = (y0.w) this.f333a;
            Parcel b6 = wVar.b(wVar.c(), 10);
            LatLngBounds latLngBounds = (LatLngBounds) y0.p.a(b6, LatLngBounds.CREATOR);
            b6.recycle();
            return latLngBounds;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final String b() {
        try {
            y0.w wVar = (y0.w) this.f333a;
            Parcel b6 = wVar.b(wVar.c(), 2);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final LatLng c() {
        try {
            y0.w wVar = (y0.w) this.f333a;
            Parcel b6 = wVar.b(wVar.c(), 4);
            LatLng latLng = (LatLng) y0.p.a(b6, LatLng.CREATOR);
            b6.recycle();
            return latLng;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof j)) {
            return false;
        }
        try {
            y0.y yVar = this.f333a;
            y0.y yVar2 = ((j) obj).f333a;
            y0.w wVar = (y0.w) yVar;
            Parcel c = wVar.c();
            y0.p.d(c, yVar2);
            Parcel b6 = wVar.b(c, 19);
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
            y0.w wVar = (y0.w) this.f333a;
            Parcel b6 = wVar.b(wVar.c(), 20);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
