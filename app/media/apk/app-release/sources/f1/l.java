package f1;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class l implements n, f, e, c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1244a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f1245b;
    public final a c;

    /* renamed from: d  reason: collision with root package name */
    public final p f1246d;

    public /* synthetic */ l(Executor executor, a aVar, p pVar, int i5) {
        this.f1244a = i5;
        this.f1245b = executor;
        this.c = aVar;
        this.f1246d = pVar;
    }

    @Override // f1.n
    public final void a(h hVar) {
        int i5 = this.f1244a;
        Executor executor = this.f1245b;
        switch (i5) {
            case 0:
                executor.execute(new q.o(this, 4, hVar));
                return;
            default:
                executor.execute(new q.o(this, 5, hVar));
                return;
        }
    }

    @Override // f1.c
    public final void j() {
        this.f1246d.q();
    }

    @Override // f1.e
    public final void l(Exception exc) {
        this.f1246d.o(exc);
    }

    @Override // f1.f
    public final void m(Object obj) {
        this.f1246d.p(obj);
    }
}
