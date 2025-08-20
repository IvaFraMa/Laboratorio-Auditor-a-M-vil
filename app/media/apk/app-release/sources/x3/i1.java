package x3;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes.dex */
public final class i1 extends v3.q1 {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f3777a;

    static {
        boolean z5 = false;
        try {
            Class.forName("android.app.Application", false, i1.class.getClassLoader());
            z5 = true;
        } catch (Exception unused) {
        }
        f3777a = z5;
    }

    @Override // v3.q1
    public Collection W() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // v3.q1
    public boolean X() {
        return true;
    }

    @Override // v3.q1
    public int Y() {
        return 5;
    }
}
