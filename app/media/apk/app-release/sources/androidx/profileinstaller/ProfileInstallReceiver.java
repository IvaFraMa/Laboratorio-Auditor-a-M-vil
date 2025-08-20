package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import d.a;
import java.io.File;
import o.k;
import u.e;
import x4.x;
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        File cacheDir;
        int i5;
        Context createDeviceProtectedStorageContext;
        int i6;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            e.p(context, new a(2), new k(1, this), true);
        } else if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    k kVar = new k(1, this);
                    try {
                        e.d(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        new u.a(10, 1, kVar, null).run();
                    } catch (PackageManager.NameNotFoundException e6) {
                        new u.a(7, 1, kVar, e6).run();
                    }
                } else if ("DELETE_SKIP_FILE".equals(string)) {
                    k kVar2 = new k(1, this);
                    new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                    new u.a(11, 1, kVar2, null).run();
                }
            }
        } else if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            k kVar3 = new k(1, this);
            if (Build.VERSION.SDK_INT >= 24) {
                Process.sendSignal(Process.myPid(), 10);
                i6 = 12;
            } else {
                i6 = 13;
            }
            kVar3.f(i6, null);
        } else if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) && (extras = intent.getExtras()) != null) {
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            k kVar4 = new k(1, this);
            if ("DROP_SHADER_CACHE".equals(string2)) {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 24) {
                    createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                    cacheDir = createDeviceProtectedStorageContext.getCodeCacheDir();
                } else if (i7 >= 23) {
                    cacheDir = context.getCodeCacheDir();
                } else {
                    cacheDir = context.getCacheDir();
                }
                if (x.j(cacheDir)) {
                    i5 = 14;
                } else {
                    i5 = 15;
                }
                kVar4.f(i5, null);
                return;
            }
            kVar4.f(16, null);
        }
    }
}
