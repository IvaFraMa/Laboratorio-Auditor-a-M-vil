package b3;

import android.util.SparseArray;
import io.flutter.plugin.platform.o;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f423a;

    public a(c cVar) {
        this.f423a = cVar;
    }

    @Override // b3.b
    public final void a() {
        c cVar = this.f423a;
        Iterator it = cVar.f440s.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        while (true) {
            o oVar = cVar.f439r;
            SparseArray sparseArray = oVar.f1679k;
            if (sparseArray.size() > 0) {
                oVar.f1689v.x(sparseArray.keyAt(0));
            } else {
                cVar.f433k.f1506b = null;
                return;
            }
        }
    }

    @Override // b3.b
    public final void b() {
    }
}
