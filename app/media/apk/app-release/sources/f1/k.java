package f1;

import java.util.concurrent.ExecutionException;
/* loaded from: classes.dex */
public final class k implements f, e, c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1237a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final int f1238b;
    public final p c;

    /* renamed from: d  reason: collision with root package name */
    public int f1239d;

    /* renamed from: e  reason: collision with root package name */
    public int f1240e;

    /* renamed from: f  reason: collision with root package name */
    public int f1241f;

    /* renamed from: g  reason: collision with root package name */
    public Exception f1242g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1243h;

    public k(int i5, p pVar) {
        this.f1238b = i5;
        this.c = pVar;
    }

    public final void a() {
        int i5 = this.f1239d + this.f1240e + this.f1241f;
        int i6 = this.f1238b;
        if (i5 == i6) {
            Exception exc = this.f1242g;
            p pVar = this.c;
            if (exc == null) {
                if (this.f1243h) {
                    pVar.q();
                    return;
                } else {
                    pVar.p(null);
                    return;
                }
            }
            int i7 = this.f1240e;
            pVar.o(new ExecutionException(i7 + " out of " + i6 + " underlying tasks failed", this.f1242g));
        }
    }

    @Override // f1.c
    public final void j() {
        synchronized (this.f1237a) {
            this.f1241f++;
            this.f1243h = true;
            a();
        }
    }

    @Override // f1.e
    public final void l(Exception exc) {
        synchronized (this.f1237a) {
            this.f1240e++;
            this.f1242g = exc;
            a();
        }
    }

    @Override // f1.f
    public final void m(Object obj) {
        synchronized (this.f1237a) {
            this.f1239d++;
            a();
        }
    }
}
