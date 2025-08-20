package d2;

import android.net.ConnectivityManager;
import android.net.Network;
/* loaded from: classes.dex */
public final class f extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f910a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f911b;

    public /* synthetic */ f(int i5, Object obj) {
        this.f910a = i5;
        this.f911b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        int i5 = this.f910a;
        Object obj = this.f911b;
        switch (i5) {
            case 0:
                ((h) obj).b(true);
                return;
            default:
                ((w3.a) obj).f3377a.u();
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z5) {
        switch (this.f910a) {
            case 1:
                if (!z5) {
                    ((w3.a) this.f911b).f3377a.u();
                    return;
                }
                return;
            default:
                super.onBlockedStatusChanged(network, z5);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f910a) {
            case 0:
                ((h) this.f911b).b(false);
                return;
            default:
                super.onLost(network);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(h hVar) {
        this(0, hVar);
        this.f910a = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(w3.a aVar) {
        this(1, aVar);
        this.f910a = 1;
    }
}
