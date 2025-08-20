package e4;

import java.net.SocketAddress;
import java.util.Arrays;
import java.util.List;
import m2.d0;
import v3.c0;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f1139a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1140b;

    public k(c0 c0Var) {
        d0.j(c0Var, "eag");
        List<SocketAddress> list = c0Var.f3158a;
        this.f1139a = new String[list.size()];
        int i5 = 0;
        for (SocketAddress socketAddress : list) {
            this.f1139a[i5] = socketAddress.toString();
            i5++;
        }
        Arrays.sort(this.f1139a);
        this.f1140b = Arrays.hashCode(this.f1139a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof k)) {
            k kVar = (k) obj;
            if (kVar.f1140b == this.f1140b) {
                String[] strArr = kVar.f1139a;
                int length = strArr.length;
                String[] strArr2 = this.f1139a;
                if (length == strArr2.length) {
                    return Arrays.equals(strArr, strArr2);
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1140b;
    }

    public final String toString() {
        return Arrays.toString(this.f1139a);
    }
}
