package s3;

import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class e2 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2681a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2682b = new HashMap();
    public final f.e c;

    /* renamed from: d  reason: collision with root package name */
    public z0.m f2683d;

    /* renamed from: e  reason: collision with root package name */
    public final float f2684e;

    /* renamed from: f  reason: collision with root package name */
    public final AssetManager f2685f;

    public e2(f.e eVar, AssetManager assetManager, float f6) {
        this.f2685f = assetManager;
        this.c = eVar;
        this.f2684e = f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [y0.i] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void a(List list) {
        boolean z5;
        y0.i aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f6 = this.f2684e;
            a aVar2 = new a(f6, 2);
            String F = z3.d.F((s1) it.next(), aVar2, this.f2685f, f6);
            b1.t tVar = (b1.t) aVar2.f2643d;
            switch (aVar2.f2641a) {
                case 0:
                    z5 = aVar2.c;
                    break;
                case 1:
                    z5 = aVar2.c;
                    break;
                default:
                    z5 = aVar2.c;
                    break;
            }
            z0.m mVar = this.f2683d;
            mVar.getClass();
            try {
                t0.a.j(tVar, "PolylineOptions must not be null");
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                y0.p.c(c, tVar);
                Parcel b6 = oVar.b(c, 9);
                IBinder readStrongBinder = b6.readStrongBinder();
                int i5 = y0.h.f4249b;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                    if (queryLocalInterface instanceof y0.i) {
                        aVar = (y0.i) queryLocalInterface;
                    } else {
                        aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 2);
                    }
                }
                b6.recycle();
                b1.s sVar = new b1.s(aVar);
                this.f2681a.put(F, new c2(sVar, z5, f6));
                this.f2682b.put(sVar.a(), F);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }
}
