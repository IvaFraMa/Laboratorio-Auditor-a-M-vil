package u1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class b0 extends c0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f3002a;

    /* renamed from: b  reason: collision with root package name */
    public final x1.o f3003b;
    public final Object c;

    public b0(t tVar, x1.o oVar, Object obj) {
        this.f3002a = tVar;
        this.f3003b = oVar;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f3003b == b0Var.f3003b && Objects.equals(this.f3002a, b0Var.f3002a) && Objects.equals(this.c, b0Var.c);
    }

    public final int hashCode() {
        int i5;
        int i6;
        int i7 = 0;
        t tVar = this.f3002a;
        if (tVar != null) {
            i5 = tVar.f3089a.hashCode();
        } else {
            i5 = 0;
        }
        int i8 = i5 * 31;
        x1.o oVar = this.f3003b;
        if (oVar != null) {
            i6 = oVar.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = (i8 + i6) * 31;
        Object obj = this.c;
        if (obj != null) {
            i7 = obj.hashCode();
        }
        return i9 + i7;
    }
}
