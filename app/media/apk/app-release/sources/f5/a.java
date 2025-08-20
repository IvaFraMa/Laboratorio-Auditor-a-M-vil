package f5;

import e5.e;
import h4.i;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f1277a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(w4.a.f3383a);
        i.f(bytes, "this as java.lang.String).getBytes(charset)");
        f1277a = bytes;
    }

    public static final String a(e eVar, long j5) {
        if (j5 > 0) {
            long j6 = j5 - 1;
            if (eVar.b(j6) == 13) {
                String q3 = eVar.q(j6, w4.a.f3383a);
                eVar.l(2L);
                return q3;
            }
        }
        String q5 = eVar.q(j5, w4.a.f3383a);
        eVar.l(1L);
        return q5;
    }
}
