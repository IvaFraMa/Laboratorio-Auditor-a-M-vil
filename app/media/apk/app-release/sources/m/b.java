package m;

import android.content.res.Configuration;
import android.os.LocaleList;
/* loaded from: classes.dex */
public abstract class b {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, e eVar) {
        configuration.setLocales((LocaleList) eVar.f1953a.a());
    }
}
