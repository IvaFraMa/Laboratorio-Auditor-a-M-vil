package g;
/* loaded from: classes.dex */
public final class m implements Cloneable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f1315f = new Object();
    public int[] c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1316d;

    /* renamed from: e  reason: collision with root package name */
    public int f1317e;

    public final Object clone() {
        try {
            m mVar = (m) super.clone();
            mVar.c = (int[]) this.c.clone();
            mVar.f1316d = (Object[]) this.f1316d.clone();
            return mVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public final String toString() {
        int i5 = this.f1317e;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f1317e; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.c[i6]);
            sb.append('=');
            Object obj = this.f1316d[i6];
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
