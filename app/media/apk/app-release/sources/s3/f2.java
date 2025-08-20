package s3;

import android.os.Parcel;
import android.os.RemoteException;
/* loaded from: classes.dex */
public final class f2 implements g2 {

    /* renamed from: a  reason: collision with root package name */
    public final b1.y f2695a;

    public f2(b1.y yVar) {
        this.f2695a = yVar;
    }

    @Override // s3.g2
    public final void a(float f6) {
        b1.y yVar = this.f2695a;
        yVar.getClass();
        try {
            y0.j jVar = (y0.j) yVar.f397a;
            Parcel c = jVar.c();
            c.writeFloat(f6);
            jVar.d(c, 4);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.g2
    public final void b(boolean z5) {
        b1.y yVar = this.f2695a;
        yVar.getClass();
        try {
            y0.j jVar = (y0.j) yVar.f397a;
            Parcel c = jVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            jVar.d(c, 6);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.g2
    public final void c(float f6) {
        b1.y yVar = this.f2695a;
        yVar.getClass();
        try {
            y0.j jVar = (y0.j) yVar.f397a;
            Parcel c = jVar.c();
            c.writeFloat(f6);
            jVar.d(c, 12);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.g2
    public final void j(boolean z5) {
        b1.y yVar = this.f2695a;
        yVar.getClass();
        try {
            y0.j jVar = (y0.j) yVar.f397a;
            Parcel c = jVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            jVar.d(c, 10);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
