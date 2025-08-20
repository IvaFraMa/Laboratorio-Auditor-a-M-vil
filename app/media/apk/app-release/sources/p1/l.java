package p1;

import q.c0;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final u f2406a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2407b;
    public final int c;

    public l(Class cls, int i5, int i6) {
        this(u.a(cls), i5, i6);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            return this.f2406a.equals(lVar.f2406a) && this.f2407b == lVar.f2407b && this.c == lVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2406a.hashCode() ^ 1000003) * 1000003) ^ this.f2407b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f2406a);
        sb.append(", type=");
        int i5 = this.f2407b;
        if (i5 == 1) {
            str = "required";
        } else if (i5 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i6 = this.c;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    str2 = "deferred";
                } else {
                    throw new AssertionError(c0.c("Unsupported injection: ", i6));
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return a2.l.o(sb, str2, "}");
    }

    public l(u uVar, int i5, int i6) {
        this.f2406a = uVar;
        this.f2407b = i5;
        this.c = i6;
    }
}
