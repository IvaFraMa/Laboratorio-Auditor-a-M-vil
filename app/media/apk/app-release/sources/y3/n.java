package y3;

import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import s3.h1;
import v3.y1;
import x3.s2;
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final a4.i f4332d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ o f4334f;
    public final h1 c = new h1(Level.FINE);

    /* renamed from: e  reason: collision with root package name */
    public boolean f4333e = true;

    public n(o oVar, a4.i iVar) {
        this.f4334f = oVar;
        this.f4332d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar;
        y1 y1Var;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.f4332d.a(this)) {
            try {
                s2 s2Var = this.f4334f.G;
                if (s2Var != null) {
                    s2Var.a();
                }
            } catch (Throwable th) {
                try {
                    o oVar2 = this.f4334f;
                    a4.a aVar = a4.a.PROTOCOL_ERROR;
                    y1 f6 = y1.f3323m.g("error in frame handler").f(th);
                    Map map = o.S;
                    oVar2.u(0, aVar, f6);
                    try {
                        this.f4332d.close();
                    } catch (IOException e6) {
                        o.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e6);
                    } catch (RuntimeException e7) {
                        if (!"bio == null".equals(e7.getMessage())) {
                            throw e7;
                        }
                    }
                    oVar = this.f4334f;
                } catch (Throwable th2) {
                    try {
                        this.f4332d.close();
                    } catch (IOException e8) {
                        o.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e8);
                    } catch (RuntimeException e9) {
                        if (!"bio == null".equals(e9.getMessage())) {
                            throw e9;
                        }
                    }
                    this.f4334f.f4341h.a();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        synchronized (this.f4334f.f4344k) {
            y1Var = this.f4334f.f4354v;
        }
        if (y1Var == null) {
            y1Var = y1.f3324n.g("End of stream or IOException");
        }
        this.f4334f.u(0, a4.a.INTERNAL_ERROR, y1Var);
        try {
            this.f4332d.close();
        } catch (IOException e10) {
            o.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e10);
        } catch (RuntimeException e11) {
            if (!"bio == null".equals(e11.getMessage())) {
                throw e11;
            }
        }
        oVar = this.f4334f;
        oVar.f4341h.a();
        Thread.currentThread().setName(name);
    }
}
