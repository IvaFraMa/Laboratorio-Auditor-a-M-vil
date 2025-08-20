package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
/* loaded from: classes.dex */
public final class v implements h {

    /* renamed from: a  reason: collision with root package name */
    public final TextureRegistry$SurfaceTextureEntry f1700a;

    /* renamed from: b  reason: collision with root package name */
    public SurfaceTexture f1701b;
    public Surface c;

    /* renamed from: d  reason: collision with root package name */
    public int f1702d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f1703e = 0;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1704f = false;

    public v(io.flutter.embedding.engine.renderer.i iVar) {
        u uVar = new u(this);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1700a = iVar;
            this.f1701b = iVar.f1550b.surfaceTexture();
            iVar.f1551d = uVar;
            return;
        }
        throw new UnsupportedOperationException("Platform views cannot be displayed below API level 23You can prevent this issue by setting `minSdkVersion: 23` in build.gradle.");
    }

    @Override // io.flutter.plugin.platform.h
    public final long b() {
        return this.f1700a.id();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f1703e;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        boolean isReleased;
        Surface surface = this.c;
        if (surface == null || this.f1704f) {
            if (surface != null) {
                surface.release();
                this.c = null;
            }
            this.c = new Surface(this.f1701b);
            this.f1704f = false;
        }
        SurfaceTexture surfaceTexture = this.f1701b;
        if (surfaceTexture != null) {
            isReleased = surfaceTexture.isReleased();
            if (!isReleased) {
                return this.c;
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f1702d;
    }

    @Override // io.flutter.plugin.platform.h
    public final void h(int i5, int i6) {
        this.f1702d = i5;
        this.f1703e = i6;
        SurfaceTexture surfaceTexture = this.f1701b;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i5, i6);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        this.f1701b = null;
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
            this.c = null;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final /* synthetic */ void scheduleFrame() {
    }
}
