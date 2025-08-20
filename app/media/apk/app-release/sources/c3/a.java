package c3;

import a2.l;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f488a;

    /* renamed from: b  reason: collision with root package name */
    public final String f489b;
    public final String c;

    public a(String str, String str2) {
        this.f488a = str;
        this.f489b = null;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f488a.equals(aVar.f488a)) {
            return this.c.equals(aVar.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.f488a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f488a);
        sb.append(", function: ");
        return l.o(sb, this.c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f488a = str;
        this.f489b = str2;
        this.c = str3;
    }
}
