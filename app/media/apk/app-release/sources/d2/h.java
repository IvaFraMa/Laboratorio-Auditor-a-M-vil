package d2;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final Context f920a;

    /* renamed from: b  reason: collision with root package name */
    public final ConnectivityManager f921b;
    public q.b c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f922d = new ArrayList();

    public h(Context context) {
        boolean z5;
        if (context != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Context must be non-null", z5, new Object[0]);
        this.f920a = context;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f921b = connectivityManager;
        Application application = (Application) context.getApplicationContext();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        application.registerActivityLifecycleCallbacks(new d(this, atomicBoolean));
        application.registerComponentCallbacks(new e(atomicBoolean));
        if (Build.VERSION.SDK_INT >= 24 && connectivityManager != null) {
            f fVar = new f(this);
            connectivityManager.registerDefaultNetworkCallback(fVar);
            this.c = new q.b(this, 22, fVar);
            return;
        }
        g gVar = new g(this);
        context.registerReceiver(gVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.c = new q.b(this, 23, gVar);
    }

    public final boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f920a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void b(boolean z5) {
        synchronized (this.f922d) {
            try {
                Iterator it = this.f922d.iterator();
                while (it.hasNext()) {
                    ((e2.i) it.next()).accept(z5 ? k.f934d : k.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        z3.d.p(1, "AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (a()) {
            b(true);
        }
    }
}
