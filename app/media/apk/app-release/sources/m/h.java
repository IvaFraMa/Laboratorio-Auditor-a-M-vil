package m;

import a3.s;
import android.os.LocaleList;
import java.util.Locale;
/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleList f1956a;

    public h(Object obj) {
        this.f1956a = s.f(obj);
    }

    @Override // m.g
    public final Object a() {
        return this.f1956a;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        equals = this.f1956a.equals(((g) obj).a());
        return equals;
    }

    @Override // m.g
    public final Locale get() {
        Locale locale;
        locale = this.f1956a.get(0);
        return locale;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f1956a.hashCode();
        return hashCode;
    }

    public final String toString() {
        String localeList;
        localeList = this.f1956a.toString();
        return localeList;
    }
}
