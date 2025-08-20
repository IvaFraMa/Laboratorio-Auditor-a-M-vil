package g;
/* loaded from: classes.dex */
public final class e implements Cloneable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f1293f = new Object();
    public long[] c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1294d;

    /* renamed from: e  reason: collision with root package name */
    public int f1295e;

    public e() {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 80;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (80 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 8;
        this.c = new long[i8];
        this.f1294d = new Object[i8];
    }

    public final void a(long j5, Object obj) {
        int b6 = d.b(this.c, this.f1295e, j5);
        if (b6 >= 0) {
            this.f1294d[b6] = obj;
            return;
        }
        int i5 = ~b6;
        int i6 = this.f1295e;
        if (i5 < i6) {
            Object[] objArr = this.f1294d;
            if (objArr[i5] == f1293f) {
                this.c[i5] = j5;
                objArr[i5] = obj;
                return;
            }
        }
        if (i6 >= this.c.length) {
            int i7 = (i6 + 1) * 8;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 8;
            long[] jArr = new long[i10];
            Object[] objArr2 = new Object[i10];
            long[] jArr2 = this.c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f1294d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.c = jArr;
            this.f1294d = objArr2;
        }
        int i11 = this.f1295e - i5;
        if (i11 != 0) {
            long[] jArr3 = this.c;
            int i12 = i5 + 1;
            System.arraycopy(jArr3, i5, jArr3, i12, i11);
            Object[] objArr4 = this.f1294d;
            System.arraycopy(objArr4, i5, objArr4, i12, this.f1295e - i5);
        }
        this.c[i5] = j5;
        this.f1294d[i5] = obj;
        this.f1295e++;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.c = (long[]) this.c.clone();
            eVar.f1294d = (Object[]) this.f1294d.clone();
            return eVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public final String toString() {
        int i5 = this.f1295e;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f1295e; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.c[i6]);
            sb.append('=');
            Object obj = this.f1294d[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
