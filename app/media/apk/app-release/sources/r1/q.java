package r1;

import java.util.Comparator;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class q extends d {
    public final j c;

    /* renamed from: d  reason: collision with root package name */
    public final Comparator f2624d;

    public q(j jVar, Comparator comparator) {
        this.c = jVar;
        this.f2624d = comparator;
    }

    @Override // r1.d
    public final boolean f(Object obj) {
        return o(obj) != null;
    }

    @Override // r1.d
    public final Object g(Object obj) {
        j o5 = o(obj);
        if (o5 != null) {
            return o5.getValue();
        }
        return null;
    }

    @Override // r1.d
    public final Comparator h() {
        return this.f2624d;
    }

    @Override // r1.d
    public final Object i() {
        return this.c.h().getKey();
    }

    @Override // r1.d
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.c, null, this.f2624d);
    }

    @Override // r1.d
    public final Object j() {
        return this.c.f().getKey();
    }

    @Override // r1.d
    public final int k(a2.g gVar) {
        j jVar = this.c;
        int i5 = 0;
        while (!jVar.isEmpty()) {
            int compare = this.f2624d.compare(gVar, jVar.getKey());
            if (compare == 0) {
                return jVar.c().size() + i5;
            }
            if (compare < 0) {
                jVar = jVar.c();
            } else {
                jVar = jVar.a();
                i5 = jVar.c().size() + 1 + i5;
            }
        }
        return -1;
    }

    @Override // r1.d
    public final d l(Object obj, Object obj2) {
        j jVar = this.c;
        Comparator comparator = this.f2624d;
        return new q(jVar.d(obj, obj2, comparator).b(2, null, null), comparator);
    }

    @Override // r1.d
    public final Iterator m(Object obj) {
        return new e(this.c, obj, this.f2624d);
    }

    @Override // r1.d
    public final d n(Object obj) {
        if (f(obj)) {
            j jVar = this.c;
            Comparator comparator = this.f2624d;
            return new q(jVar.e(obj, comparator).b(2, null, null), comparator);
        }
        return this;
    }

    public final j o(Object obj) {
        j jVar = this.c;
        while (!jVar.isEmpty()) {
            int compare = this.f2624d.compare(obj, jVar.getKey());
            if (compare < 0) {
                jVar = jVar.c();
            } else if (compare == 0) {
                return jVar;
            } else {
                jVar = jVar.a();
            }
        }
        return null;
    }

    @Override // r1.d
    public final int size() {
        return this.c.size();
    }
}
