package s3;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
/* loaded from: classes.dex */
public final class n implements o {

    /* renamed from: a  reason: collision with root package name */
    public final b1.j f2799a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2800b;
    public final boolean c;

    public n(b1.j jVar, boolean z5) {
        this.f2799a = jVar;
        this.f2800b = jVar.b();
        this.c = z5;
    }

    @Override // s3.o, s3.g2
    public final void a(float f6) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            c.writeFloat(f6);
            wVar.d(c, 13);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o, s3.g2
    public final void b(boolean z5) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            wVar.d(c, 15);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o, s3.g2
    public final void c(float f6) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            c.writeFloat(f6);
            wVar.d(c, 17);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o
    public final void d(float f6, float f7) {
    }

    @Override // s3.o
    public final void e(b1.b bVar) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            u0.a aVar = bVar.f311a;
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            y0.p.d(c, aVar);
            wVar.d(c, 21);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o
    public final void h(boolean z5) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            wVar.d(c, 22);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o
    public final void i(LatLng latLng, Float f6, Float f7) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        y0.y yVar = jVar.f333a;
        try {
            y0.w wVar = (y0.w) yVar;
            Parcel c = wVar.c();
            y0.p.c(c, latLng);
            wVar.d(c, 3);
            float floatValue = f6.floatValue();
            if (f7 == null) {
                try {
                    y0.w wVar2 = (y0.w) yVar;
                    Parcel c6 = wVar2.c();
                    c6.writeFloat(floatValue);
                    wVar2.d(c6, 5);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
            float floatValue2 = f7.floatValue();
            try {
                y0.w wVar3 = (y0.w) yVar;
                Parcel c7 = wVar3.c();
                c7.writeFloat(floatValue);
                c7.writeFloat(floatValue2);
                wVar3.d(c7, 6);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        } catch (RemoteException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // s3.o
    public final void k(float f6) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            c.writeFloat(f6);
            wVar.d(c, 11);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.o
    public final void o(LatLngBounds latLngBounds) {
        b1.j jVar = this.f2799a;
        jVar.getClass();
        try {
            y0.w wVar = (y0.w) jVar.f333a;
            Parcel c = wVar.c();
            y0.p.c(c, latLngBounds);
            wVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
