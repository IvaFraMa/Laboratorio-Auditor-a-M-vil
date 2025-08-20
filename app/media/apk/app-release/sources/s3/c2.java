package s3;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class c2 implements d2 {

    /* renamed from: a  reason: collision with root package name */
    public final b1.s f2667a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2668b;
    public final float c;

    public c2(b1.s sVar, boolean z5, float f6) {
        this.f2667a = sVar;
        this.c = f6;
        this.f2668b = sVar.a();
    }

    @Override // s3.d2
    public final void a(float f6) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeFloat(f6);
            gVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void b(boolean z5) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            gVar.d(c, 11);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void c(boolean z5) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            gVar.d(c, 17);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void e(boolean z5) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            gVar.d(c, 13);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void f(ArrayList arrayList) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeTypedList(arrayList);
            gVar.d(c, 3);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void i(ArrayList arrayList) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeTypedList(arrayList);
            gVar.d(c, 25);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void j(b1.d dVar) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            y0.p.c(c, dVar);
            gVar.d(c, 19);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void n(int i5) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeInt(i5);
            gVar.d(c, 7);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void o(b1.d dVar) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            y0.p.c(c, dVar);
            gVar.d(c, 21);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void p(int i5) {
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeInt(i5);
            gVar.d(c, 23);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.d2
    public final void q(float f6) {
        float f7 = f6 * this.c;
        b1.s sVar = this.f2667a;
        sVar.getClass();
        try {
            y0.g gVar = (y0.g) sVar.f378a;
            Parcel c = gVar.c();
            c.writeFloat(f7);
            gVar.d(c, 5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
