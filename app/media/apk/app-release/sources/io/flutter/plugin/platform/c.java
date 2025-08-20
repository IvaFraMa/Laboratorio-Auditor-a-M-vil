package io.flutter.plugin.platform;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
/* loaded from: classes.dex */
public final class c implements h {

    /* renamed from: a  reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f1642a;

    /* renamed from: b  reason: collision with root package name */
    public ImageReader f1643b;
    public int c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f1644d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f1645e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    public final b f1646f = new b(this);

    public c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f1642a = textureRegistry$ImageTextureEntry;
    }

    @Override // io.flutter.plugin.platform.h
    public final long b() {
        return this.f1642a.id();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f1644d;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        return this.f1643b.getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.c;
    }

    @Override // io.flutter.plugin.platform.h
    public final void h(int i5, int i6) {
        ImageReader newInstance;
        ImageReader imageReader = this.f1643b;
        if (imageReader != null && this.c == i5 && this.f1644d == i6) {
            return;
        }
        if (imageReader != null) {
            this.f1642a.pushImage(null);
            this.f1643b.close();
            this.f1643b = null;
        }
        this.c = i5;
        this.f1644d = i6;
        int i7 = Build.VERSION.SDK_INT;
        Handler handler = this.f1645e;
        b bVar = this.f1646f;
        if (i7 >= 33) {
            a3.c.g();
            ImageReader.Builder c = a3.c.c(this.c, this.f1644d);
            c.setMaxImages(4);
            c.setImageFormat(34);
            c.setUsage(256L);
            newInstance = c.build();
            newInstance.setOnImageAvailableListener(bVar, handler);
        } else if (i7 >= 29) {
            newInstance = ImageReader.newInstance(i5, i6, 34, 4, 256L);
            newInstance.setOnImageAvailableListener(bVar, handler);
        } else {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f1643b = newInstance;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        if (this.f1643b != null) {
            this.f1642a.pushImage(null);
            this.f1643b.close();
            this.f1643b = null;
        }
        this.f1642a = null;
    }

    @Override // io.flutter.plugin.platform.h
    public final /* synthetic */ void scheduleFrame() {
    }
}
