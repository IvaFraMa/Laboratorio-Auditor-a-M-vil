package m;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
/* loaded from: classes.dex */
public final class f implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final Locale[] f1954b = new Locale[0];

    /* renamed from: a  reason: collision with root package name */
    public final Locale[] f1955a;

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        int i5 = e.f1952b;
        String[] split = "en-Latn".split("-", -1);
        if (split.length > 2) {
            new Locale(split[0], split[1], split[2]);
        } else if (split.length > 1) {
            new Locale(split[0], split[1]);
        } else if (split.length == 1) {
            new Locale(split[0]);
        } else {
            throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
        }
    }

    public f(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f1955a = f1954b;
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < localeArr.length; i5++) {
            Locale locale = localeArr[i5];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    locale2.getLanguage();
                    String country = locale2.getCountry();
                    if (country != null && !country.isEmpty()) {
                        locale2.getCountry();
                    }
                    hashSet.add(locale2);
                }
            } else {
                throw new NullPointerException("list[" + i5 + "] is null");
            }
        }
        this.f1955a = (Locale[]) arrayList.toArray(new Locale[0]);
    }

    @Override // m.g
    public final Object a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            Locale[] localeArr = ((f) obj).f1955a;
            Locale[] localeArr2 = this.f1955a;
            if (localeArr2.length != localeArr.length) {
                return false;
            }
            for (int i5 = 0; i5 < localeArr2.length; i5++) {
                if (!localeArr2[i5].equals(localeArr[i5])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // m.g
    public final Locale get() {
        Locale[] localeArr = this.f1955a;
        if (localeArr.length > 0) {
            return localeArr[0];
        }
        return null;
    }

    public final int hashCode() {
        int i5 = 1;
        for (Locale locale : this.f1955a) {
            i5 = (i5 * 31) + locale.hashCode();
        }
        return i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i5 = 0;
        while (true) {
            Locale[] localeArr = this.f1955a;
            if (i5 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i5]);
            if (i5 < localeArr.length - 1) {
                sb.append(',');
            }
            i5++;
        }
    }
}
