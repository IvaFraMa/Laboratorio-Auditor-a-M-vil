package r2;

import android.os.Parcel;
import android.os.RemoteException;
import b1.n;
import b1.o;
import g.k;
import java.util.LinkedHashSet;
import java.util.Map;
import y0.c;
import y0.p;
import z0.e;
import z0.f;
import z0.i;
import z0.j;
import z0.m;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f2625a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2626b;
    public e c;

    /* renamed from: d  reason: collision with root package name */
    public f f2627d;

    /* renamed from: e  reason: collision with root package name */
    public i f2628e;

    /* renamed from: f  reason: collision with root package name */
    public j f2629f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ b f2630g;

    public a(b bVar) {
        this.f2630g = bVar;
        this.f2626b = bVar;
    }

    public final n a(o oVar) {
        n nVar;
        m mVar = (m) this.f2630g.f1307a;
        mVar.getClass();
        try {
            if (oVar != null) {
                a1.o oVar2 = mVar.f4398a;
                Parcel c = oVar2.c();
                p.c(c, oVar);
                Parcel b6 = oVar2.b(c, 11);
                c b7 = y0.b.b(b6.readStrongBinder());
                b6.recycle();
                if (b7 != null) {
                    if (oVar.f363s == 1) {
                        nVar = new n(b7);
                    } else {
                        nVar = new n(b7);
                    }
                } else {
                    nVar = null;
                }
                this.f2625a.add(nVar);
                ((Map) this.f2626b.c).put(nVar, this);
                return nVar;
            }
            throw new NullPointerException("MarkerOptions must not be null.");
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void b() {
        LinkedHashSet linkedHashSet = this.f2625a;
        for (Object obj : linkedHashSet) {
            k kVar = this.f2626b;
            kVar.n(obj);
            ((Map) kVar.c).remove(obj);
        }
        linkedHashSet.clear();
    }
}
