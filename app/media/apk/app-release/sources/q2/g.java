package q2;

import b1.n;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import o.a0;
/* loaded from: classes.dex */
public final class g implements Runnable {
    public final Set c;

    /* renamed from: d  reason: collision with root package name */
    public Runnable f2560d;

    /* renamed from: e  reason: collision with root package name */
    public a0 f2561e;

    /* renamed from: f  reason: collision with root package name */
    public u2.b f2562f;

    /* renamed from: g  reason: collision with root package name */
    public float f2563g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ i f2564h;

    public g(i iVar, Set set) {
        this.f2564h = iVar;
        this.c = set;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [b1.l, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Set emptySet;
        Set emptySet2;
        boolean z5;
        LatLngBounds a6;
        ArrayList arrayList;
        LatLngBounds latLngBounds;
        Object obj;
        i iVar = this.f2564h;
        Set set = iVar.f2580l;
        if (set != null) {
            emptySet = Collections.unmodifiableSet(set);
        } else {
            emptySet = Collections.emptySet();
        }
        Set<o2.a> set2 = this.c;
        if (set2 != null) {
            emptySet2 = Collections.unmodifiableSet(set2);
        } else {
            emptySet2 = Collections.emptySet();
        }
        boolean equals = emptySet2.equals(emptySet);
        boolean z6 = true;
        if (!equals) {
            e eVar = new e(iVar);
            float f6 = this.f2563g;
            float f7 = iVar.f2582n;
            if (f6 > f7) {
                z5 = true;
            } else {
                z5 = false;
            }
            float f8 = f6 - f7;
            Set<f> set3 = iVar.f2576h;
            try {
                a6 = this.f2561e.l().f315g;
            } catch (Exception e6) {
                e6.printStackTrace();
                ?? obj2 = new Object();
                obj2.f345a = Double.POSITIVE_INFINITY;
                obj2.f346b = Double.NEGATIVE_INFINITY;
                obj2.c = Double.NaN;
                obj2.f347d = Double.NaN;
                obj2.b(new LatLng(0.0d, 0.0d));
                a6 = obj2.a();
            }
            if (iVar.f2580l != null && iVar.f2572d) {
                arrayList = new ArrayList();
                for (o2.a aVar : iVar.f2580l) {
                    if (aVar.c() >= iVar.f2579k && a6.a(aVar.d())) {
                        arrayList.add(this.f2562f.b(aVar.d()));
                    }
                }
            } else {
                arrayList = null;
            }
            Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (o2.a aVar2 : set2) {
                boolean a7 = a6.a(aVar2.d());
                if (z5 && a7 && iVar.f2572d) {
                    u2.a a8 = i.a(iVar, arrayList, this.f2562f.b(aVar2.d()));
                    if (a8 != null) {
                        eVar.a(z6, new d(iVar, aVar2, newSetFromMap, this.f2562f.a(a8)));
                        obj = null;
                    } else {
                        obj = null;
                        eVar.a(z6, new d(iVar, aVar2, newSetFromMap, null));
                    }
                } else {
                    eVar.a(a7, new d(iVar, aVar2, newSetFromMap, null));
                }
                z6 = true;
            }
            ArrayList arrayList2 = null;
            eVar.e();
            set3.removeAll(newSetFromMap);
            if (iVar.f2572d) {
                arrayList2 = new ArrayList();
                for (o2.a aVar3 : set2) {
                    if (aVar3.c() >= iVar.f2579k && a6.a(aVar3.d())) {
                        arrayList2.add(this.f2562f.b(aVar3.d()));
                    }
                }
            }
            for (f fVar : set3) {
                boolean a9 = a6.a(fVar.f2559b);
                n nVar = fVar.f2558a;
                if (!z5 && f8 > -3.0f && a9 && iVar.f2572d) {
                    u2.a a10 = i.a(iVar, arrayList2, this.f2562f.b(fVar.f2559b));
                    if (a10 != null) {
                        LatLng a11 = this.f2562f.a(a10);
                        LatLng latLng = fVar.f2559b;
                        ReentrantLock reentrantLock = eVar.f2550a;
                        reentrantLock.lock();
                        latLngBounds = a6;
                        i iVar2 = eVar.f2557i;
                        c cVar = new c(iVar2, fVar, latLng, a11);
                        cVar.f2545f = iVar2.c.f2295a;
                        cVar.f2544e = true;
                        eVar.f2555g.add(cVar);
                        reentrantLock.unlock();
                    } else {
                        latLngBounds = a6;
                        eVar.d(nVar, true);
                    }
                } else {
                    latLngBounds = a6;
                    eVar.d(nVar, a9);
                }
                a6 = latLngBounds;
            }
            eVar.e();
            iVar.f2576h = newSetFromMap;
            iVar.f2580l = set2;
            iVar.f2582n = f6;
        }
        this.f2560d.run();
    }
}
