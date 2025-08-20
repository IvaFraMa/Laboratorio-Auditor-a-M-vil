package o2;

import android.os.AsyncTask;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import p2.e;
import q2.g;
import q2.h;
import q2.i;
/* loaded from: classes.dex */
public final class c extends AsyncTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f2294a;

    public c(d dVar) {
        this.f2294a = dVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Float[] fArr = (Float[]) objArr;
        e eVar = this.f2294a.f2297d;
        ((ReadWriteLock) eVar.f2465a).writeLock().lock();
        try {
            return eVar.f2431b.d(fArr[0].floatValue());
        } finally {
            eVar.h();
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = (Set) obj;
        h hVar = ((i) this.f2294a.f2298e).f2583o;
        synchronized (hVar) {
            hVar.f2567b = new g(hVar.c, set);
        }
        hVar.sendEmptyMessage(0);
    }
}
