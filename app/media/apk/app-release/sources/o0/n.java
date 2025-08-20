package o0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.example.proyectomovilesii.R;
import java.util.Locale;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final g.l f2269a = new g.l();

    /* renamed from: b  reason: collision with root package name */
    public static Locale f2270b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = (Context) t0.b.a(context).f2161b;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i5) {
        return context.getResources().getString(i5 != 1 ? i5 != 2 ? i5 != 3 ? 17039370 : R.string.common_google_play_services_enable_button : R.string.common_google_play_services_update_button : R.string.common_google_play_services_install_button);
    }

    public static String c(Context context, int i5) {
        Resources resources = context.getResources();
        String a6 = a(context);
        if (i5 != 1) {
            if (i5 == 2) {
                return m2.d0.u(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, a6);
            } else if (i5 != 3) {
                if (i5 != 5) {
                    if (i5 != 7) {
                        if (i5 != 9) {
                            if (i5 != 20) {
                                switch (i5) {
                                    case 16:
                                        return e(context, "common_google_play_services_api_unavailable_text", a6);
                                    case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                        return e(context, "common_google_play_services_sign_in_failed_text", a6);
                                    case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                        return resources.getString(R.string.common_google_play_services_updating_text, a6);
                                    default:
                                        return resources.getString(R.string.common_google_play_services_unknown_issue, a6);
                                }
                            }
                            return e(context, "common_google_play_services_restricted_profile_text", a6);
                        }
                        return resources.getString(R.string.common_google_play_services_unsupported_text, a6);
                    }
                    return e(context, "common_google_play_services_network_error_text", a6);
                }
                return e(context, "common_google_play_services_invalid_account_text", a6);
            } else {
                return resources.getString(R.string.common_google_play_services_enable_text, a6);
            }
        }
        return resources.getString(R.string.common_google_play_services_install_text, a6);
    }

    public static String d(Context context, int i5) {
        String str;
        Resources resources = context.getResources();
        switch (i5) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return f(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return f(context, "common_google_play_services_network_error_title");
            case 8:
                str = "Internal error occurred. Please see logs for detailed information";
                break;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                str = "Google Play services is invalid. Cannot recover.";
                break;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                str = "Developer error occurred. Please see logs for detailed information";
                break;
            case 11:
                str = "The application is not licensed to the user.";
                break;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                str = "Unexpected error code " + i5;
                break;
            case 16:
                str = "One of the API components you attempted to connect to is not available.";
                break;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return f(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return f(context, "common_google_play_services_restricted_profile_title");
        }
        Log.e("GoogleApiAvailability", str);
        return null;
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String f6 = f(context, str);
        if (f6 == null) {
            f6 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, f6, str2);
    }

    public static String f(Context context, String str) {
        m.e eVar;
        Resources resources;
        g.l lVar = f2269a;
        synchronized (lVar) {
            try {
                Configuration configuration = context.getResources().getConfiguration();
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 24) {
                    eVar = new m.e(new m.h(m.b.a(configuration)));
                } else {
                    Locale[] localeArr = {configuration.locale};
                    if (i5 >= 24) {
                        int i6 = m.e.f1952b;
                        eVar = new m.e(new m.h(m.d.a(localeArr)));
                    } else {
                        eVar = new m.e(new m.f(localeArr));
                    }
                }
                Locale locale = eVar.f1953a.get();
                if (!locale.equals(f2270b)) {
                    lVar.clear();
                    f2270b = locale;
                }
                String str2 = (String) lVar.getOrDefault(str, null);
                if (str2 != null) {
                    return str2;
                }
                int i7 = l0.h.c;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources == null) {
                    return null;
                }
                int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    return null;
                }
                String string = resources.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    return null;
                }
                f2269a.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
