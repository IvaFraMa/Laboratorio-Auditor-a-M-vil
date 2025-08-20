package i4;

import java.io.Serializable;
import p4.p;
/* loaded from: classes.dex */
public final class d implements j, Serializable {
    public final j c;

    /* renamed from: d  reason: collision with root package name */
    public final h f1535d;

    public d(h hVar, j jVar) {
        h4.i.g(jVar, "left");
        h4.i.g(hVar, "element");
        this.c = jVar;
        this.f1535d = hVar;
    }

    @Override // i4.j
    public final Object B(Object obj, p pVar) {
        h4.i.g(pVar, "operation");
        return pVar.g(this.c.B(obj, pVar), this.f1535d);
    }

    @Override // i4.j
    public final j d(i iVar) {
        h4.i.g(iVar, "key");
        h hVar = this.f1535d;
        h p = hVar.p(iVar);
        j jVar = this.c;
        if (p != null) {
            return jVar;
        }
        j d6 = jVar.d(iVar);
        return d6 == jVar ? this : d6 == k.c ? hVar : new d(hVar, d6);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                dVar.getClass();
                int i5 = 2;
                d dVar2 = dVar;
                int i6 = 2;
                while (true) {
                    j jVar = dVar2.c;
                    if (jVar instanceof d) {
                        dVar2 = (d) jVar;
                    } else {
                        dVar2 = null;
                    }
                    if (dVar2 == null) {
                        break;
                    }
                    i6++;
                }
                d dVar3 = this;
                while (true) {
                    j jVar2 = dVar3.c;
                    if (jVar2 instanceof d) {
                        dVar3 = (d) jVar2;
                    } else {
                        dVar3 = null;
                    }
                    if (dVar3 == null) {
                        break;
                    }
                    i5++;
                }
                if (i6 == i5) {
                    d dVar4 = this;
                    while (true) {
                        h hVar = dVar4.f1535d;
                        if (!h4.i.b(dVar.p(hVar.getKey()), hVar)) {
                            break;
                        }
                        j jVar3 = dVar4.c;
                        if (jVar3 instanceof d) {
                            dVar4 = (d) jVar3;
                        } else {
                            h4.i.e(jVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            h hVar2 = (h) jVar3;
                            if (h4.i.b(dVar.p(hVar2.getKey()), hVar2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1535d.hashCode() + this.c.hashCode();
    }

    @Override // i4.j
    public final h p(i iVar) {
        h4.i.g(iVar, "key");
        d dVar = this;
        while (true) {
            h p = dVar.f1535d.p(iVar);
            if (p != null) {
                return p;
            }
            j jVar = dVar.c;
            if (!(jVar instanceof d)) {
                return jVar.p(iVar);
            }
            dVar = (d) jVar;
        }
    }

    @Override // i4.j
    public final j q(j jVar) {
        return h4.i.s(this, jVar);
    }

    public final String toString() {
        return "[" + ((String) B("", c.f1532e)) + ']';
    }
}
