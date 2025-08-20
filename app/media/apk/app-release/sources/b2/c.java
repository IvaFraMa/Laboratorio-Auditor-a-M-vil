package b2;

import java.util.Collections;
import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public abstract class c implements p {

    /* renamed from: a  reason: collision with root package name */
    public final List f402a;

    public c(List list) {
        this.f402a = Collections.unmodifiableList(list);
    }

    @Override // b2.p
    public final h2 a(h2 h2Var, h2 h2Var2) {
        return d(h2Var);
    }

    @Override // b2.p
    public final h2 b(l1.p pVar, h2 h2Var) {
        return d(h2Var);
    }

    @Override // b2.p
    public final h2 c(h2 h2Var) {
        return null;
    }

    public abstract h2 d(h2 h2Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f402a.equals(((c) obj).f402a);
    }

    public final int hashCode() {
        return this.f402a.hashCode() + (getClass().hashCode() * 31);
    }
}
