package o0;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class m implements m0.a {

    /* renamed from: b  reason: collision with root package name */
    public static final m f2267b = new m(null);

    /* renamed from: a  reason: collision with root package name */
    public final String f2268a;

    public /* synthetic */ m(String str) {
        this.f2268a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return x4.x.m(this.f2268a, ((m) obj).f2268a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2268a});
    }
}
