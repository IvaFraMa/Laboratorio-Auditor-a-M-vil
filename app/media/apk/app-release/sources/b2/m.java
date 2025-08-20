package b2;
/* loaded from: classes.dex */
public final class m {
    public static final m c = new m(null, null);

    /* renamed from: a  reason: collision with root package name */
    public final a2.q f419a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f420b;

    public m(a2.q qVar, Boolean bool) {
        z3.d.x("Precondition can specify \"exists\" or \"updateTime\" but not both", qVar == null || bool == null, new Object[0]);
        this.f419a = qVar;
        this.f420b = bool;
    }

    public static m a(boolean z5) {
        return new m(null, Boolean.valueOf(z5));
    }

    public final boolean b(a2.n nVar) {
        boolean z5;
        a2.q qVar = this.f419a;
        if (qVar != null) {
            if (!nVar.d() || !nVar.f46d.equals(qVar)) {
                return false;
            }
            return true;
        }
        Boolean bool = this.f420b;
        if (bool != null) {
            if (bool.booleanValue() != nVar.d()) {
                return false;
            }
            return true;
        }
        if (qVar == null && bool == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Precondition should be empty", z5, new Object[0]);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        a2.q qVar = mVar.f419a;
        a2.q qVar2 = this.f419a;
        if (qVar2 == null ? qVar == null : qVar2.equals(qVar)) {
            Boolean bool = mVar.f420b;
            Boolean bool2 = this.f420b;
            return bool2 != null ? bool2.equals(bool) : bool == null;
        }
        return false;
    }

    public final int hashCode() {
        int i5;
        int i6 = 0;
        a2.q qVar = this.f419a;
        if (qVar != null) {
            i5 = qVar.c.hashCode();
        } else {
            i5 = 0;
        }
        int i7 = i5 * 31;
        Boolean bool = this.f420b;
        if (bool != null) {
            i6 = bool.hashCode();
        }
        return i7 + i6;
    }

    public final String toString() {
        Boolean bool = this.f420b;
        a2.q qVar = this.f419a;
        if (qVar == null && bool == null) {
            return "Precondition{<none>}";
        }
        if (qVar != null) {
            return "Precondition{updateTime=" + qVar + "}";
        } else if (bool != null) {
            return "Precondition{exists=" + bool + "}";
        } else {
            z3.d.q("Invalid Precondition", new Object[0]);
            throw null;
        }
    }
}
