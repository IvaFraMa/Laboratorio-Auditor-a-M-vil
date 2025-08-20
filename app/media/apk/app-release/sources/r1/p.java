package r1;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final List f2620a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f2621b;
    public final o.c c;

    /* renamed from: d  reason: collision with root package name */
    public l f2622d;

    /* renamed from: e  reason: collision with root package name */
    public l f2623e;

    public p(List list, Map map) {
        o.c cVar = c.f2607a;
        this.f2620a = list;
        this.f2621b = map;
        this.c = cVar;
    }

    public static q b(List list, Map map, Comparator comparator) {
        p pVar = new p(list, map);
        Collections.sort(list, comparator);
        m mVar = new m(new n(list.size()));
        int size = list.size();
        while (mVar.hasNext()) {
            o oVar = (o) mVar.next();
            int i5 = oVar.f2619b;
            size -= i5;
            boolean z5 = oVar.f2618a;
            pVar.c(2, i5, size);
            if (!z5) {
                int i6 = oVar.f2619b;
                size -= i6;
                pVar.c(1, i6, size);
            }
        }
        j jVar = pVar.f2622d;
        if (jVar == null) {
            jVar = i.f2611a;
        }
        return new q(jVar, comparator);
    }

    public final j a(int i5, int i6) {
        if (i6 == 0) {
            return i.f2611a;
        }
        Map map = this.f2621b;
        o.c cVar = this.c;
        List list = this.f2620a;
        if (i6 == 1) {
            Object obj = list.get(i5);
            cVar.getClass();
            return new h(obj, map.get(obj), null, null);
        }
        int i7 = i6 / 2;
        int i8 = i5 + i7;
        j a6 = a(i5, i7);
        j a7 = a(i8 + 1, i7);
        Object obj2 = list.get(i8);
        cVar.getClass();
        return new h(obj2, map.get(obj2), a6, a7);
    }

    public final void c(int i5, int i6, int i7) {
        l hVar;
        j a6 = a(i7 + 1, i6 - 1);
        Object obj = this.f2620a.get(i7);
        Map map = this.f2621b;
        o.c cVar = this.c;
        if (i5 == 1) {
            cVar.getClass();
            hVar = new l(obj, map.get(obj), null, a6);
        } else {
            cVar.getClass();
            hVar = new h(obj, map.get(obj), null, a6);
        }
        if (this.f2622d == null) {
            this.f2622d = hVar;
        } else {
            this.f2623e.q(hVar);
        }
        this.f2623e = hVar;
    }
}
