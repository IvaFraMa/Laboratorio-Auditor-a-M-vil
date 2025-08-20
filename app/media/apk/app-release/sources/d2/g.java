package d2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
/* loaded from: classes.dex */
public final class g extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f916a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f917b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(int i5, Object obj) {
        this.f916a = i5;
        this.c = obj;
        this.f917b = false;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i5 = this.f916a;
        Object obj = this.c;
        boolean z5 = false;
        switch (i5) {
            case 0:
                h hVar = (h) obj;
                boolean a6 = hVar.a();
                if (hVar.a() && !this.f917b) {
                    hVar.b(true);
                } else if (!a6 && this.f917b) {
                    hVar.b(false);
                }
                this.f917b = a6;
                return;
            default:
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z6 = this.f917b;
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z5 = true;
                }
                this.f917b = z5;
                if (z5 && !z6) {
                    ((w3.a) obj).f3377a.u();
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(h hVar) {
        this(0, hVar);
        this.f916a = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(w3.a aVar) {
        this(1, aVar);
        this.f916a = 1;
    }
}
