package n0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
/* loaded from: classes.dex */
public final class u extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public Context f2100a;

    /* renamed from: b  reason: collision with root package name */
    public final f.e f2101b;

    public u(f.e eVar) {
        this.f2101b = eVar;
    }

    public final synchronized void a() {
        try {
            Context context = this.f2100a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f2100a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f2101b.I();
            a();
        }
    }
}
