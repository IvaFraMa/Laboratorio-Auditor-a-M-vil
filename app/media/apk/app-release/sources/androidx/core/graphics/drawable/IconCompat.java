package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import l.a;
import l.c;
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f238k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    public Object f240b;

    /* renamed from: j  reason: collision with root package name */
    public String f247j;

    /* renamed from: a  reason: collision with root package name */
    public int f239a = -1;
    public byte[] c = null;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f241d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f242e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f243f = 0;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f244g = null;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f245h = f238k;

    /* renamed from: i  reason: collision with root package name */
    public String f246i = null;

    public static Bitmap a(Bitmap bitmap, boolean z5) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z5) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.core.graphics.drawable.IconCompat, androidx.versionedparcelable.CustomVersionedParcelable] */
    public static IconCompat b(int i5) {
        if (i5 != 0) {
            ?? customVersionedParcelable = new CustomVersionedParcelable();
            customVersionedParcelable.c = null;
            customVersionedParcelable.f241d = null;
            customVersionedParcelable.f243f = 0;
            customVersionedParcelable.f244g = null;
            customVersionedParcelable.f245h = f238k;
            customVersionedParcelable.f246i = null;
            customVersionedParcelable.f239a = 2;
            customVersionedParcelable.f242e = i5;
            customVersionedParcelable.f240b = "";
            customVersionedParcelable.f247j = "";
            return customVersionedParcelable;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int c() {
        int i5;
        int i6 = this.f239a;
        if (i6 == -1 && (i5 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f240b;
            if (i5 >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            }
        } else if (i6 == 2) {
            return this.f242e;
        } else {
            throw new IllegalStateException("called getResId() on " + this);
        }
    }

    public final Uri d() {
        int i5 = this.f239a;
        if (i5 != -1 || Build.VERSION.SDK_INT < 23) {
            if (i5 == 4 || i5 == 6) {
                return Uri.parse((String) this.f240b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        return a.a(this.f240b);
    }

    public final String toString() {
        String str;
        int height;
        if (this.f239a == -1) {
            return String.valueOf(this.f240b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f239a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f239a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f240b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f240b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f247j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f242e);
                if (this.f243f != 0) {
                    sb.append(" off=");
                    height = this.f243f;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f240b);
                break;
        }
        if (this.f244g != null) {
            sb.append(" tint=");
            sb.append(this.f244g);
        }
        if (this.f245h != f238k) {
            sb.append(" mode=");
            sb.append(this.f245h);
        }
        sb.append(")");
        return sb.toString();
    }
}
