package z1;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class e0 implements Iterator {
    public final /* synthetic */ Iterator c;

    public e0(Iterator it) {
        this.c = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (a2.g) ((Map.Entry) this.c.next()).getValue();
    }
}
