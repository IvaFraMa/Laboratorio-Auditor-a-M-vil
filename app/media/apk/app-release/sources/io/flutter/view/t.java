package io.flutter.view;

import android.view.Choreographer;
/* loaded from: classes.dex */
public final class t implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public long f1810a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f1811b;

    public t(u uVar, long j5) {
        this.f1811b = uVar;
        this.f1810a = j5;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        long j6;
        long nanoTime = System.nanoTime() - j5;
        if (nanoTime < 0) {
            j6 = 0;
        } else {
            j6 = nanoTime;
        }
        u uVar = this.f1811b;
        uVar.f1815b.onVsync(j6, uVar.f1814a, this.f1810a);
        uVar.c = this;
    }
}
