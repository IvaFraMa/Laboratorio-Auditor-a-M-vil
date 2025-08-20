package y3;

import v3.b1;
import v3.c1;
/* loaded from: classes.dex */
public final class j extends c1 {
    @Override // v3.c1
    public b1 a(String str) {
        return new i(str);
    }

    @Override // v3.c1
    public boolean b() {
        return true;
    }

    @Override // v3.c1
    public int c() {
        try {
            Class.forName("android.app.Application", false, j.class.getClassLoader());
            return 8;
        } catch (Exception unused) {
            return 3;
        }
    }
}
