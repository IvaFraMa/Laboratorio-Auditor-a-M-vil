package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;
import o.a0;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: e  reason: collision with root package name */
    public static u f1812e;

    /* renamed from: f  reason: collision with root package name */
    public static s f1813f;

    /* renamed from: b  reason: collision with root package name */
    public final FlutterJNI f1815b;

    /* renamed from: a  reason: collision with root package name */
    public long f1814a = -1;
    public t c = new t(this, 0);

    /* renamed from: d  reason: collision with root package name */
    public final a0 f1816d = new a0(20, this);

    public u(FlutterJNI flutterJNI) {
        this.f1815b = flutterJNI;
    }

    public static u a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f1812e == null) {
            f1812e = new u(flutterJNI);
        }
        if (f1813f == null) {
            u uVar = f1812e;
            Objects.requireNonNull(uVar);
            s sVar = new s(uVar, displayManager);
            f1813f = sVar;
            displayManager.registerDisplayListener(sVar, null);
        }
        if (f1812e.f1814a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f1812e.f1814a = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f1812e;
    }
}
