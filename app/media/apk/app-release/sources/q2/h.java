package q2;

import android.os.Handler;
import android.os.Message;
import o.a0;
/* loaded from: classes.dex */
public final class h extends Handler {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f2565d = 0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f2566a = false;

    /* renamed from: b  reason: collision with root package name */
    public g f2567b = null;
    public final /* synthetic */ i c;

    public h(i iVar) {
        this.c = iVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        g gVar;
        if (message.what == 1) {
            this.f2566a = false;
            if (this.f2567b != null) {
                sendEmptyMessage(0);
                return;
            }
            return;
        }
        removeMessages(0);
        if (this.f2566a || this.f2567b == null) {
            return;
        }
        a0 c = this.c.f2570a.c();
        synchronized (this) {
            gVar = this.f2567b;
            this.f2567b = null;
            this.f2566a = true;
        }
        gVar.f2560d = new b.a(15, this);
        gVar.f2561e = c;
        float f6 = this.c.f2570a.b().f626d;
        gVar.f2563g = f6;
        gVar.f2562f = new u2.b(Math.pow(2.0d, Math.min(f6, gVar.f2564h.f2582n)) * 256.0d);
        this.c.f2574f.execute(gVar);
    }
}
