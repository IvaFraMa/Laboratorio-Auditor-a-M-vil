package l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class g extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f1912b = new AtomicReference();

    /* renamed from: a  reason: collision with root package name */
    public final Context f1913a;

    public g(Context context) {
        this.f1913a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (h.f1914k) {
            try {
                Iterator it = ((g.j) h.f1915l.values()).iterator();
                while (it.hasNext()) {
                    ((h) it.next()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1913a.unregisterReceiver(this);
    }
}
