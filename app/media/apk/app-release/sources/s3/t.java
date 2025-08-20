package s3;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class t implements u {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f2858a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2859b;
    public boolean c;

    public t(b1.n nVar, boolean z5) {
        this.f2858a = new WeakReference(nVar);
        this.c = z5;
        this.f2859b = nVar.a();
    }

    @Override // s3.u
    public final void a(float f6) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        nVar.i(f6);
    }

    @Override // s3.u
    public final void b(boolean z5) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            aVar.d(c, 14);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void c(boolean z5) {
        if (((b1.n) this.f2858a.get()) == null) {
            return;
        }
        this.c = z5;
    }

    @Override // s3.u
    public final void d(float f6, float f7) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            c.writeFloat(f6);
            c.writeFloat(f7);
            aVar.d(c, 19);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void e(float f6) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            c.writeFloat(f6);
            aVar.d(c, 25);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void f(boolean z5) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            aVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void g(boolean z5) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            aVar.d(c, 20);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void h(float f6, float f7) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            c.writeFloat(f6);
            c.writeFloat(f7);
            aVar.d(c, 24);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void i(float f6) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            Parcel c = aVar.c();
            c.writeFloat(f6);
            aVar.d(c, 22);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.u
    public final void j(LatLng latLng) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        nVar.f(latLng);
    }

    @Override // s3.u
    public final void k(b1.b bVar) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        nVar.e(bVar);
    }

    @Override // s3.u
    public final void l(String str, String str2) {
        b1.n nVar = (b1.n) this.f2858a.get();
        if (nVar == null) {
            return;
        }
        nVar.h(str);
        nVar.g(str2);
    }
}
