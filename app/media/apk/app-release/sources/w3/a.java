package w3;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Log;
import d2.f;
import java.util.concurrent.TimeUnit;
import q.o;
import v3.a1;
import v3.e;
import v3.g;
import v3.n1;
import v3.t;
/* loaded from: classes.dex */
public final class a extends a1 {

    /* renamed from: a  reason: collision with root package name */
    public final a1 f3377a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f3378b;
    public final ConnectivityManager c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3379d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public o f3380e;

    public a(a1 a1Var, Context context) {
        this.f3377a = a1Var;
        this.f3378b = context;
        if (context != null) {
            this.c = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                z();
                return;
            } catch (SecurityException e6) {
                Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e6);
                return;
            }
        }
        this.c = null;
    }

    @Override // v3.g0
    public final String i() {
        return this.f3377a.i();
    }

    @Override // v3.g0
    public final g o(n1 n1Var, e eVar) {
        return this.f3377a.o(n1Var, eVar);
    }

    @Override // v3.a1
    public final boolean t(long j5, TimeUnit timeUnit) {
        return this.f3377a.t(j5, timeUnit);
    }

    @Override // v3.a1
    public final void u() {
        this.f3377a.u();
    }

    @Override // v3.a1
    public final t v() {
        return this.f3377a.v();
    }

    @Override // v3.a1
    public final void w(t tVar, d2.t tVar2) {
        this.f3377a.w(tVar, tVar2);
    }

    @Override // v3.a1
    public final a1 x() {
        synchronized (this.f3379d) {
            try {
                o oVar = this.f3380e;
                if (oVar != null) {
                    oVar.run();
                    this.f3380e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f3377a.x();
    }

    @Override // v3.a1
    public final a1 y() {
        synchronized (this.f3379d) {
            try {
                o oVar = this.f3380e;
                if (oVar != null) {
                    oVar.run();
                    this.f3380e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f3377a.y();
    }

    public final void z() {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < 24 || (connectivityManager = this.c) == null) {
            d2.g gVar = new d2.g(this);
            this.f3378b.registerReceiver(gVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f3380e = new o(this, 11, gVar);
            return;
        }
        f fVar = new f(this);
        connectivityManager.registerDefaultNetworkCallback(fVar);
        this.f3380e = new o(this, 10, fVar);
    }
}
