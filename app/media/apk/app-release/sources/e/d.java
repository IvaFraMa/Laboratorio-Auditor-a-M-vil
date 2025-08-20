package e;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class d extends f implements Iterator {
    public c c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1044d = true;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ g f1045e;

    public d(g gVar) {
        this.f1045e = gVar;
    }

    @Override // e.f
    public final void a(c cVar) {
        c cVar2 = this.c;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f1043f;
            this.c = cVar3;
            this.f1044d = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1044d) {
            return this.f1045e.c != null;
        }
        c cVar = this.c;
        return (cVar == null || cVar.f1042e == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        if (this.f1044d) {
            this.f1044d = false;
            cVar = this.f1045e.c;
        } else {
            c cVar2 = this.c;
            if (cVar2 != null) {
                cVar = cVar2.f1042e;
            } else {
                cVar = null;
            }
        }
        this.c = cVar;
        return this.c;
    }
}
