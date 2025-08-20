package a1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.a2;
import s3.c0;
import s3.z;
import z0.a0;
/* loaded from: classes.dex */
public abstract class i extends x0.a {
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
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
            if (queryLocalInterface instanceof y0.f) {
                aVar = (y0.f) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 2);
            }
        }
        y0.p.b(parcel);
        a0 a0Var = (a0) this;
        if (aVar != null) {
            s3.i iVar = (s3.i) a0Var.f4391b;
            iVar.getClass();
            try {
                y0.d dVar = (y0.d) aVar;
                Parcel b6 = dVar.b(dVar.c(), 2);
                String readString = b6.readString();
                b6.recycle();
                s3.d dVar2 = iVar.f2746u;
                String str = (String) dVar2.c.get(readString);
                if (str != null) {
                    v0.j jVar = new v0.j(28, 0);
                    StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap");
                    f.e eVar = dVar2.f2671d;
                    sb.append((String) eVar.c);
                    String sb2 = sb.toString();
                    new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new z(jVar, sb2, 11));
                    a2 a2Var = (a2) dVar2.f2670b.get(str);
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
