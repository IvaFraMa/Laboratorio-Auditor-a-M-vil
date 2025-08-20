package r1;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class f implements Iterator {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final Iterator f2609d;

    public /* synthetic */ f(Iterator it, int i5) {
        this.c = i5;
        this.f2609d = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it = this.f2609d;
        switch (this.c) {
            case 0:
                return it.hasNext();
            default:
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it = this.f2609d;
        switch (this.c) {
            case 0:
                return ((Map.Entry) it.next()).getKey();
            default:
                Map.Entry entry = (Map.Entry) it.next();
                entry.getValue();
                return entry;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f2609d;
        switch (this.c) {
            case 0:
                it.remove();
                return;
            default:
                it.remove();
                return;
        }
    }
}
