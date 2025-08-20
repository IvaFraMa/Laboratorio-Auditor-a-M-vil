package a1;

import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import androidx.lifecycle.l0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s3.e2;
import s3.n1;
import s3.z1;
/* loaded from: classes.dex */
public abstract class e extends x0.a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [r2.b, g.k, java.lang.Object] */
    @Override // x0.a
    public final boolean a(int i5, Parcel parcel, Parcel parcel2) {
        o oVar;
        if (i5 != 1) {
            return false;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            oVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
            if (queryLocalInterface instanceof o) {
                oVar = (o) queryLocalInterface;
            } else {
                oVar = new w0.a(readStrongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 2);
            }
        }
        y0.p.b(parcel);
        z0.m mVar = new z0.m(oVar);
        s3.i iVar = ((z0.r) this).f4406b;
        iVar.f2732f = mVar;
        boolean z5 = iVar.f2737k;
        try {
            o oVar2 = mVar.f4398a;
            Parcel c = oVar2.c();
            c.writeInt(z5 ? 1 : 0);
            Parcel b6 = oVar2.b(c, 20);
            b6.readInt();
            b6.recycle();
            iVar.f2732f.e(iVar.f2738l);
            z0.m mVar2 = iVar.f2732f;
            boolean z6 = iVar.f2739m;
            mVar2.getClass();
            try {
                o oVar3 = mVar2.f4398a;
                Parcel c6 = oVar3.c();
                c6.writeInt(z6 ? 1 : 0);
                oVar3.d(c6, 41);
                z0.n nVar = iVar.f2731e;
                if (nVar != null) {
                    TextureView O = s3.i.O(nVar);
                    if (O == null) {
                        Log.i("GoogleMapController", "No TextureView found. Likely using the LEGACY renderer.");
                    } else {
                        Log.i("GoogleMapController", "Installing custom TextureView driven invalidator.");
                        O.setSurfaceTextureListener(new s3.h(O.getSurfaceTextureListener(), iVar.f2731e));
                    }
                }
                z1 z1Var = iVar.p;
                if (z1Var != null) {
                    z1Var.d();
                    iVar.p = null;
                }
                iVar.b0(iVar);
                ?? obj = new Object();
                obj.f1308b = new HashMap();
                obj.c = new HashMap();
                obj.f1307a = mVar;
                new Handler(Looper.getMainLooper()).post(new q.i(5, obj));
                iVar.A = obj;
                iVar.B = new r2.a(obj);
                iVar.i0();
                r2.a aVar = iVar.B;
                s3.v vVar = iVar.f2744s;
                vVar.f2871e = aVar;
                r2.b bVar = iVar.A;
                s3.f fVar = iVar.f2745t;
                fVar.f2688d = bVar;
                fVar.f2689e = mVar;
                s3.d dVar = iVar.f2746u;
                switch (dVar.f2669a) {
                    case 0:
                        dVar.f2673f = mVar;
                        break;
                    default:
                        dVar.f2673f = mVar;
                        break;
                }
                e2 e2Var = iVar.f2747v;
                e2Var.f2683d = mVar;
                s3.d dVar2 = iVar.f2748w;
                switch (dVar2.f2669a) {
                    case 0:
                        dVar2.f2673f = mVar;
                        break;
                    default:
                        dVar2.f2673f = mVar;
                        break;
                }
                f.e eVar = iVar.f2749x;
                eVar.c = mVar;
                l0 l0Var = iVar.f2750y;
                l0Var.c = mVar;
                s3.p pVar = iVar.f2751z;
                pVar.f2819d = mVar;
                if (iVar.f2732f == null) {
                    Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                } else {
                    aVar.f2628e = iVar;
                    aVar.f2629f = iVar;
                    aVar.c = iVar;
                }
                iVar.a0(iVar);
                if (iVar.f2732f == null) {
                    Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                } else {
                    fVar.f2691g = iVar;
                }
                List list = iVar.D;
                if (list != null) {
                    fVar.a(list);
                }
                List<n1> list2 = iVar.C;
                if (list2 != null) {
                    vVar.getClass();
                    for (n1 n1Var : list2) {
                        vVar.a(n1Var);
                    }
                }
                List list3 = iVar.E;
                if (list3 != null) {
                    dVar.b(list3);
                }
                List list4 = iVar.F;
                if (list4 != null) {
                    e2Var.a(list4);
                }
                List list5 = iVar.G;
                if (list5 != null) {
                    dVar2.a(list5);
                }
                List list6 = iVar.H;
                if (list6 != null) {
                    eVar.m(list6);
                }
                List list7 = iVar.I;
                if (list7 != null) {
                    l0Var.D(list7);
                }
                List list8 = iVar.J;
                if (list8 != null) {
                    pVar.a(list8);
                }
                ArrayList arrayList = iVar.M;
                if (arrayList != null && arrayList.size() == 4) {
                    iVar.b(((Float) iVar.M.get(0)).floatValue(), ((Float) iVar.M.get(1)).floatValue(), ((Float) iVar.M.get(2)).floatValue(), ((Float) iVar.M.get(3)).floatValue());
                }
                String str = iVar.K;
                if (str != null) {
                    iVar.g0(str);
                    iVar.K = null;
                }
                parcel2.writeNoException();
                return true;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }
}
