package x3;

import java.nio.charset.Charset;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class w1 extends b {

    /* renamed from: v  reason: collision with root package name */
    public static final v3.h1 f4086v = v3.o0.a(":status", new r1(1));

    /* renamed from: r  reason: collision with root package name */
    public v3.y1 f4087r;

    /* renamed from: s  reason: collision with root package name */
    public v3.j1 f4088s;

    /* renamed from: t  reason: collision with root package name */
    public Charset f4089t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f4090u;

    public static Charset k(v3.j1 j1Var) {
        String str = (String) j1Var.c(t1.f4034i);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return g1.c.f1341b;
    }

    public static v3.y1 l(v3.j1 j1Var) {
        char charAt;
        Integer num = (Integer) j1Var.c(f4086v);
        if (num == null) {
            return v3.y1.f3323m.g("Missing HTTP status code");
        }
        String str = (String) j1Var.c(t1.f4034i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                return null;
            }
        }
        v3.y1 g5 = t1.g(num.intValue());
        return g5.a("invalid content-type: " + str);
    }
}
