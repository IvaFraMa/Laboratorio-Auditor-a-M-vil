package q0;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import n0.i;
import o0.e;
import o0.m;
/* loaded from: classes.dex */
public final class d extends com.google.android.gms.common.internal.a {

    /* renamed from: z  reason: collision with root package name */
    public final m f2512z;

    public d(Context context, Looper looper, e eVar, m mVar, n0.d dVar, i iVar) {
        super(context, looper, 270, eVar, dVar, iVar);
        this.f2512z = mVar;
    }

    @Override // m0.b
    public final int h() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface i(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new w0.a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final l0.c[] j() {
        return w0.c.f3345b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle k() {
        m mVar = this.f2512z;
        mVar.getClass();
        Bundle bundle = new Bundle();
        String str = mVar.f2268a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String m() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean o() {
        return true;
    }
}
