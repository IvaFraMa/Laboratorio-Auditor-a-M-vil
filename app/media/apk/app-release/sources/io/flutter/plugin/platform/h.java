package io.flutter.plugin.platform;

import android.view.Surface;
/* loaded from: classes.dex */
public interface h {
    long b();

    int getHeight();

    Surface getSurface();

    int getWidth();

    void h(int i5, int i6);

    void release();

    void scheduleFrame();
}
