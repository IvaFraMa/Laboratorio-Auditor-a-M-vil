package g;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class b extends l implements Map {

    /* renamed from: j  reason: collision with root package name */
    public a f1281j;

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f1281j == null) {
            this.f1281j = new a(0, this);
        }
        a aVar = this.f1281j;
        if (((h) aVar.f1307a) == null) {
            aVar.f1307a = new h(aVar, 0);
        }
        return (h) aVar.f1307a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f1281j == null) {
            this.f1281j = new a(0, this);
        }
        a aVar = this.f1281j;
        if (((h) aVar.f1308b) == null) {
            aVar.f1308b = new h(aVar, 1);
        }
        return (h) aVar.f1308b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f1314e;
        int i5 = this.f1314e;
        int[] iArr = this.c;
        if (iArr.length < size) {
            Object[] objArr = this.f1313d;
            a(size);
            if (this.f1314e > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i5);
                System.arraycopy(objArr, 0, this.f1313d, 0, i5 << 1);
            }
            l.b(iArr, objArr, i5);
        }
        if (this.f1314e == i5) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f1281j == null) {
            this.f1281j = new a(0, this);
        }
        a aVar = this.f1281j;
        if (((j) aVar.c) == null) {
            aVar.c = new j(aVar);
        }
        return (j) aVar.c;
    }
}
