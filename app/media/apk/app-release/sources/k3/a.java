package k3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.lifecycle.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import o.a0;
import q.w;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final l0 f1876a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f1877b;

    public a(Context context, l0 l0Var) {
        a0 a0Var = new a0(17, this);
        this.f1877b = context;
        this.f1876a = l0Var;
        l0Var.f281b = a0Var;
    }

    public static Locale a(String str) {
        String str2;
        String[] split = str.replace('_', '-').split("-", -1);
        String str3 = split[0];
        String str4 = "";
        int i5 = 1;
        if (split.length <= 1 || split[1].length() != 4) {
            str2 = "";
        } else {
            str2 = split[1];
            i5 = 2;
        }
        if (split.length > i5 && split[i5].length() >= 2 && split[i5].length() <= 3) {
            str4 = split[i5];
        }
        return new Locale(str3, str4, str2);
    }

    public final void b(Configuration configuration) {
        LocaleList locales;
        int size;
        Locale locale;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            locales = configuration.getLocales();
            size = locales.size();
            for (int i5 = 0; i5 < size; i5++) {
                locale = locales.get(i5);
                arrayList.add(locale);
            }
        } else {
            arrayList.add(configuration.locale);
        }
        l0 l0Var = this.f1876a;
        l0Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Locale locale2 = (Locale) it.next();
            locale2.getLanguage();
            locale2.getCountry();
            locale2.getVariant();
            arrayList2.add(locale2.getLanguage());
            arrayList2.add(locale2.getCountry());
            arrayList2.add(locale2.getScript());
            arrayList2.add(locale2.getVariant());
        }
        ((w) l0Var.f280a).d("setLocale", arrayList2, null);
    }
}
