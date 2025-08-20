package w1;

import a2.q;
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f3354a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3355b;
    public final q c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3356d;

    /* renamed from: e  reason: collision with root package name */
    public final long f3357e;

    public e(String str, int i5, q qVar, int i6, long j5) {
        this.f3354a = str;
        this.f3355b = i5;
        this.c = qVar;
        this.f3356d = i6;
        this.f3357e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f3355b == eVar.f3355b && this.f3356d == eVar.f3356d && this.f3357e == eVar.f3357e && this.f3354a.equals(eVar.f3354a)) {
            return this.c.equals(eVar.c);
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f3357e;
        return this.c.c.hashCode() + (((((((this.f3354a.hashCode() * 31) + this.f3355b) * 31) + this.f3356d) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31);
    }
}
