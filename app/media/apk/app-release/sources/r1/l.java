package r1;

import java.util.Comparator;
/* loaded from: classes.dex */
public abstract class l implements j {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2612a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2613b;
    public j c;

    /* renamed from: d  reason: collision with root package name */
    public final j f2614d;

    public l(Object obj, Object obj2, j jVar, j jVar2) {
        this.f2612a = obj;
        this.f2613b = obj2;
        i iVar = i.f2611a;
        this.c = jVar == null ? iVar : jVar;
        this.f2614d = jVar2 == null ? iVar : jVar2;
    }

    @Override // r1.j
    public final j a() {
        return this.f2614d;
    }

    @Override // r1.j
    public final j c() {
        return this.c;
    }

    @Override // r1.j
    public final j d(Object obj, Object obj2, Comparator comparator) {
        int compare = comparator.compare(obj, this.f2612a);
        return (compare < 0 ? k(null, null, this.c.d(obj, obj2, comparator), null) : compare == 0 ? k(obj, obj2, null, null) : k(null, null, null, this.f2614d.d(obj, obj2, comparator))).l();
    }

    @Override // r1.j
    public final j e(Object obj, Comparator comparator) {
        l lVar;
        l k5;
        l lVar2;
        if (comparator.compare(obj, this.f2612a) < 0) {
            if (!this.c.isEmpty() && !this.c.g() && !((l) this.c).c.g()) {
                lVar2 = n();
            } else {
                lVar2 = this;
            }
            k5 = lVar2.k(null, null, lVar2.c.e(obj, comparator), null);
        } else {
            if (this.c.g()) {
                lVar = p();
            } else {
                lVar = this;
            }
            if (!lVar.f2614d.isEmpty()) {
                j jVar = lVar.f2614d;
                if (!jVar.g() && !((l) jVar).c.g()) {
                    lVar = lVar.i();
                    if (lVar.c.c().g()) {
                        lVar = lVar.p().i();
                    }
                }
            }
            if (comparator.compare(obj, lVar.f2612a) == 0) {
                j jVar2 = lVar.f2614d;
                if (jVar2.isEmpty()) {
                    return i.f2611a;
                }
                j f6 = jVar2.f();
                lVar = lVar.k(f6.getKey(), f6.getValue(), null, ((l) jVar2).o());
            }
            k5 = lVar.k(null, null, null, lVar.f2614d.e(obj, comparator));
        }
        return k5.l();
    }

    @Override // r1.j
    public final j f() {
        return this.c.isEmpty() ? this : this.c.f();
    }

    @Override // r1.j
    public final Object getKey() {
        return this.f2612a;
    }

    @Override // r1.j
    public final Object getValue() {
        return this.f2613b;
    }

    @Override // r1.j
    public final j h() {
        j jVar = this.f2614d;
        return jVar.isEmpty() ? this : jVar.h();
    }

    public final l i() {
        int i5;
        int i6;
        j jVar = this.c;
        int i7 = 1;
        if (jVar.g()) {
            i5 = 2;
        } else {
            i5 = 1;
        }
        j b6 = jVar.b(i5, null, null);
        j jVar2 = this.f2614d;
        if (jVar2.g()) {
            i6 = 2;
        } else {
            i6 = 1;
        }
        j b7 = jVar2.b(i6, null, null);
        if (g()) {
            i7 = 2;
        }
        return b(i7, b6, b7);
    }

    @Override // r1.j
    public final boolean isEmpty() {
        return false;
    }

    @Override // r1.j
    /* renamed from: j */
    public final l b(int i5, j jVar, j jVar2) {
        if (jVar == null) {
            jVar = this.c;
        }
        if (jVar2 == null) {
            jVar2 = this.f2614d;
        }
        Object obj = this.f2612a;
        Object obj2 = this.f2613b;
        if (i5 == 1) {
            return new l(obj, obj2, jVar, jVar2);
        }
        return new h(obj, obj2, jVar, jVar2);
    }

    public abstract l k(Object obj, Object obj2, j jVar, j jVar2);

    public final l l() {
        l lVar;
        j jVar = this.f2614d;
        if (jVar.g() && !this.c.g()) {
            lVar = (l) jVar.b(m(), b(1, null, ((l) jVar).c), null);
        } else {
            lVar = this;
        }
        if (lVar.c.g() && ((l) lVar.c).c.g()) {
            lVar = lVar.p();
        }
        if (lVar.c.g() && lVar.f2614d.g()) {
            return lVar.i();
        }
        return lVar;
    }

    public abstract int m();

    public final l n() {
        l i5 = i();
        j jVar = i5.f2614d;
        if (jVar.c().g()) {
            l k5 = i5.k(null, null, null, ((l) jVar).p());
            j jVar2 = k5.f2614d;
            return ((l) jVar2.b(k5.m(), k5.b(1, null, ((l) jVar2).c), null)).i();
        }
        return i5;
    }

    public final j o() {
        l lVar;
        if (this.c.isEmpty()) {
            return i.f2611a;
        }
        if (!this.c.g() && !this.c.c().g()) {
            lVar = n();
        } else {
            lVar = this;
        }
        return lVar.k(null, null, ((l) lVar.c).o(), null).l();
    }

    public final l p() {
        return (l) this.c.b(m(), null, b(1, ((l) this.c).f2614d, null));
    }

    public void q(l lVar) {
        this.c = lVar;
    }
}
