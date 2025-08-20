package o;

import android.view.View;
import android.view.Window;
/* loaded from: classes.dex */
public final class y extends x {
    @Override // a.a
    public final void k(boolean z5) {
        Window window = this.f2192b;
        if (z5) {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            return;
        }
        View decorView2 = window.getDecorView();
        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
    }
}
