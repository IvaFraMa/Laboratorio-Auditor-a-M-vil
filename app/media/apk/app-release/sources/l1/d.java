package l1;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p1.u;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements g2.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1908a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1909b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Context context, String str) {
        this.f1908a = 2;
        this.c = context;
        this.f1909b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [l1.k, java.lang.Object] */
    @Override // g2.c
    public final Object get() {
        boolean z5;
        int i5 = this.f1908a;
        Object obj = this.f1909b;
        Object obj2 = this.c;
        switch (i5) {
            case 0:
                h hVar = (h) obj;
                return new h2.a((Context) obj2, hVar.f(), (t1.b) hVar.f1918d.a(t1.b.class));
            case 1:
                p1.i iVar = (p1.i) obj;
                p1.c cVar = (p1.c) obj2;
                iVar.getClass();
                p1.f fVar = cVar.f2390f;
                ?? obj3 = new Object();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                for (p1.l lVar : cVar.c) {
                    int i6 = lVar.c;
                    if (i6 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i7 = lVar.f2407b;
                    u uVar = lVar.f2406a;
                    if (z5) {
                        if (i7 == 2) {
                            hashSet4.add(uVar);
                        } else {
                            hashSet.add(uVar);
                        }
                    } else if (i6 == 2) {
                        hashSet3.add(uVar);
                    } else if (i7 == 2) {
                        hashSet5.add(uVar);
                    } else {
                        hashSet2.add(uVar);
                    }
                }
                Set set = cVar.f2391g;
                if (!set.isEmpty()) {
                    hashSet.add(u.a(t1.b.class));
                }
                obj3.f1929a = Collections.unmodifiableSet(hashSet);
                obj3.f1930b = Collections.unmodifiableSet(hashSet2);
                obj3.c = Collections.unmodifiableSet(hashSet3);
                obj3.f1931d = Collections.unmodifiableSet(hashSet4);
                obj3.f1932e = Collections.unmodifiableSet(hashSet5);
                obj3.f1933f = set;
                obj3.f1934g = iVar;
                return fVar.d(obj3);
            default:
                return new f2.e((Context) obj2, (String) obj);
        }
    }

    public /* synthetic */ d(Object obj, int i5, Object obj2) {
        this.f1908a = i5;
        this.f1909b = obj;
        this.c = obj2;
    }
}
