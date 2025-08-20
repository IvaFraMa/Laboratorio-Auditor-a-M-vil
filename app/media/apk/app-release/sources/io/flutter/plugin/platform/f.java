package io.flutter.plugin.platform;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import androidx.lifecycle.l0;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f1650a;

    /* renamed from: b  reason: collision with root package name */
    public final l0 f1651b;
    public final a3.h c;

    /* renamed from: d  reason: collision with root package name */
    public l1.k f1652d;

    /* renamed from: e  reason: collision with root package name */
    public int f1653e;

    public f(a3.e eVar, l0 l0Var, a3.e eVar2) {
        o.k kVar = new o.k(20, this);
        this.f1650a = eVar;
        this.f1651b = l0Var;
        l0Var.f281b = kVar;
        this.c = eVar2;
        this.f1653e = 1280;
    }

    public final void a(l1.k kVar) {
        a.a wVar;
        Window window = this.f1650a.getWindow();
        window.getDecorView();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            wVar = new o.z(window);
        } else if (i5 >= 26) {
            wVar = new o.w(window);
        } else if (i5 >= 23) {
            wVar = new o.w(window);
        } else {
            wVar = new o.w(window);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        if (i6 >= 23) {
            i3.d dVar = (i3.d) kVar.f1930b;
            if (dVar != null) {
                int ordinal = dVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        wVar.l(true);
                    }
                } else {
                    wVar.l(false);
                }
            }
            Integer num = (Integer) kVar.f1929a;
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
        }
        Boolean bool = (Boolean) kVar.c;
        if (bool != null && i6 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i6 >= 26) {
            i3.d dVar2 = (i3.d) kVar.f1932e;
            if (dVar2 != null) {
                int ordinal2 = dVar2.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        wVar.k(true);
                    }
                } else {
                    wVar.k(false);
                }
            }
            Integer num2 = (Integer) kVar.f1931d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = (Integer) kVar.f1933f;
        if (num3 != null && i6 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) kVar.f1934g;
        if (bool2 != null && i6 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f1652d = kVar;
    }

    public final void b() {
        this.f1650a.getWindow().getDecorView().setSystemUiVisibility(this.f1653e);
        l1.k kVar = this.f1652d;
        if (kVar != null) {
            a(kVar);
        }
    }
}
