package p1;
/* loaded from: classes.dex */
public final class p implements g2.c {
    public static final Object c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f2410a = c;

    /* renamed from: b  reason: collision with root package name */
    public volatile g2.c f2411b;

    public p(g2.c cVar) {
        this.f2411b = cVar;
    }

    @Override // g2.c
    public final Object get() {
        Object obj = this.f2410a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f2410a;
                    if (obj == obj2) {
                        obj = this.f2411b.get();
                        this.f2410a = obj;
                        this.f2411b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
