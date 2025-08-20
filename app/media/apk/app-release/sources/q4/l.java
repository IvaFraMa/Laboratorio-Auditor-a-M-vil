package q4;
/* loaded from: classes.dex */
public abstract class l extends b implements u4.e {

    /* renamed from: i  reason: collision with root package name */
    public final boolean f2597i;

    public l(Object obj, Class cls, String str, String str2, int i5) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f2597i = (i5 & 2) == 2;
    }

    public final u4.a e() {
        if (this.f2597i) {
            return this;
        }
        u4.a aVar = this.c;
        if (aVar == null) {
            u4.a b6 = b();
            this.c = b6;
            return b6;
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return c().equals(lVar.c()) && this.f2587f.equals(lVar.f2587f) && this.f2588g.equals(lVar.f2588g) && h4.i.b(this.f2585d, lVar.f2585d);
        } else if (obj instanceof u4.e) {
            return obj.equals(e());
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int hashCode = this.f2587f.hashCode();
        return this.f2588g.hashCode() + ((hashCode + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        u4.a e6 = e();
        if (e6 != this) {
            return e6.toString();
        }
        return a2.l.o(new StringBuilder("property "), this.f2587f, " (Kotlin reflection is not available)");
    }
}
