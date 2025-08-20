package z0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final a1.o f4398a;

    /* renamed from: b  reason: collision with root package name */
    public l0.j f4399b;

    public m(a1.o oVar) {
        new HashMap();
        new HashMap();
        if (oVar != null) {
            this.f4398a = oVar;
            return;
        }
        throw new NullPointerException("null reference");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [y0.l] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final b1.y a(b1.z zVar) {
        y0.l lVar;
        try {
            if (zVar != null) {
                a1.o oVar = this.f4398a;
                Parcel c = oVar.c();
                y0.p.c(c, zVar);
                Parcel b6 = oVar.b(c, 13);
                IBinder readStrongBinder = b6.readStrongBinder();
                int i5 = y0.k.f4250b;
                if (readStrongBinder == null) {
                    lVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
                    if (queryLocalInterface instanceof y0.l) {
                        lVar = (y0.l) queryLocalInterface;
                    } else {
                        lVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate", 2);
                    }
                }
                b6.recycle();
                if (lVar == 0) {
                    return null;
                }
                return new b1.y(lVar);
            }
            throw new NullPointerException("TileOverlayOptions must not be null.");
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final CameraPosition b() {
        try {
            a1.o oVar = this.f4398a;
            Parcel b6 = oVar.b(oVar.c(), 1);
            CameraPosition cameraPosition = (CameraPosition) y0.p.a(b6, CameraPosition.CREATOR);
            b6.recycle();
            return cameraPosition;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final o.a0 c() {
        w0.a aVar;
        try {
            a1.o oVar = this.f4398a;
            Parcel b6 = oVar.b(oVar.c(), 26);
            IBinder readStrongBinder = b6.readStrongBinder();
            if (readStrongBinder == null) {
                aVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
                if (queryLocalInterface instanceof a1.k) {
                    aVar = (a1.k) queryLocalInterface;
                } else {
                    aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.internal.IProjectionDelegate", 2);
                }
            }
            b6.recycle();
            return new o.a0(3, aVar);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final l0.j d() {
        w0.a aVar;
        try {
            if (this.f4399b == null) {
                a1.o oVar = this.f4398a;
                Parcel b6 = oVar.b(oVar.c(), 25);
                IBinder readStrongBinder = b6.readStrongBinder();
                if (readStrongBinder == null) {
                    aVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof a1.m) {
                        aVar = (a1.m) queryLocalInterface;
                    } else {
                        aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 2);
                    }
                }
                b6.recycle();
                this.f4399b = new l0.j(7, aVar);
            }
            return this.f4399b;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void e(boolean z5) {
        try {
            a1.o oVar = this.f4398a;
            Parcel c = oVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            oVar.d(c, 18);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }
}
