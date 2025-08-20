package h2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import t1.b;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1418a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f1419b;
    public final b c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1420d;

    public a(Context context, String str, b bVar) {
        boolean a6;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 24) {
            if (i5 >= 24) {
                context = j.b.a(context);
            } else {
                context = null;
            }
        }
        this.f1418a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f1419b = sharedPreferences;
        this.c = bVar;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            a6 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            a6 = a();
        }
        this.f1420d = a6;
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f1418a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [l1.b, java.lang.Object] */
    public final synchronized void b(boolean z5) {
        if (this.f1420d != z5) {
            this.f1420d = z5;
            this.c.a(new t1.a(new Object()));
        }
    }
}
