package a1;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.c0;
import s3.k0;
import s3.z;
import z0.e0;
/* loaded from: classes.dex */
public abstract class s extends x0.a {
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        s3.i iVar = (s3.i) ((e0) this).f4395b;
        if (iVar.f2733g) {
            k0 f6 = z3.d.f(iVar.f2732f.b());
            v0.j jVar = new v0.j(28, 0);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove");
            f.e eVar = iVar.f2729b;
            sb.append((String) eVar.c);
            String sb2 = sb.toString();
            new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(f6)), new z(jVar, sb2, 5));
        }
        parcel2.writeNoException();
        return true;
    }
}
