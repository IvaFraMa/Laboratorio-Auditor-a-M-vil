package w1;

import a2.q;
/* loaded from: classes.dex */
public final class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f3368a;

    /* renamed from: b  reason: collision with root package name */
    public final h f3369b;
    public final q c;

    public i(String str, h hVar, q qVar) {
        this.f3368a = str;
        this.f3369b = hVar;
        this.c = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f3368a.equals(iVar.f3368a) && this.f3369b.equals(iVar.f3369b)) {
            return this.c.equals(iVar.c);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f3369b.hashCode();
        return this.c.c.hashCode() + ((hashCode + (this.f3368a.hashCode() * 31)) * 31);
    }
}
