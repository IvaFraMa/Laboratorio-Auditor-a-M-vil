package m;

import a3.s;
import android.os.Build;
import java.util.Locale;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f1952b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final g f1953a;

    static {
        Locale[] localeArr = new Locale[0];
        if (Build.VERSION.SDK_INT >= 24) {
            s.f(d.a(localeArr));
        } else {
            new f(localeArr);
        }
    }

    public e(g gVar) {
        this.f1953a = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (this.f1953a.equals(((e) obj).f1953a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1953a.hashCode();
    }

    public final String toString() {
        return this.f1953a.toString();
    }
}
