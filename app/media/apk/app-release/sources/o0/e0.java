package o0;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class e0 implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2216a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public int f2217b = 2;
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public IBinder f2218d;

    /* renamed from: e  reason: collision with root package name */
    public final d0 f2219e;

    /* renamed from: f  reason: collision with root package name */
    public ComponentName f2220f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ g0 f2221g;

    public e0(g0 g0Var, d0 d0Var) {
        this.f2221g = g0Var;
        this.f2219e = d0Var;
    }

    public final void a(String str, Executor executor) {
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f2217b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            g0 g0Var = this.f2221g;
            r0.a aVar = g0Var.f2247d;
            Context context = g0Var.f2246b;
            boolean b6 = aVar.b(context, str, this.f2219e.a(context), this, executor);
            this.c = b6;
            if (b6) {
                this.f2221g.c.sendMessageDelayed(this.f2221g.c.obtainMessage(1, this.f2219e), this.f2221g.f2249f);
            } else {
                this.f2217b = 2;
                try {
                    g0 g0Var2 = this.f2221g;
                    g0Var2.f2247d.a(g0Var2.f2246b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f2221g.f2245a) {
            try {
                this.f2221g.c.removeMessages(1, this.f2219e);
                this.f2218d = iBinder;
                this.f2220f = componentName;
                for (ServiceConnection serviceConnection : this.f2216a.values()) {
                    serviceConnection.onServiceConnected(componentName, iBinder);
                }
                this.f2217b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f2221g.f2245a) {
            try {
                this.f2221g.c.removeMessages(1, this.f2219e);
                this.f2218d = null;
                this.f2220f = componentName;
                for (ServiceConnection serviceConnection : this.f2216a.values()) {
                    serviceConnection.onServiceDisconnected(componentName);
                }
                this.f2217b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
