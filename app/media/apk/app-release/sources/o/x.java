package o;

import android.view.View;
import android.view.Window;
/* loaded from: classes.dex */
public class x extends w {
    @Override // a.a
    public final void l(boolean z5) {
        Window window = this.f2192b;
        if (z5) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            return;
        }
        View decorView2 = window.getDecorView();
        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
    }
}
