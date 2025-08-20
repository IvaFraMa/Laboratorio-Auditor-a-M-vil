package s3;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final b1.e f2650a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2651b;
    public final float c;

    public b(b1.e eVar, boolean z5, float f6) {
        this.f2650a = eVar;
        this.c = f6;
        this.f2651b = eVar.a();
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void a(float f6) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            c.writeFloat(f6);
            tVar.d(c, 13);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void b(boolean z5) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            tVar.d(c, 15);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void c(boolean z5) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            tVar.d(c, 19);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c, s3.b2
    public final void d(int i5) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            c.writeInt(i5);
            tVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c, s3.b2
    public final void g(int i5) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            c.writeInt(i5);
            tVar.d(c, 11);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c, s3.b2
    public final void h(float f6) {
        float f7 = f6 * this.c;
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            c.writeFloat(f7);
            tVar.d(c, 7);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c
    public final void l(double d6) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            c.writeDouble(d6);
            tVar.d(c, 5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.c
    public final void m(LatLng latLng) {
        b1.e eVar = this.f2650a;
        eVar.getClass();
        try {
            y0.t tVar = (y0.t) eVar.f320a;
            Parcel c = tVar.c();
            y0.p.c(c, latLng);
            tVar.d(c, 3);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
