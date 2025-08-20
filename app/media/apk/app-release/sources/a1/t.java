package a1;

import android.os.Parcel;
import q.w;
import s3.c0;
import s3.z;
import z0.d0;
/* loaded from: classes.dex */
public abstract class t extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        parcel.readInt();
        y0.p.b(parcel);
        s3.i iVar = (s3.i) ((d0) this).f4394b;
        iVar.getClass();
        v0.j jVar = new v0.j(28, 0);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted");
        f.e eVar = iVar.f2729b;
        sb.append((String) eVar.c);
        String sb2 = sb.toString();
        new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(null, new z(jVar, sb2, 12));
        parcel2.writeNoException();
        return true;
    }
}
