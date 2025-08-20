package x1;

import android.app.Fragment;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class c extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    public b f3398a = new b(0);

    @Override // android.app.Fragment
    public final void onStop() {
        b bVar;
        super.onStop();
        synchronized (this.f3398a) {
            bVar = this.f3398a;
            this.f3398a = new b(0);
        }
        Iterator it = bVar.f3397a.iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) it.next();
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
