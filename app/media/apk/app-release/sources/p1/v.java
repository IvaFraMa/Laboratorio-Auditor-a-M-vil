package p1;

import java.util.Set;
/* loaded from: classes.dex */
public final class v implements t1.b {

    /* renamed from: a  reason: collision with root package name */
    public final Set f2421a;

    /* renamed from: b  reason: collision with root package name */
    public final t1.b f2422b;

    public v(Set set, t1.b bVar) {
        this.f2421a = set;
        this.f2422b = bVar;
    }

    @Override // t1.b
    public final void a(t1.a aVar) {
        if (this.f2421a.contains(l1.b.class)) {
            this.f2422b.a(aVar);
            return;
        }
        throw new RuntimeException(String.format("Attempting to publish an undeclared event %s.", aVar));
    }
}
