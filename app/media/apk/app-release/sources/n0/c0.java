package n0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class c0 extends v {

    /* renamed from: b  reason: collision with root package name */
    public final f1.i f2048b;

    public c0(f1.i iVar) {
        super(4);
        this.f2048b = iVar;
    }

    @Override // n0.v
    public final boolean a(q qVar) {
        a2.l.u(qVar.f2086f.get(null));
        return false;
    }

    @Override // n0.v
    public final l0.c[] b(q qVar) {
        a2.l.u(qVar.f2086f.get(null));
        return null;
    }

    @Override // n0.v
    public final void c(Status status) {
        this.f2048b.c(new m0.c(status));
    }

    @Override // n0.v
    public final void d(RuntimeException runtimeException) {
        this.f2048b.c(runtimeException);
    }

    @Override // n0.v
    public final void e(q qVar) {
        try {
            h(qVar);
        } catch (DeadObjectException e6) {
            c(v.g(e6));
            throw e6;
        } catch (RemoteException e7) {
            c(v.g(e7));
        } catch (RuntimeException e8) {
            this.f2048b.c(e8);
        }
    }

    @Override // n0.v
    public final /* bridge */ /* synthetic */ void f(k kVar, boolean z5) {
    }

    public final void h(q qVar) {
        a2.l.u(qVar.f2086f.remove(null));
        this.f2048b.d(Boolean.FALSE);
    }
}
