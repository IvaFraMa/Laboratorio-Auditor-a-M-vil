package o0;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
/* loaded from: classes.dex */
public final class f0 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f2227a;

    public /* synthetic */ f0(g0 g0Var) {
        this.f2227a = g0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5 = message.what;
        if (i5 != 0) {
            if (i5 != 1) {
                return false;
            }
            synchronized (this.f2227a.f2245a) {
                try {
                    d0 d0Var = (d0) message.obj;
                    e0 e0Var = (e0) this.f2227a.f2245a.get(d0Var);
                    if (e0Var != null && e0Var.f2217b == 3) {
                        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(d0Var)), new Exception());
                        ComponentName componentName = e0Var.f2220f;
                        if (componentName == null) {
                            d0Var.getClass();
                            componentName = null;
                        }
                        if (componentName == null) {
                            String str = d0Var.f2209b;
                            t0.a.k(str);
                            componentName = new ComponentName(str, "unknown");
                        }
                        e0Var.onServiceDisconnected(componentName);
                    }
                } finally {
                }
            }
            return true;
        }
        synchronized (this.f2227a.f2245a) {
            try {
                d0 d0Var2 = (d0) message.obj;
                e0 e0Var2 = (e0) this.f2227a.f2245a.get(d0Var2);
                if (e0Var2 != null && e0Var2.f2216a.isEmpty()) {
                    if (e0Var2.c) {
                        e0Var2.f2221g.c.removeMessages(1, e0Var2.f2219e);
                        g0 g0Var = e0Var2.f2221g;
                        g0Var.f2247d.a(g0Var.f2246b, e0Var2);
                        e0Var2.c = false;
                        e0Var2.f2217b = 2;
                    }
                    this.f2227a.f2245a.remove(d0Var2);
                }
            } finally {
            }
        }
        return true;
    }
}
