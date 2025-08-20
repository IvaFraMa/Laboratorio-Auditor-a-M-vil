package v1;

import a2.l;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final f f3140b = new f(null);

    /* renamed from: a  reason: collision with root package name */
    public final String f3141a;

    public f(String str) {
        this.f3141a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        String str = ((f) obj).f3141a;
        String str2 = this.f3141a;
        return str2 != null ? str2.equals(str) : str == null;
    }

    public final int hashCode() {
        String str = this.f3141a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return l.o(new StringBuilder("User(uid:"), this.f3141a, ")");
    }
}
