package p1;
/* loaded from: classes.dex */
public final class s implements g2.c, g2.b {
    public static final o.c c = new o.c(6);

    /* renamed from: d  reason: collision with root package name */
    public static final h f2416d = new h(1);

    /* renamed from: a  reason: collision with root package name */
    public g2.a f2417a;

    /* renamed from: b  reason: collision with root package name */
    public volatile g2.c f2418b;

    public s(o.c cVar, g2.c cVar2) {
        this.f2417a = cVar;
        this.f2418b = cVar2;
    }

    public final void a(g2.a aVar) {
        g2.c cVar;
        g2.c cVar2;
        g2.c cVar3 = this.f2418b;
        h hVar = f2416d;
        if (cVar3 != hVar) {
            aVar.g(cVar3);
            return;
        }
        synchronized (this) {
            cVar = this.f2418b;
            if (cVar != hVar) {
                cVar2 = cVar;
            } else {
                this.f2417a = new r(this.f2417a, 0, aVar);
                cVar2 = null;
            }
        }
        if (cVar2 != null) {
            aVar.g(cVar);
        }
    }

    @Override // g2.c
    public final Object get() {
        return this.f2418b.get();
    }
}
