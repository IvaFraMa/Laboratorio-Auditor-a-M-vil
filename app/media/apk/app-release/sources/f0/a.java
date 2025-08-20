package f0;

import android.app.Activity;
import d0.m;
import h4.i;
/* loaded from: classes.dex */
public final class a implements e0.a {
    @Override // e0.a
    public final void a(n.a aVar) {
        i.g(aVar, "callback");
    }

    @Override // e0.a
    public final void b(Activity activity, d.a aVar, m mVar) {
        i.g(activity, "context");
        aVar.execute(new b.a(5, mVar));
    }
}
