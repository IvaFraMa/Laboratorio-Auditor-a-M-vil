package y4;

import android.os.Handler;
import android.os.Looper;
import c5.r;
import h4.i;
import i4.j;
import java.util.concurrent.CancellationException;
import x4.a0;
import x4.c0;
import x4.p0;
import x4.t;
import x4.z0;
/* loaded from: classes.dex */
public final class c extends z0 implements a0 {
    private volatile c _immediate;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f4386e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4387f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f4388g;

    /* renamed from: h  reason: collision with root package name */
    public final c f4389h;

    public c(Handler handler) {
        this(handler, null, false);
    }

    @Override // x4.s
    public final void O(j jVar, Runnable runnable) {
        if (!this.f4386e.post(runnable)) {
            CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
            p0 p0Var = (p0) jVar.p(t.f4215d);
            if (p0Var != null) {
                p0Var.a(cancellationException);
            }
            c0.f4177b.O(jVar, runnable);
        }
    }

    @Override // x4.s
    public final boolean P() {
        return (this.f4388g && i.b(Looper.myLooper(), this.f4386e.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f4386e == this.f4386e;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f4386e);
    }

    @Override // x4.s
    public final String toString() {
        c cVar;
        String str;
        d5.d dVar = c0.f4176a;
        z0 z0Var = r.f559a;
        if (this == z0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = ((c) z0Var).f4389h;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            if (this == cVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String str2 = this.f4387f;
            if (str2 == null) {
                str2 = this.f4386e.toString();
            }
            if (this.f4388g) {
                return str2 + ".immediate";
            }
            return str2;
        }
        return str;
    }

    public c(Handler handler, String str, boolean z5) {
        this.f4386e = handler;
        this.f4387f = str;
        this.f4388g = z5;
        this._immediate = z5 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f4389h = cVar;
    }
}
