package v3;

import java.nio.charset.Charset;
import java.util.BitSet;
/* loaded from: classes.dex */
public abstract class o0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f3241a = Charset.forName("US-ASCII");

    /* renamed from: b  reason: collision with root package name */
    public static final i1.c f3242b = j1.f3210e;

    public static h1 a(String str, x3.r1 r1Var) {
        boolean z5 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z5 = true;
        }
        BitSet bitSet = g1.f3193d;
        return new h1(str, z5, r1Var);
    }
}
