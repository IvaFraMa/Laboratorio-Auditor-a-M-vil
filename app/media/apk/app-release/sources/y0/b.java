package y0;

import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public abstract class b extends x0.a implements c {
    /* JADX WARN: Type inference failed for: r1v1, types: [w0.a, y0.c] */
    public static c b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        if (queryLocalInterface instanceof c) {
            return (c) queryLocalInterface;
        }
        return new w0.a(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 2);
    }
}
