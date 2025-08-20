package o0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
/* loaded from: classes.dex */
public final class a0 extends t {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f2195g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f2196h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(com.google.android.gms.common.internal.a aVar, int i5, IBinder iBinder, Bundle bundle) {
        super(aVar, i5, bundle);
        this.f2196h = aVar;
        this.f2195g = iBinder;
    }

    @Override // o0.t
    public final void b(l0.a aVar) {
        c cVar = this.f2196h.f600o;
        if (cVar != null) {
            ((n0.i) cVar.f2198a).a(aVar);
        }
        System.currentTimeMillis();
    }

    @Override // o0.t
    public final boolean c() {
        IBinder iBinder = this.f2195g;
        try {
            t0.a.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.a aVar = this.f2196h;
            if (!aVar.m().equals(interfaceDescriptor)) {
                String m5 = aVar.m();
                Log.w("GmsClient", "service descriptor mismatch: " + m5 + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface i5 = aVar.i(iBinder);
            if (i5 == null || (!com.google.android.gms.common.internal.a.s(aVar, 2, 4, i5) && !com.google.android.gms.common.internal.a.s(aVar, 3, 4, i5))) {
                return false;
            }
            aVar.f603s = null;
            c cVar = aVar.f599n;
            if (cVar != null) {
                ((n0.d) cVar.f2198a).c();
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
