package p2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import s3.s;
/* loaded from: classes.dex */
public final class c extends q.e {

    /* renamed from: b  reason: collision with root package name */
    public final int f2426b;
    public final LinkedHashSet c;

    /* renamed from: d  reason: collision with root package name */
    public final v2.b f2427d;

    public c() {
        super(1);
        this.f2426b = 100;
        this.c = new LinkedHashSet();
        this.f2427d = new v2.b(new s2.a(0.0d, 1.0d, 0.0d, 1.0d), 0);
    }

    @Override // p2.a
    public final int a() {
        return this.f2426b;
    }

    @Override // p2.a
    public final boolean b(s sVar) {
        boolean remove;
        b bVar = new b(sVar);
        synchronized (this.f2427d) {
            try {
                remove = this.c.remove(bVar);
                if (remove) {
                    v2.b bVar2 = this.f2427d;
                    bVar2.getClass();
                    u2.a aVar = bVar.f2424b;
                    if (bVar2.f3142a.a(aVar.f3106a, aVar.f3107b)) {
                        bVar2.b(aVar.f3106a, aVar.f3107b, bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return remove;
    }

    @Override // p2.a
    public final void c() {
        synchronized (this.f2427d) {
            this.c.clear();
            v2.b bVar = this.f2427d;
            bVar.f3144d = null;
            LinkedHashSet linkedHashSet = bVar.c;
            if (linkedHashSet != null) {
                linkedHashSet.clear();
            }
        }
    }

    @Override // p2.a
    public final Set d(float f6) {
        c cVar = this;
        double d6 = 2.0d;
        double pow = (cVar.f2426b / Math.pow(2.0d, (int) f6)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        synchronized (cVar.f2427d) {
            try {
                Iterator it = cVar.c.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (!hashSet.contains(bVar)) {
                        u2.a aVar = bVar.f2424b;
                        double d7 = pow / d6;
                        double d8 = aVar.f3106a;
                        double d9 = d8 - d7;
                        double d10 = d8 + d7;
                        double d11 = aVar.f3107b;
                        s2.a aVar2 = new s2.a(d9, d10, d11 - d7, d11 + d7);
                        v2.b bVar2 = cVar.f2427d;
                        bVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        bVar2.c(aVar2, arrayList);
                        if (arrayList.size() == 1) {
                            hashSet2.add(bVar);
                            hashSet.add(bVar);
                            hashMap.put(bVar, Double.valueOf(0.0d));
                            d6 = 2.0d;
                        } else {
                            f fVar = new f(((s) bVar.f2423a).f2843a.c);
                            hashSet2.add(fVar);
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                b bVar3 = (b) it2.next();
                                Double d12 = (Double) hashMap.get(bVar3);
                                u2.a aVar3 = bVar3.f2424b;
                                u2.a aVar4 = bVar.f2424b;
                                double d13 = pow;
                                Iterator it3 = it;
                                b bVar4 = bVar;
                                double d14 = aVar3.f3106a - aVar4.f3106a;
                                double d15 = aVar3.f3107b;
                                HashSet hashSet3 = hashSet;
                                double d16 = d15 - aVar4.f3107b;
                                double d17 = (d16 * d16) + (d14 * d14);
                                if (d12 != null) {
                                    if (d12.doubleValue() < d17) {
                                        it = it3;
                                        hashSet = hashSet3;
                                        pow = d13;
                                        bVar = bVar4;
                                    } else {
                                        ((f) hashMap2.get(bVar3)).f2433b.remove(bVar3.f2423a);
                                    }
                                }
                                hashMap.put(bVar3, Double.valueOf(d17));
                                fVar.f2433b.add(bVar3.f2423a);
                                hashMap2.put(bVar3, fVar);
                                it = it3;
                                hashSet = hashSet3;
                                pow = d13;
                                bVar = bVar4;
                            }
                            hashSet.addAll(arrayList);
                            d6 = 2.0d;
                            cVar = this;
                            it = it;
                            pow = pow;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet2;
    }

    @Override // p2.a
    public final boolean e(s sVar) {
        boolean add;
        b bVar = new b(sVar);
        synchronized (this.f2427d) {
            try {
                add = this.c.add(bVar);
                if (add) {
                    v2.b bVar2 = this.f2427d;
                    bVar2.getClass();
                    u2.a a6 = bVar.a();
                    if (bVar2.f3142a.a(a6.f3106a, a6.f3107b)) {
                        bVar2.a(a6.f3106a, a6.f3107b, bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return add;
    }
}
