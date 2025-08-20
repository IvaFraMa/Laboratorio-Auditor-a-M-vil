package l1;

import java.util.Set;
import p1.u;
import p1.v;
/* loaded from: classes.dex */
public final class k implements p1.d {

    /* renamed from: a  reason: collision with root package name */
    public Object f1929a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1930b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1931d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1932e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1933f;

    /* renamed from: g  reason: collision with root package name */
    public Object f1934g;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f1929a = obj;
        this.f1930b = obj2;
        this.c = obj3;
        this.f1931d = obj4;
        this.f1932e = obj5;
        this.f1933f = obj6;
        this.f1934g = obj7;
    }

    @Override // p1.d
    public final Object a(Class cls) {
        if (((Set) this.f1929a).contains(u.a(cls))) {
            Object a6 = ((p1.d) this.f1934g).a(cls);
            if (!cls.equals(t1.b.class)) {
                return a6;
            }
            return new v((Set) this.f1933f, (t1.b) a6);
        }
        throw new RuntimeException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // p1.d
    public final Set b(u uVar) {
        if (((Set) this.f1931d).contains(uVar)) {
            return ((p1.d) this.f1934g).b(uVar);
        }
        throw new RuntimeException(String.format("Attempting to request an undeclared dependency Set<%s>.", uVar));
    }

    @Override // p1.d
    public final g2.c c(Class cls) {
        return e(u.a(cls));
    }

    @Override // p1.d
    public final g2.b d(u uVar) {
        if (((Set) this.c).contains(uVar)) {
            return ((p1.d) this.f1934g).d(uVar);
        }
        throw new RuntimeException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", uVar));
    }

    @Override // p1.d
    public final g2.c e(u uVar) {
        if (((Set) this.f1930b).contains(uVar)) {
            return ((p1.d) this.f1934g).e(uVar);
        }
        throw new RuntimeException(String.format("Attempting to request an undeclared dependency Provider<%s>.", uVar));
    }

    @Override // p1.d
    public final Object f(u uVar) {
        if (((Set) this.f1929a).contains(uVar)) {
            return ((p1.d) this.f1934g).f(uVar);
        }
        throw new RuntimeException(String.format("Attempting to request an undeclared dependency %s.", uVar));
    }

    @Override // p1.d
    public final g2.b g(Class cls) {
        return d(u.a(cls));
    }

    public final Set h(Class cls) {
        return b(u.a(cls));
    }
}
