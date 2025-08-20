package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
/* loaded from: classes.dex */
public final class i implements TextureRegistry$SurfaceTextureEntry, io.flutter.view.o {

    /* renamed from: a  reason: collision with root package name */
    public final long f1549a;

    /* renamed from: b  reason: collision with root package name */
    public final SurfaceTextureWrapper f1550b;
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public io.flutter.view.o f1551d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l f1552e;

    public i(l lVar, long j5, SurfaceTexture surfaceTexture) {
        this.f1552e = lVar;
        this.f1549a = j5;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new d(this, 1));
        this.f1550b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                i iVar = i.this;
                if (!iVar.c) {
                    l lVar2 = iVar.f1552e;
                    if (lVar2.f1570a.isAttached()) {
                        iVar.f1550b.markDirty();
                        lVar2.f1570a.scheduleFrame();
                    }
                }
            }
        }, new Handler());
    }

    public final void finalize() {
        try {
            if (this.c) {
                return;
            }
            l lVar = this.f1552e;
            lVar.f1573e.post(new j(this.f1549a, lVar.f1570a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f1549a;
    }

    @Override // io.flutter.view.o
    public final void onTrimMemory(int i5) {
        io.flutter.view.o oVar = this.f1551d;
        if (oVar != null) {
            oVar.onTrimMemory(i5);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.c) {
            return;
        }
        this.f1550b.release();
        l lVar = this.f1552e;
        lVar.f1570a.unregisterTexture(this.f1549a);
        lVar.f(this);
        this.c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(io.flutter.view.n nVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(io.flutter.view.o oVar) {
        this.f1551d = oVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f1550b.surfaceTexture();
    }
}
