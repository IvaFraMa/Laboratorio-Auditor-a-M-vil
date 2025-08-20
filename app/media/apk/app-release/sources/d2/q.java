package d2;

import java.util.HashSet;
import javax.net.ssl.SSLHandshakeException;
import v3.j1;
import v3.y1;
/* loaded from: classes.dex */
public final class q extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f1.i f970d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ r f971e;

    public q(r rVar, f1.i iVar) {
        this.f971e = rVar;
        this.f970d = iVar;
    }

    @Override // v3.f
    public final void j(j1 j1Var, y1 y1Var) {
        u1.j0 h5;
        boolean e6 = y1Var.e();
        f1.i iVar = this.f970d;
        if (e6) {
            if (!iVar.f1234a.l()) {
                h5 = new u1.j0("Received onClose with status OK, but no message.", u1.i0.f3039l);
            } else {
                return;
            }
        } else {
            this.f971e.getClass();
            HashSet hashSet = l.f941d;
            Throwable th = y1Var.c;
            if (th instanceof SSLHandshakeException) {
                th.getMessage().contains("no ciphers available");
            }
            h5 = e2.s.h(y1Var);
        }
        iVar.a(h5);
    }

    @Override // v3.f
    public final void l(Object obj) {
        this.f970d.b(obj);
    }
}
