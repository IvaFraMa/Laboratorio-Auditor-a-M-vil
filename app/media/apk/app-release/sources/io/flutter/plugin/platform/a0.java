package io.flutter.plugin.platform;

import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
/* loaded from: classes.dex */
public final class a0 implements WindowManager {

    /* renamed from: a  reason: collision with root package name */
    public final WindowManager f1639a;

    /* renamed from: b  reason: collision with root package name */
    public final p f1640b;

    public a0(WindowManager windowManager, p pVar) {
        this.f1639a = windowManager;
        this.f1640b = pVar;
    }

    @Override // android.view.WindowManager
    /* renamed from: a */
    public final void addCrossWindowBlurEnabledListener(Executor executor, Consumer consumer) {
        this.f1639a.addCrossWindowBlurEnabledListener(executor, consumer);
    }

    @Override // android.view.WindowManager
    /* renamed from: b */
    public final void addCrossWindowBlurEnabledListener(Consumer consumer) {
        this.f1639a.addCrossWindowBlurEnabledListener(consumer);
    }

    @Override // android.view.ViewManager
    /* renamed from: c */
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f1640b;
        if (pVar == null) {
            Log.w("PlatformViewsController", "Embedded view called addView while detached from presentation");
        } else {
            pVar.addView(view, layoutParams);
        }
    }

    @Override // android.view.WindowManager
    /* renamed from: d */
    public final void removeCrossWindowBlurEnabledListener(Consumer consumer) {
        this.f1639a.removeCrossWindowBlurEnabledListener(consumer);
    }

    @Override // android.view.ViewManager
    /* renamed from: e */
    public final void removeView(View view) {
        p pVar = this.f1640b;
        if (pVar == null) {
            Log.w("PlatformViewsController", "Embedded view called removeView while detached from presentation");
        } else {
            pVar.removeView(view);
        }
    }

    @Override // android.view.WindowManager
    /* renamed from: f */
    public final void removeViewImmediate(View view) {
        if (this.f1640b == null) {
            Log.w("PlatformViewsController", "Embedded view called removeViewImmediate while detached from presentation");
            return;
        }
        view.clearAnimation();
        this.f1640b.removeView(view);
    }

    @Override // android.view.ViewManager
    /* renamed from: g */
    public final void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f1640b;
        if (pVar == null) {
            Log.w("PlatformViewsController", "Embedded view called updateViewLayout while detached from presentation");
        } else {
            pVar.updateViewLayout(view, layoutParams);
        }
    }

    @Override // android.view.WindowManager
    public final WindowMetrics getCurrentWindowMetrics() {
        WindowMetrics currentWindowMetrics;
        currentWindowMetrics = this.f1639a.getCurrentWindowMetrics();
        return currentWindowMetrics;
    }

    @Override // android.view.WindowManager
    public final Display getDefaultDisplay() {
        return this.f1639a.getDefaultDisplay();
    }

    @Override // android.view.WindowManager
    public final WindowMetrics getMaximumWindowMetrics() {
        WindowMetrics maximumWindowMetrics;
        maximumWindowMetrics = this.f1639a.getMaximumWindowMetrics();
        return maximumWindowMetrics;
    }

    @Override // android.view.WindowManager
    public final boolean isCrossWindowBlurEnabled() {
        boolean isCrossWindowBlurEnabled;
        isCrossWindowBlurEnabled = this.f1639a.isCrossWindowBlurEnabled();
        return isCrossWindowBlurEnabled;
    }
}
