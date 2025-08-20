package a1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.c0;
import z0.z;
/* loaded from: classes.dex */
public abstract class u extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        IInterface aVar;
        if (i5 != 1) {
            return false;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
            if (queryLocalInterface instanceof y0.v) {
                aVar = (y0.v) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", 2);
            }
        }
        y0.p.b(parcel);
        z zVar = (z) this;
        if (aVar != null) {
            s3.i iVar = (s3.i) zVar.f4422b;
            iVar.getClass();
            try {
                y0.t tVar = (y0.t) aVar;
                Parcel b6 = tVar.b(tVar.c(), 2);
                String readString = b6.readString();
                b6.recycle();
                s3.d dVar = iVar.f2748w;
                String str = (String) dVar.c.get(readString);
                if (str != null) {
                    v0.j jVar = new v0.j(28, 0);
                    StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap");
                    f.e eVar = dVar.f2671d;
                    sb.append((String) eVar.c);
                    String sb2 = sb.toString();
                    new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new s3.z(jVar, sb2, 4));
                    s3.b bVar = (s3.b) dVar.f2670b.get(str);
                }
                parcel2.writeNoException();
                return true;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new NullPointerException("null reference");
    }
}
