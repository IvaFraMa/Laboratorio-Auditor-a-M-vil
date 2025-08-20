package l0;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class l extends w0.e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1898a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f1899b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l(l0.d r1, android.content.Context r2) {
        /*
            r0 = this;
            r0.f1899b = r1
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r1 != 0) goto Ld
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            goto L11
        Ld:
            android.os.Looper r1 = android.os.Looper.myLooper()
        L11:
            r0.<init>(r1)
            android.content.Context r1 = r2.getApplicationContext()
            r0.f1898a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.l.<init>(l0.d, android.content.Context):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i5 = message.what;
        if (i5 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i5);
            return;
        }
        int i6 = e.f1892a;
        d dVar = this.f1899b;
        Context context = this.f1898a;
        int b6 = dVar.b(context, i6);
        AtomicBoolean atomicBoolean = i.f1894a;
        if (b6 != 1 && b6 != 2 && b6 != 3 && b6 != 9) {
            return;
        }
        Intent a6 = dVar.a(context, b6, "n");
        if (a6 == null) {
            activity = null;
        } else {
            activity = PendingIntent.getActivity(context, 0, a6, x0.c.f3385a | 134217728);
        }
        dVar.f(context, b6, activity);
    }
}
