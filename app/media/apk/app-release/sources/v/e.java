package v;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final e.g f3111a = new e.g();

    /* renamed from: b  reason: collision with root package name */
    public boolean f3112b;
    public Bundle c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3113d;

    public final Bundle a(String str) {
        if (this.f3113d) {
            Bundle bundle = this.c;
            if (bundle != null) {
                Bundle bundle2 = bundle.getBundle(str);
                Bundle bundle3 = this.c;
                if (bundle3 != null) {
                    bundle3.remove(str);
                }
                Bundle bundle4 = this.c;
                if (bundle4 == null || bundle4.isEmpty()) {
                    this.c = null;
                }
                return bundle2;
            }
            return null;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }
}
