package g;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {
    public int c;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f1306f;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1305e = false;

    /* renamed from: d  reason: collision with root package name */
    public int f1304d = -1;

    public i(k kVar) {
        this.f1306f = kVar;
        this.c = kVar.e() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this.f1305e) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i5 = this.f1304d;
            k kVar = this.f1306f;
            Object c = kVar.c(i5, 0);
            if (key != c && (key == null || !key.equals(c))) {
                return false;
            }
            Object value = entry.getValue();
            Object c6 = kVar.c(this.f1304d, 1);
            if (value != c6 && (value == null || !value.equals(c6))) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f1305e) {
            return this.f1306f.c(this.f1304d, 0);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f1305e) {
            return this.f1306f.c(this.f1304d, 1);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1304d < this.c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (this.f1305e) {
            int i5 = this.f1304d;
            k kVar = this.f1306f;
            Object c = kVar.c(i5, 0);
            Object c6 = kVar.c(this.f1304d, 1);
            return (c == null ? 0 : c.hashCode()) ^ (c6 != null ? c6.hashCode() : 0);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f1304d++;
            this.f1305e = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f1305e) {
            throw new IllegalStateException();
        }
        this.f1306f.k(this.f1304d);
        this.f1304d--;
        this.c--;
        this.f1305e = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f1305e) {
            return this.f1306f.l(this.f1304d, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
