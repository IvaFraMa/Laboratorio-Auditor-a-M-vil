package androidx.profileinstaller;

import a.a;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;
import u.h;
import w.b;
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // w.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // w.b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new a(14);
        }
        h.a(new q.b(this, 4, context.getApplicationContext()));
        return new a(14);
    }
}
