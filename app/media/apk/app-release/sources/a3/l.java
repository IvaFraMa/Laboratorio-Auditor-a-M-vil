package a3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;
/* loaded from: classes.dex */
public class l extends View implements io.flutter.embedding.engine.renderer.n {

    /* renamed from: a  reason: collision with root package name */
    public ImageReader f111a;

    /* renamed from: b  reason: collision with root package name */
    public Image f112b;
    public Bitmap c;

    /* renamed from: d  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f113d;

    /* renamed from: e  reason: collision with root package name */
    public final int f114e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f115f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, int i5, int i6, int i7) {
        super(context, null);
        ImageReader f6 = f(i5, i6);
        this.f115f = false;
        this.f111a = f6;
        this.f114e = i7;
        setAlpha(0.0f);
    }

    public static ImageReader f(int i5, int i6) {
        ImageReader newInstance;
        if (i5 <= 0) {
            Log.w("FlutterImageView", String.format(Locale.US, "ImageReader width must be greater than 0, but given width=%d, set width=1", Integer.valueOf(i5)));
            i5 = 1;
        }
        if (i6 <= 0) {
            Log.w("FlutterImageView", String.format(Locale.US, "ImageReader height must be greater than 0, but given height=%d, set height=1", Integer.valueOf(i6)));
            i6 = 1;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            newInstance = ImageReader.newInstance(i5, i6, 1, 3, 768L);
            return newInstance;
        }
        return ImageReader.newInstance(i5, i6, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        if (q.c0.d(this.f114e) == 0) {
            Surface surface = this.f111a.getSurface();
            lVar.c = surface;
            lVar.f1570a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f113d = lVar;
        this.f115f = true;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
        if (!this.f115f) {
            return;
        }
        setAlpha(0.0f);
        e();
        this.c = null;
        Image image = this.f112b;
        if (image != null) {
            image.close();
            this.f112b = null;
        }
        invalidate();
        this.f115f = false;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
    }

    public final boolean e() {
        if (!this.f115f) {
            return false;
        }
        Image acquireLatestImage = this.f111a.acquireLatestImage();
        if (acquireLatestImage != null) {
            Image image = this.f112b;
            if (image != null) {
                image.close();
                this.f112b = null;
            }
            this.f112b = acquireLatestImage;
            invalidate();
        }
        if (acquireLatestImage == null) {
            return false;
        }
        return true;
    }

    public final void g(int i5, int i6) {
        if (this.f113d == null) {
            return;
        }
        if (i5 == this.f111a.getWidth() && i6 == this.f111a.getHeight()) {
            return;
        }
        Image image = this.f112b;
        if (image != null) {
            image.close();
            this.f112b = null;
        }
        this.f111a.close();
        this.f111a = f(i5, i6);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f113d;
    }

    public ImageReader getImageReader() {
        return this.f111a;
    }

    public Surface getSurface() {
        return this.f111a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        HardwareBuffer hardwareBuffer;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        Bitmap wrapHardwareBuffer;
        super.onDraw(canvas);
        Image image = this.f112b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                hardwareBuffer = image.getHardwareBuffer();
                named = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(named);
                wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
                this.c = wrapHardwareBuffer;
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f112b.getHeight();
                    Bitmap bitmap = this.c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.c.getHeight() != height) {
                        this.c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        if ((i5 != this.f111a.getWidth() || i6 != this.f111a.getHeight()) && this.f114e == 1 && this.f115f) {
            g(i5, i6);
            io.flutter.embedding.engine.renderer.l lVar = this.f113d;
            Surface surface = this.f111a.getSurface();
            lVar.c = surface;
            lVar.f1570a.onSurfaceWindowChanged(surface);
        }
    }
}
