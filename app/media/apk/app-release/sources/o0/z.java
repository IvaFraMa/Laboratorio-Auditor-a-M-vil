package o0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public final class z implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final int f2292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f2293b;

    public z(com.google.android.gms.common.internal.a aVar, int i5) {
        this.f2293b = aVar;
        this.f2292a = i5;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        v vVar;
        com.google.android.gms.common.internal.a aVar = this.f2293b;
        if (iBinder == null) {
            com.google.android.gms.common.internal.a.r(aVar);
            return;
        }
        synchronized (aVar.f592g) {
            try {
                com.google.android.gms.common.internal.a aVar2 = this.f2293b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof v)) {
                    vVar = (v) queryLocalInterface;
                } else {
                    vVar = new v(iBinder);
                }
                aVar2.f593h = vVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.common.internal.a aVar3 = this.f2293b;
        int i5 = this.f2292a;
        aVar3.getClass();
        b0 b0Var = new b0(aVar3, 0);
        x xVar = aVar3.f590e;
        xVar.sendMessage(xVar.obtainMessage(7, i5, -1, b0Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.a aVar;
        synchronized (this.f2293b.f592g) {
            aVar = this.f2293b;
            aVar.f593h = null;
        }
        int i5 = this.f2292a;
        x xVar = aVar.f590e;
        xVar.sendMessage(xVar.obtainMessage(6, i5, 1));
    }
}
