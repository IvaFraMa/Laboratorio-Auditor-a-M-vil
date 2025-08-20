package s3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2669a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2670b;
    public final HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final f.e f2671d;

    /* renamed from: e  reason: collision with root package name */
    public final float f2672e;

    /* renamed from: f  reason: collision with root package name */
    public z0.m f2673f;

    public d(f.e eVar, float f6, int i5) {
        this.f2669a = i5;
        if (i5 != 1) {
            this.f2670b = new HashMap();
            this.c = new HashMap();
            this.f2671d = eVar;
            this.f2672e = f6;
            return;
        }
        this.f2670b = new HashMap();
        this.c = new HashMap();
        this.f2671d = eVar;
        this.f2672e = f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [y0.v] */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final void a(List list) {
        boolean z5;
        y0.v aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f6 = this.f2672e;
            a aVar2 = new a(f6, 0);
            String z6 = z3.d.z((x0) it.next(), aVar2);
            b1.f fVar = (b1.f) aVar2.f2643d;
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
            z0.m mVar = this.f2673f;
            mVar.getClass();
            try {
                t0.a.j(fVar, "CircleOptions must not be null.");
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                y0.p.c(c, fVar);
                Parcel b6 = oVar.b(c, 35);
                IBinder readStrongBinder = b6.readStrongBinder();
                int i5 = y0.u.f4254b;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                    if (queryLocalInterface instanceof y0.v) {
                        aVar = (y0.v) queryLocalInterface;
                    } else {
                        aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", 2);
                    }
                }
                b6.recycle();
                b1.e eVar = new b1.e(aVar);
                this.f2670b.put(z6, new b(eVar, z5, f6));
                this.c.put(eVar.a(), z6);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [y0.f] */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final void b(List list) {
        boolean z5;
        y0.f aVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f6 = this.f2672e;
            a aVar2 = new a(f6, 1);
            String E = z3.d.E((r1) it.next(), aVar2);
            b1.r rVar = (b1.r) aVar2.f2643d;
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
            z0.m mVar = this.f2673f;
            mVar.getClass();
            try {
                t0.a.j(rVar, "PolygonOptions must not be null");
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                y0.p.c(c, rVar);
                Parcel b6 = oVar.b(c, 10);
                IBinder readStrongBinder = b6.readStrongBinder();
                int i5 = y0.e.f4248b;
                if (readStrongBinder == null) {
                    aVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                    if (queryLocalInterface instanceof y0.f) {
                        aVar = (y0.f) queryLocalInterface;
                    } else {
                        aVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 2);
                    }
                }
                b6.recycle();
                b1.q qVar = new b1.q(aVar);
                this.f2670b.put(E, new a2(qVar, z5, f6));
                this.c.put(qVar.a(), E);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }
}
