package io.flutter.view;

import android.app.NotificationChannel;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ NotificationChannel b(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* synthetic */ Locale.LanguageRange f(String str) {
        return new Locale.LanguageRange(str);
    }

    public static /* synthetic */ void h() {
    }
}
