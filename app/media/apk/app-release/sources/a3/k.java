package a3;

import android.app.ActivityManager;
import android.view.DisplayCutout;
/* loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ ActivityManager.TaskDescription c(String str, int i5) {
        return new ActivityManager.TaskDescription(str, 0, i5);
    }

    public static /* bridge */ /* synthetic */ DisplayCutout j(Object obj) {
        return (DisplayCutout) obj;
    }

    public static /* bridge */ /* synthetic */ boolean t(Object obj) {
        return obj instanceof DisplayCutout;
    }
}
