package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class j implements Runnable {
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final FlutterJNI f1553d;

    public j(long j5, FlutterJNI flutterJNI) {
        this.c = j5;
        this.f1553d = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f1553d;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.c);
        }
    }
}
