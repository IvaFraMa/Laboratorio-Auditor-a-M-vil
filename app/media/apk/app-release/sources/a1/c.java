package a1;

import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.c0;
import s3.g1;
import s3.z;
import z0.g0;
/* loaded from: classes.dex */
public abstract class c extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        y0.p.b(parcel);
        s3.i iVar = (s3.i) ((g0) this).f4397b;
        iVar.getClass();
        g1 M = z3.d.M((LatLng) y0.p.a(parcel, LatLng.CREATOR));
        v0.j jVar = new v0.j(28, 0);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap");
        f.e eVar = iVar.f2729b;
        sb.append((String) eVar.c);
        String sb2 = sb.toString();
        new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(M)), new z(jVar, sb2, 6));
        parcel2.writeNoException();
        return true;
    }
}
