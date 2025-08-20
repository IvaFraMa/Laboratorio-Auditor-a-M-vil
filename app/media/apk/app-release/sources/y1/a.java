package y1;

import a2.i;
import e2.s;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class a implements Comparable {
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final i f4256d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f4257e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f4258f;

    public a(int i5, i iVar, byte[] bArr, byte[] bArr2) {
        this.c = i5;
        if (iVar != null) {
            this.f4256d = iVar;
            if (bArr != null) {
                this.f4257e = bArr;
                if (bArr2 != null) {
                    this.f4258f = bArr2;
                    return;
                }
                throw new NullPointerException("Null directionalValue");
            }
            throw new NullPointerException("Null arrayValue");
        }
        throw new NullPointerException("Null documentKey");
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        int compare = Integer.compare(this.c, aVar.c);
        if (compare == 0) {
            int compareTo = this.f4256d.compareTo(aVar.f4256d);
            if (compareTo == 0) {
                int b6 = s.b(this.f4257e, aVar.f4257e);
                if (b6 == 0) {
                    return s.b(this.f4258f, aVar.f4258f);
                }
                return b6;
            }
            return compareTo;
        }
        return compare;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.c == aVar.c && this.f4256d.equals(aVar.f4256d) && Arrays.equals(this.f4257e, aVar.f4257e) && Arrays.equals(this.f4258f, aVar.f4258f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.c ^ 1000003) * 1000003) ^ this.f4256d.c.hashCode()) * 1000003) ^ Arrays.hashCode(this.f4257e)) * 1000003) ^ Arrays.hashCode(this.f4258f);
    }

    public final String toString() {
        return "IndexEntry{indexId=" + this.c + ", documentKey=" + this.f4256d + ", arrayValue=" + Arrays.toString(this.f4257e) + ", directionalValue=" + Arrays.toString(this.f4258f) + "}";
    }
}
