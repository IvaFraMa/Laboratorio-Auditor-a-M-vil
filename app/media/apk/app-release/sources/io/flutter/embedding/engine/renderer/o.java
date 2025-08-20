package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.p;
/* loaded from: classes.dex */
public final class o implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final long f1577a;

    /* renamed from: b  reason: collision with root package name */
    public int f1578b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1579d;

    /* renamed from: e  reason: collision with root package name */
    public Surface f1580e;

    /* renamed from: f  reason: collision with root package name */
    public final TextureRegistry$SurfaceTextureEntry f1581f;

    /* renamed from: g  reason: collision with root package name */
    public final Handler f1582g;

    /* renamed from: h  reason: collision with root package name */
    public final FlutterJNI f1583h;

    public o(long j5, Handler handler, FlutterJNI flutterJNI, i iVar) {
        this.f1577a = j5;
        this.f1582g = handler;
        this.f1583h = flutterJNI;
        this.f1581f = iVar;
    }

    public final void finalize() {
        try {
            if (this.f1579d) {
                return;
            }
            release();
            this.f1582g.post(new j(this.f1577a, this.f1583h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        if (this.f1580e == null) {
            this.f1580e = new Surface(this.f1581f.surfaceTexture());
        }
        return this.f1580e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f1581f.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f1578b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f1577a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f1581f.release();
        this.f1579d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f1583h.markTextureFrameAvailable(this.f1577a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(p pVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i5, int i6) {
        this.f1578b = i5;
        this.c = i6;
        this.f1581f.surfaceTexture().setDefaultBufferSize(i5, i6);
    }
}
