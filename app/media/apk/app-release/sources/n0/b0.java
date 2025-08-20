package n0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
/* loaded from: classes.dex */
public final class b0 extends v {

    /* renamed from: b  reason: collision with root package name */
    public final j f2042b;
    public final f1.i c;

    /* renamed from: d  reason: collision with root package name */
    public final l1.b f2043d;

    public b0(j jVar, f1.i iVar, l1.b bVar) {
        super(2);
        this.c = iVar;
        this.f2042b = jVar;
        this.f2043d = bVar;
        if (!jVar.f2074b) {
            return;
        }
        throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
    }

    @Override // n0.v
    public final boolean a(q qVar) {
        return this.f2042b.f2074b;
    }

    @Override // n0.v
    public final l0.c[] b(q qVar) {
        return (l0.c[]) this.f2042b.f2073a;
    }

    @Override // n0.v
    public final void c(Status status) {
        m0.c cVar;
        this.f2043d.getClass();
        if (status.f584e != null) {
            cVar = new m0.c(status);
        } else {
            cVar = new m0.c(status);
        }
        this.c.c(cVar);
    }

    @Override // n0.v
    public final void d(RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // n0.v
    public final void e(q qVar) {
        f1.i iVar = this.c;
        try {
            this.f2042b.a(qVar.f2083b, iVar);
        } catch (DeadObjectException e6) {
            throw e6;
        } catch (RemoteException e7) {
            c(v.g(e7));
        } catch (RuntimeException e8) {
            iVar.c(e8);
        }
    }

    @Override // n0.v
    public final void f(k kVar, boolean z5) {
        Map map = kVar.f2077b;
        Boolean valueOf = Boolean.valueOf(z5);
        f1.i iVar = this.c;
        map.put(iVar, valueOf);
        iVar.f1234a.b(new f.e(kVar, iVar, 6));
    }
}
