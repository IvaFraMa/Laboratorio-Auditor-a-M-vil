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
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2817a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2818b;
    public final f.e c;

    /* renamed from: d  reason: collision with root package name */
    public z0.m f2819d;

    /* renamed from: e  reason: collision with root package name */
    public final AssetManager f2820e;

    /* renamed from: f  reason: collision with root package name */
    public final float f2821f;

    /* renamed from: g  reason: collision with root package name */
    public final v0.j f2822g;

    public p(f.e eVar, AssetManager assetManager, float f6) {
        v0.j jVar = new v0.j(26, 0);
        this.f2817a = new HashMap();
        this.f2818b = new HashMap();
        this.c = eVar;
        this.f2820e = assetManager;
        this.f2821f = f6;
        this.f2822g = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [y0.y] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void a(List list) {
        y0.y yVar;
        boolean z5;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            l0.j jVar = new l0.j(25);
            String A = z3.d.A(c1Var, jVar, this.f2820e, this.f2821f, this.f2822g);
            b1.k kVar = (b1.k) jVar.f1897b;
            z0.m mVar = this.f2819d;
            mVar.getClass();
            try {
                t0.a.j(kVar, "GroundOverlayOptions must not be null.");
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                y0.p.c(c, kVar);
                Parcel b6 = oVar.b(c, 12);
                IBinder readStrongBinder = b6.readStrongBinder();
                int i5 = y0.x.f4255b;
                b1.j jVar2 = null;
                if (readStrongBinder == null) {
                    yVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                    if (queryLocalInterface instanceof y0.y) {
                        yVar = (y0.y) queryLocalInterface;
                    } else {
                        yVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 2);
                    }
                }
                b6.recycle();
                if (yVar != 0) {
                    jVar2 = new b1.j(yVar);
                }
                if (jVar2 != null) {
                    if (c1Var.f2658d != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.f2817a.put(A, new n(jVar2, z5));
                    this.f2818b.put(jVar2.b(), A);
                }
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }
}
