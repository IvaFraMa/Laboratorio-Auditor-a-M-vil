package j2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Trace;
import com.google.firebase.FirebaseCommonRegistrar;
import l1.k;
import p1.f;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1832a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1833b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i5, Object obj, String str) {
        this.f1832a = i5;
        this.f1833b = str;
        this.c = obj;
    }

    @Override // p1.f
    public final Object d(k kVar) {
        int i5;
        int i6 = this.f1832a;
        Object obj = this.c;
        String str = this.f1833b;
        switch (i6) {
            case 0:
                Context context = (Context) kVar.a(Context.class);
                int i7 = ((o.c) ((e) obj)).f2162a;
                String str2 = "";
                switch (i7) {
                    case 1:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            str2 = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                        break;
                    case 2:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null && Build.VERSION.SDK_INT >= 24) {
                            i5 = applicationInfo2.minSdkVersion;
                            str2 = String.valueOf(i5);
                            break;
                        }
                        break;
                    case 3:
                        int i8 = Build.VERSION.SDK_INT;
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            str2 = "tv";
                            break;
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            str2 = "watch";
                            break;
                        } else if (i8 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            str2 = "auto";
                            break;
                        } else if (i8 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            str2 = "embedded";
                            break;
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            str2 = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                        break;
                }
                return new a(str, str2);
            default:
                p1.c cVar = (p1.c) obj;
                try {
                    Trace.beginSection(str);
                    return cVar.f2390f.d(kVar);
                } finally {
                    Trace.endSection();
                }
        }
    }
}
