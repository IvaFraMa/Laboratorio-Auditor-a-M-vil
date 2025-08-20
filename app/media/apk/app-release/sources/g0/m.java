package g0;

import android.app.Activity;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class m implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f1331a;

    public m(o oVar) {
        this.f1331a = oVar;
    }

    @Override // g0.a
    public final void a(Activity activity, d0.o oVar) {
        h4.i.g(activity, "activity");
        h4.i.g(oVar, "newLayout");
        Iterator it = this.f1331a.f1337b.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (h4.i.b(nVar.f1332a, activity)) {
                nVar.f1334d = oVar;
                nVar.f1333b.execute(new q.b(nVar, 5, oVar));
            }
        }
    }
}
