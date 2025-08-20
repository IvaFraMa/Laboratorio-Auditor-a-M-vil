package a1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.c0;
import s3.c2;
import s3.e2;
import s3.z;
import z0.b0;
/* loaded from: classes.dex */
public abstract class j extends x0.a {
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
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
            if (queryLocalInterface instanceof y0.i) {
                aVar = (y0.i) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 2);
            }
        }
        y0.p.b(parcel);
        b0 b0Var = (b0) this;
        if (aVar != null) {
            s3.i iVar = (s3.i) b0Var.f4392b;
            iVar.getClass();
            try {
                y0.g gVar = (y0.g) aVar;
                Parcel b6 = gVar.b(gVar.c(), 2);
                String readString = b6.readString();
                b6.recycle();
                e2 e2Var = iVar.f2747v;
                String str = (String) e2Var.f2682b.get(readString);
                if (str != null) {
                    v0.j jVar = new v0.j(28, 0);
                    StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap");
                    f.e eVar = e2Var.c;
                    sb.append((String) eVar.c);
                    String sb2 = sb.toString();
                    new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new z(jVar, sb2, 10));
                    c2 c2Var = (c2) e2Var.f2681a.get(str);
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
