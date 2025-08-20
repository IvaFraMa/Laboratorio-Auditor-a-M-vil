package io.flutter.view;

import android.hardware.display.DisplayManager;
/* loaded from: classes.dex */
public final class s implements DisplayManager.DisplayListener {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayManager f1808a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f1809b;

    public s(u uVar, DisplayManager displayManager) {
        this.f1809b = uVar;
        this.f1808a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i5) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i5) {
        if (i5 == 0) {
            float refreshRate = this.f1808a.getDisplay(0).getRefreshRate();
            u uVar = this.f1809b;
            uVar.f1814a = (long) (1.0E9d / refreshRate);
            uVar.f1815b.setRefreshRateFPS(refreshRate);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i5) {
    }
}
