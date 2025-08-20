package j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
/* loaded from: classes.dex */
public abstract class c {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
        if (r1 != 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a(android.content.Context r7, android.content.BroadcastReceiver r8, android.content.IntentFilter r9, java.lang.String r10, android.os.Handler r11, int r12) {
        /*
            r0 = r12 & 4
            if (r0 == 0) goto Lab
            if (r10 != 0) goto Lab
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = r7.getPackageName()
            r10.append(r12)
            java.lang.String r12 = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            int r12 = android.os.Process.myPid()
            int r0 = android.os.Process.myUid()
            java.lang.String r1 = r7.getPackageName()
            int r12 = r7.checkPermission(r10, r12, r0)
            r2 = -1
            if (r12 == r2) goto L9d
            int r12 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r12 < r2) goto L39
            java.lang.String r3 = i.a.d(r10)
            goto L3a
        L39:
            r3 = 0
        L3a:
            if (r3 != 0) goto L3d
            goto L98
        L3d:
            if (r1 != 0) goto L4f
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            java.lang.String[] r1 = r1.getPackagesForUid(r0)
            if (r1 == 0) goto L9d
            int r4 = r1.length
            if (r4 <= 0) goto L9d
            r4 = 0
            r1 = r1[r4]
        L4f:
            int r4 = android.os.Process.myUid()
            java.lang.String r5 = r7.getPackageName()
            java.lang.Class<android.app.AppOpsManager> r6 = android.app.AppOpsManager.class
            if (r4 != r0) goto L8a
            boolean r4 = java.util.Objects.equals(r5, r1)
            if (r4 == 0) goto L8a
            r4 = 29
            if (r12 < r4) goto L7d
            android.app.AppOpsManager r12 = i.b.c(r7)
            int r2 = android.os.Binder.getCallingUid()
            int r1 = i.b.a(r12, r3, r2, r1)
            if (r1 == 0) goto L74
            goto L96
        L74:
            java.lang.String r1 = i.b.b(r7)
            int r1 = i.b.a(r12, r3, r0, r1)
            goto L96
        L7d:
            if (r12 < r2) goto L9d
            java.lang.Object r12 = i.a.a(r7, r6)
            android.app.AppOpsManager r12 = (android.app.AppOpsManager) r12
            int r1 = i.a.c(r12, r3, r1)
            goto L96
        L8a:
            if (r12 < r2) goto L9d
            java.lang.Object r12 = i.a.a(r7, r6)
            android.app.AppOpsManager r12 = (android.app.AppOpsManager) r12
            int r1 = i.a.c(r12, r3, r1)
        L96:
            if (r1 != 0) goto L9d
        L98:
            android.content.Intent r7 = r7.registerReceiver(r8, r9, r10, r11)
            return r7
        L9d:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r8 = "Permission "
            java.lang.String r9 = " is required by your application to receive broadcasts, please add it to your manifest"
            java.lang.String r8 = a2.l.n(r8, r10, r9)
            r7.<init>(r8)
            throw r7
        Lab:
            r5 = r12 & 1
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            android.content.Intent r7 = r0.registerReceiver(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j.c.a(android.content.Context, android.content.BroadcastReceiver, android.content.IntentFilter, java.lang.String, android.os.Handler, int):android.content.Intent");
    }

    public static ComponentName b(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }
}
