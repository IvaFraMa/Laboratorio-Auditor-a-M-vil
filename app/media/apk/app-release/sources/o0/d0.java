package o0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: d  reason: collision with root package name */
    public static final Uri f2207d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a  reason: collision with root package name */
    public final String f2208a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2209b;
    public final boolean c;

    public d0(String str, String str2, boolean z5) {
        t0.a.h(str);
        this.f2208a = str;
        t0.a.h(str2);
        this.f2209b = str2;
        this.c = z5;
    }

    public final Intent a(Context context) {
        Bundle bundle;
        String str = this.f2208a;
        if (str != null) {
            if (this.c) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("serviceActionBundleKey", str);
                try {
                    bundle = context.getContentResolver().call(f2207d, "serviceIntentCall", (String) null, bundle2);
                } catch (IllegalArgumentException e6) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e6.toString()));
                    bundle = null;
                }
                r1 = bundle != null ? (Intent) bundle.getParcelable("serviceResponseIntentKey") : null;
                if (r1 == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
                }
            }
            return r1 == null ? new Intent(str).setPackage(this.f2209b) : r1;
        }
        return new Intent().setComponent(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            return x4.x.m(this.f2208a, d0Var.f2208a) && x4.x.m(this.f2209b, d0Var.f2209b) && x4.x.m(null, null) && this.c == d0Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2208a, this.f2209b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.f2208a;
        if (str != null) {
            return str;
        }
        t0.a.k(null);
        throw null;
    }
}
