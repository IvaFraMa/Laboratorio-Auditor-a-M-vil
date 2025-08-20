package v3;

import java.io.Serializable;
import java.util.List;
/* loaded from: classes.dex */
public final class w1 implements i1 {
    @Override // v3.i1
    public final byte[] a(Serializable serializable) {
        return ((y1) serializable).f3326a.f3299d;
    }

    @Override // v3.i1
    public final Object b(byte[] bArr) {
        int i5;
        byte b6;
        char c = 0;
        if (bArr.length == 1 && bArr[0] == 48) {
            return y1.f3315e;
        }
        int length = bArr.length;
        if (length != 1) {
            if (length == 2 && (b6 = bArr[0]) >= 48 && b6 <= 57) {
                i5 = (b6 - 48) * 10;
                c = 1;
            }
            return y1.f3317g.g("Unknown code ".concat(new String(bArr, g1.c.f1340a)));
        }
        i5 = 0;
        byte b7 = bArr[c];
        if (b7 >= 48 && b7 <= 57) {
            int i6 = (b7 - 48) + i5;
            List list = y1.f3314d;
            if (i6 < list.size()) {
                return (y1) list.get(i6);
            }
        }
        return y1.f3317g.g("Unknown code ".concat(new String(bArr, g1.c.f1340a)));
    }
}
