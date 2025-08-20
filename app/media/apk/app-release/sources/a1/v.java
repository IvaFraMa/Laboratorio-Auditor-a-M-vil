package a1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import s3.c0;
import s3.z;
import y0.w;
import y0.y;
/* loaded from: classes.dex */
public abstract class v extends x0.a {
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
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
            if (queryLocalInterface instanceof y) {
                aVar = (y) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 2);
            }
        }
        y0.p.b(parcel);
        z0.y yVar = (z0.y) this;
        if (aVar != null) {
            s3.i iVar = (s3.i) yVar.f4421b;
            iVar.getClass();
            try {
                w wVar = (w) aVar;
                Parcel b6 = wVar.b(wVar.c(), 2);
                String readString = b6.readString();
                b6.recycle();
                s3.p pVar = iVar.f2751z;
                String str = (String) pVar.f2818b.get(readString);
                if (str != null) {
                    v0.j jVar = new v0.j(28, 0);
                    StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap");
                    f.e eVar = pVar.c;
                    sb.append((String) eVar.c);
                    String sb2 = sb.toString();
                    new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new z(jVar, sb2, 8));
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
