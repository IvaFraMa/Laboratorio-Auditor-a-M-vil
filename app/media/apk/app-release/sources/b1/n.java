package b1;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public final y0.c f348a;

    public n(y0.c cVar) {
        if (cVar != null) {
            this.f348a = cVar;
            return;
        }
        throw new NullPointerException("null reference");
    }

    public final String a() {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel b6 = aVar.b(aVar.c(), 2);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final LatLng b() {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel b6 = aVar.b(aVar.c(), 4);
            LatLng latLng = (LatLng) y0.p.a(b6, LatLng.CREATOR);
            b6.recycle();
            return latLng;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final String c() {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel b6 = aVar.b(aVar.c(), 6);
            String readString = b6.readString();
            b6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean d() {
        boolean z5;
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel b6 = aVar.b(aVar.c(), 13);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return z5;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void e(b bVar) {
        y0.c cVar = this.f348a;
        try {
            u0.a aVar = bVar.f311a;
            y0.a aVar2 = (y0.a) cVar;
            Parcel c = aVar2.c();
            y0.p.d(c, aVar);
            aVar2.d(c, 18);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean equals(Object obj) {
        boolean z5 = false;
        if (!(obj instanceof n)) {
            return false;
        }
        try {
            y0.c cVar = this.f348a;
            y0.c cVar2 = ((n) obj).f348a;
            y0.a aVar = (y0.a) cVar;
            Parcel c = aVar.c();
            y0.p.d(c, cVar2);
            Parcel b6 = aVar.b(c, 16);
            if (b6.readInt() != 0) {
                z5 = true;
            }
            b6.recycle();
            return z5;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void f(LatLng latLng) {
        if (latLng != null) {
            try {
                y0.a aVar = (y0.a) this.f348a;
                Parcel c = aVar.c();
                y0.p.c(c, latLng);
                aVar.d(c, 3);
                return;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public final void g(String str) {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel c = aVar.c();
            c.writeString(str);
            aVar.d(c, 7);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void h(String str) {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel c = aVar.c();
            c.writeString(str);
            aVar.d(c, 5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final int hashCode() {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel b6 = aVar.b(aVar.c(), 17);
            int readInt = b6.readInt();
            b6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void i(float f6) {
        try {
            y0.a aVar = (y0.a) this.f348a;
            Parcel c = aVar.c();
            c.writeFloat(f6);
            aVar.d(c, 27);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void j() {
        try {
            y0.a aVar = (y0.a) this.f348a;
            aVar.d(aVar.c(), 11);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
