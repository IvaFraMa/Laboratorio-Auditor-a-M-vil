package e4;

import java.util.HashMap;
/* loaded from: classes.dex */
public final class m extends h1.b {
    public final HashMap c = new HashMap();

    public final double b() {
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            return 0.0d;
        }
        int i5 = 0;
        int i6 = 0;
        for (l lVar : hashMap.values()) {
            i6++;
            if (lVar.e()) {
                i5++;
            }
        }
        return (i5 / i6) * 100.0d;
    }
}
