package s3;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class a2 implements b2 {

    /* renamed from: a  reason: collision with root package name */
    public final b1.q f2648a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2649b;
    public final float c;

    public a2(b1.q qVar, boolean z5, float f6) {
        this.f2648a = qVar;
        this.c = f6;
        this.f2649b = qVar.a();
    }

    @Override // s3.b2, s3.d2
    public final void a(float f6) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeFloat(f6);
            dVar.d(c, 13);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2, s3.d2
    public final void b(boolean z5) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            dVar.d(c, 15);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2, s3.d2
    public final void c(boolean z5) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            dVar.d(c, 21);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2
    public final void d(int i5) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeInt(i5);
            dVar.d(c, 9);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2, s3.d2
    public final void e(boolean z5) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            dVar.d(c, 17);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2, s3.d2
    public final void f(ArrayList arrayList) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeTypedList(arrayList);
            dVar.d(c, 3);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2
    public final void g(int i5) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeInt(i5);
            dVar.d(c, 11);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2
    public final void h(float f6) {
        float f7 = f6 * this.c;
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeFloat(f7);
            dVar.d(c, 7);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.b2
    public final void k(ArrayList arrayList) {
        b1.q qVar = this.f2648a;
        qVar.getClass();
        try {
            y0.d dVar = (y0.d) qVar.f367a;
            Parcel c = dVar.c();
            c.writeList(arrayList);
            dVar.d(c, 5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
