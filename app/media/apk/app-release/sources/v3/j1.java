package v3;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class j1 {
    public static final Logger c = Logger.getLogger(j1.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static final a.a f3209d = new a.a(0);

    /* renamed from: e  reason: collision with root package name */
    public static final i1.c f3210e;

    /* renamed from: a  reason: collision with root package name */
    public Object[] f3211a;

    /* renamed from: b  reason: collision with root package name */
    public int f3212b;

    static {
        i1.c cVar = i1.e.c;
        Character ch = cVar.f1461b;
        i1.c cVar2 = cVar;
        if (ch != null) {
            cVar2 = cVar.g(cVar.f1460a);
        }
        f3210e = cVar2;
    }

    public final void a(g1 g1Var) {
        int i5;
        if (this.f3212b == 0) {
            return;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = this.f3212b;
            if (i6 < i8) {
                if (!Arrays.equals(g1Var.f3195b, e(i6))) {
                    byte[] e6 = e(i6);
                    Object[] objArr = this.f3211a;
                    int i9 = i7 * 2;
                    objArr[i9] = e6;
                    Object obj = objArr[(i6 * 2) + 1];
                    if (objArr instanceof byte[][]) {
                        if (objArr != null) {
                            i5 = objArr.length;
                        } else {
                            i5 = 0;
                        }
                        b(i5);
                    }
                    this.f3211a[i9 + 1] = obj;
                    i7++;
                }
                i6++;
            } else {
                Arrays.fill(this.f3211a, i7 * 2, i8 * 2, (Object) null);
                this.f3212b = i7;
                return;
            }
        }
    }

    public final void b(int i5) {
        Object[] objArr = new Object[i5];
        int i6 = this.f3212b;
        if (i6 != 0) {
            System.arraycopy(this.f3211a, 0, objArr, 0, i6 * 2);
        }
        this.f3211a = objArr;
    }

    public final Object c(g1 g1Var) {
        int i5 = this.f3212b;
        while (true) {
            i5--;
            if (i5 < 0) {
                return null;
            }
            if (Arrays.equals(g1Var.f3195b, e(i5))) {
                Object obj = this.f3211a[(i5 * 2) + 1];
                if (obj instanceof byte[]) {
                    return g1Var.a((byte[]) obj);
                }
                a2.l.u(obj);
                throw null;
            }
        }
    }

    public final void d(j1 j1Var) {
        int i5;
        int i6 = j1Var.f3212b;
        if (i6 == 0) {
            return;
        }
        Object[] objArr = this.f3211a;
        if (objArr != null) {
            i5 = objArr.length;
        } else {
            i5 = 0;
        }
        int i7 = this.f3212b;
        int i8 = i5 - (i7 * 2);
        if (i7 == 0 || i8 < i6 * 2) {
            b((i6 * 2) + (i7 * 2));
        }
        System.arraycopy(j1Var.f3211a, 0, this.f3211a, this.f3212b * 2, j1Var.f3212b * 2);
        this.f3212b += j1Var.f3212b;
    }

    public final byte[] e(int i5) {
        return (byte[]) this.f3211a[i5 * 2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r1 == r2) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(v3.g1 r5, java.io.Serializable r6) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            m2.d0.j(r5, r0)
            java.lang.String r0 = "value"
            m2.d0.j(r6, r0)
            int r0 = r4.f3212b
            int r1 = r0 * 2
            if (r1 == 0) goto L19
            java.lang.Object[] r2 = r4.f3211a
            if (r2 == 0) goto L16
            int r2 = r2.length
            goto L17
        L16:
            r2 = 0
        L17:
            if (r1 != r2) goto L24
        L19:
            int r0 = r0 * 4
            r1 = 8
            int r0 = java.lang.Math.max(r0, r1)
            r4.b(r0)
        L24:
            int r0 = r4.f3212b
            java.lang.Object[] r1 = r4.f3211a
            int r2 = r0 * 2
            byte[] r3 = r5.f3195b
            r1[r2] = r3
            byte[] r5 = r5.b(r6)
            java.lang.Object[] r6 = r4.f3211a
            int r0 = r0 * 2
            int r0 = r0 + 1
            r6[r0] = r5
            int r5 = r4.f3212b
            int r5 = r5 + 1
            r4.f3212b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.j1.f(v3.g1, java.io.Serializable):void");
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i5 = 0; i5 < this.f3212b; i5++) {
            if (i5 != 0) {
                sb.append(',');
            }
            byte[] e6 = e(i5);
            Charset charset = g1.c.f1340a;
            String str2 = new String(e6, charset);
            sb.append(str2);
            sb.append('=');
            if (str2.endsWith("-bin")) {
                Object obj = this.f3211a[(i5 * 2) + 1];
                if (obj instanceof byte[]) {
                    str = f3210e.c((byte[]) obj);
                } else {
                    a2.l.u(obj);
                    throw null;
                }
            } else {
                Object obj2 = this.f3211a[(i5 * 2) + 1];
                if (obj2 instanceof byte[]) {
                    str = new String((byte[]) obj2, charset);
                } else {
                    a2.l.u(obj2);
                    throw null;
                }
            }
            sb.append(str);
        }
        sb.append(')');
        return sb.toString();
    }
}
