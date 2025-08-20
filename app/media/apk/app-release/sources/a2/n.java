package a2;

import q.c0;
/* loaded from: classes.dex */
public final class n implements g {

    /* renamed from: b  reason: collision with root package name */
    public final i f45b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public q f46d;

    /* renamed from: e  reason: collision with root package name */
    public q f47e;

    /* renamed from: f  reason: collision with root package name */
    public o f48f;

    /* renamed from: g  reason: collision with root package name */
    public int f49g;

    public n(i iVar) {
        this.f45b = iVar;
        this.f47e = q.f52d;
    }

    public static n g(i iVar) {
        q qVar = q.f52d;
        return new n(iVar, 1, qVar, qVar, new o(), 3);
    }

    public static n h(i iVar, q qVar) {
        n nVar = new n(iVar);
        nVar.b(qVar);
        return nVar;
    }

    public final void a(q qVar, o oVar) {
        this.f46d = qVar;
        this.c = 2;
        this.f48f = oVar;
        this.f49g = 3;
    }

    public final void b(q qVar) {
        this.f46d = qVar;
        this.c = 3;
        this.f48f = new o();
        this.f49g = 3;
    }

    public final boolean c() {
        return c0.b(this.f49g, 1);
    }

    public final boolean d() {
        return c0.b(this.c, 2);
    }

    public final boolean e() {
        return c0.b(this.c, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f45b.equals(nVar.f45b) && this.f46d.equals(nVar.f46d) && c0.b(this.c, nVar.c) && c0.b(this.f49g, nVar.f49g)) {
            return this.f48f.equals(nVar.f48f);
        }
        return false;
    }

    public final n f() {
        return new n(this.f45b, this.c, this.f46d, this.f47e, new o(this.f48f.b()), this.f49g);
    }

    public final int hashCode() {
        return this.f45b.c.hashCode();
    }

    public final String toString() {
        return "Document{key=" + this.f45b + ", version=" + this.f46d + ", readTime=" + this.f47e + ", type=" + l.z(this.c) + ", documentState=" + l.y(this.f49g) + ", value=" + this.f48f + '}';
    }

    public n(i iVar, int i5, q qVar, q qVar2, o oVar, int i6) {
        this.f45b = iVar;
        this.f46d = qVar;
        this.f47e = qVar2;
        this.c = i5;
        this.f49g = i6;
        this.f48f = oVar;
    }
}
