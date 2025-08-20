package a1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;
/* loaded from: classes.dex */
public final class n extends w0.a {
    /* JADX WARN: Multi-variable type inference failed */
    public final h e() {
        h aVar;
        Parcel b6 = b(c(), 4);
        IBinder readStrongBinder = b6.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof h) {
                aVar = (h) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 2);
            }
        }
        b6.recycle();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q f(u0.b bVar, GoogleMapOptions googleMapOptions) {
        q aVar;
        Parcel c = c();
        y0.p.d(c, bVar);
        y0.p.c(c, googleMapOptions);
        Parcel b6 = b(c, 3);
        IBinder readStrongBinder = b6.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof q) {
                aVar = (q) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 2);
            }
        }
        b6.recycle();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [y0.s] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final y0.s g() {
        y0.s aVar;
        Parcel b6 = b(c(), 5);
        IBinder readStrongBinder = b6.readStrongBinder();
        int i5 = y0.r.f4253b;
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof y0.s) {
                aVar = (y0.s) queryLocalInterface;
            } else {
                aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 2);
            }
        }
        b6.recycle();
        return aVar;
    }
}
