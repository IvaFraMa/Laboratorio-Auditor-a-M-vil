package u1;

import java.util.Map;
import java.util.Objects;
import m2.h2;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final e f3013a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f3014b;

    public f(e eVar, Map map) {
        this.f3013a = eVar;
        this.f3014b = map;
    }

    public final long a() {
        Long l5 = null;
        d dVar = new d(null, "count");
        Number number = (Number) c(dVar);
        if (number != null) {
            l5 = Long.valueOf(number.longValue());
        }
        if (l5 != null) {
            return l5.longValue();
        }
        throw new IllegalArgumentException(a2.l.o(new StringBuilder("RunAggregationQueryResponse alias "), dVar.c, " is null"));
    }

    public final Object b(d dVar) {
        Map map = this.f3014b;
        String str = dVar.c;
        if (map.containsKey(str)) {
            return new f.e(this.f3013a.f3010a.f3009b, 11, p.c).q((h2) map.get(str));
        }
        throw new IllegalArgumentException("'" + dVar.f3005b + "(" + dVar.a() + ")' was not requested in the aggregation query.");
    }

    public final Object c(d dVar) {
        Object b6 = b(dVar);
        if (b6 == null) {
            return null;
        }
        if (Number.class.isInstance(b6)) {
            return Number.class.cast(b6);
        }
        throw new RuntimeException("AggregateField '" + dVar.c + "' is not a " + Number.class.getName());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f3013a.equals(fVar.f3013a) && this.f3014b.equals(fVar.f3014b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f3013a, this.f3014b);
    }
}
