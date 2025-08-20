package j2;

import a2.l;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f1826a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1827b;

    public a(String str, String str2) {
        if (str != null) {
            this.f1826a = str;
            if (str2 != null) {
                this.f1827b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f1826a.equals(aVar.f1826a) && this.f1827b.equals(aVar.f1827b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1826a.hashCode() ^ 1000003) * 1000003) ^ this.f1827b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f1826a);
        sb.append(", version=");
        return l.o(sb, this.f1827b, "}");
    }
}
