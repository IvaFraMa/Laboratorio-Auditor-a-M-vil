package p1;

import java.util.Collections;
import java.util.HashSet;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public String f2381a = null;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f2382b;
    public final HashSet c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2383d;

    /* renamed from: e  reason: collision with root package name */
    public f f2384e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f2385f;

    public b(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.f2382b = hashSet;
        this.c = new HashSet();
        this.f2383d = 0;
        this.f2385f = new HashSet();
        hashSet.add(u.a(cls));
        for (Class cls2 : clsArr) {
            if (cls2 == null) {
                throw new NullPointerException("Null interface");
            }
            this.f2382b.add(u.a(cls2));
        }
    }

    public final void a(l lVar) {
        if (!this.f2382b.contains(lVar.f2406a)) {
            this.c.add(lVar);
            return;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public final c b() {
        if (this.f2384e != null) {
            return new c(this.f2381a, new HashSet(this.f2382b), new HashSet(this.c), 0, this.f2383d, this.f2384e, this.f2385f);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public b(u uVar, u[] uVarArr) {
        HashSet hashSet = new HashSet();
        this.f2382b = hashSet;
        this.c = new HashSet();
        this.f2383d = 0;
        this.f2385f = new HashSet();
        hashSet.add(uVar);
        for (u uVar2 : uVarArr) {
            if (uVar2 == null) {
                throw new NullPointerException("Null interface");
            }
        }
        Collections.addAll(this.f2382b, uVarArr);
    }
}
