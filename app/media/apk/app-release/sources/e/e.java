package e;

import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class e extends f implements Iterator {
    public c c;

    /* renamed from: d  reason: collision with root package name */
    public c f1046d;

    @Override // e.f
    public final void a(c cVar) {
        c cVar2;
        c cVar3;
        c cVar4 = null;
        if (this.c == cVar && cVar == this.f1046d) {
            this.f1046d = null;
            this.c = null;
        }
        c cVar5 = this.c;
        if (cVar5 == cVar) {
            switch (((b) this).f1040e) {
                case 0:
                    cVar3 = cVar5.f1043f;
                    break;
                default:
                    cVar3 = cVar5.f1042e;
                    break;
            }
            this.c = cVar3;
        }
        c cVar6 = this.f1046d;
        if (cVar6 == cVar) {
            c cVar7 = this.c;
            if (cVar6 != cVar7 && cVar7 != null) {
                switch (((b) this).f1040e) {
                    case 0:
                        cVar2 = cVar6.f1042e;
                        break;
                    default:
                        cVar2 = cVar6.f1043f;
                        break;
                }
                cVar4 = cVar2;
            }
            this.f1046d = cVar4;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1046d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        c cVar2 = this.f1046d;
        c cVar3 = this.c;
        if (cVar2 != cVar3 && cVar3 != null) {
            switch (((b) this).f1040e) {
                case 0:
                    cVar = cVar2.f1042e;
                    break;
                default:
                    cVar = cVar2.f1043f;
                    break;
            }
        } else {
            cVar = null;
        }
        this.f1046d = cVar;
        return cVar2;
    }
}
