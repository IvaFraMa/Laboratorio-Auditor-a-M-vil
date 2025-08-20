package f1;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final p f1234a = new p();

    public final void a(Exception exc) {
        this.f1234a.o(exc);
    }

    public final void b(Object obj) {
        this.f1234a.p(obj);
    }

    public final void c(Exception exc) {
        p pVar = this.f1234a;
        pVar.getClass();
        if (exc != null) {
            synchronized (pVar.f1250a) {
                try {
                    if (!pVar.c) {
                        pVar.c = true;
                        pVar.f1254f = exc;
                        pVar.f1251b.S(pVar);
                        return;
                    }
                    return;
                } finally {
                }
            }
        }
        throw new NullPointerException("Exception must not be null");
    }

    public final void d(Object obj) {
        p pVar = this.f1234a;
        synchronized (pVar.f1250a) {
            try {
                if (!pVar.c) {
                    pVar.c = true;
                    pVar.f1253e = obj;
                    pVar.f1251b.S(pVar);
                }
            } finally {
            }
        }
    }
}
