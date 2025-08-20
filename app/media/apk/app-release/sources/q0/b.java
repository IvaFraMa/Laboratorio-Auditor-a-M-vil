package q0;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import m0.f;
import m0.g;
import o0.e;
import o0.m;
import o3.e0;
import z0.o;
/* loaded from: classes.dex */
public final class b extends o {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2510e;

    public b(int i5) {
        this.f2510e = i5;
    }

    @Override // z0.o
    public final com.google.android.gms.common.internal.a a(Context context, Looper looper, e eVar, m0.a aVar, f fVar, g gVar) {
        int i5 = this.f2510e;
        switch (i5) {
            case 1:
                d1.a aVar2 = (d1.a) aVar;
                Integer num = eVar.f2215g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", eVar.f2210a);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new e1.a(context, looper, eVar, bundle, fVar, gVar);
            case 2:
                e0.f(aVar);
                throw null;
            default:
                switch (i5) {
                    case 0:
                        return new d(context, looper, eVar, (m) aVar, fVar, gVar);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
        }
    }
}
