package p1;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final Class f2419a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f2420b;

    public u(Class cls, Class cls2) {
        this.f2419a = cls;
        this.f2420b = cls2;
    }

    public static u a(Class cls) {
        return new u(t.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f2420b.equals(uVar.f2420b)) {
            return this.f2419a.equals(uVar.f2419a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2419a.hashCode() + (this.f2420b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f2420b;
        Class cls2 = this.f2419a;
        if (cls2 == t.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
