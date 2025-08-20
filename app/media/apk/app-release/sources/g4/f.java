package g4;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class f implements Serializable {
    public p4.a c;

    /* renamed from: d  reason: collision with root package name */
    public volatile Object f1354d = g.f1356a;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1355e = this;

    public f(p4.a aVar) {
        this.c = aVar;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.f1354d;
        g gVar = g.f1356a;
        if (obj2 != gVar) {
            return obj2;
        }
        synchronized (this.f1355e) {
            obj = this.f1354d;
            if (obj == gVar) {
                p4.a aVar = this.c;
                h4.i.d(aVar);
                obj = aVar.a();
                this.f1354d = obj;
                this.c = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f1354d != g.f1356a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
