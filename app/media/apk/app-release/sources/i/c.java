package i;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.example.proyectomovilesii.R;
import java.lang.reflect.InvocationTargetException;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f1430a;

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f1431b;
    public final boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1432d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1433e;

    /* renamed from: f  reason: collision with root package name */
    public final CharSequence f1434f;

    /* renamed from: g  reason: collision with root package name */
    public final PendingIntent f1435g;

    public c(String str, PendingIntent pendingIntent) {
        int i5;
        StringBuilder sb;
        IconCompat b6 = IconCompat.b(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.f1432d = true;
        this.f1431b = b6;
        int i6 = b6.f239a;
        if (i6 == -1 && (i5 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = b6.f240b;
            if (i5 >= 28) {
                i6 = l.c.c(obj);
            } else {
                try {
                    i6 = ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
                } catch (IllegalAccessException e6) {
                    e = e6;
                    sb = new StringBuilder("Unable to get icon type ");
                    sb.append(obj);
                    Log.e("IconCompat", sb.toString(), e);
                    this.f1434f = e.a(str);
                    this.f1435g = pendingIntent;
                    this.f1430a = bundle;
                    this.c = true;
                    this.f1432d = true;
                } catch (NoSuchMethodException e7) {
                    e = e7;
                    sb = new StringBuilder("Unable to get icon type ");
                    sb.append(obj);
                    Log.e("IconCompat", sb.toString(), e);
                    this.f1434f = e.a(str);
                    this.f1435g = pendingIntent;
                    this.f1430a = bundle;
                    this.c = true;
                    this.f1432d = true;
                } catch (InvocationTargetException e8) {
                    e = e8;
                    sb = new StringBuilder("Unable to get icon type ");
                    sb.append(obj);
                    Log.e("IconCompat", sb.toString(), e);
                    this.f1434f = e.a(str);
                    this.f1435g = pendingIntent;
                    this.f1430a = bundle;
                    this.c = true;
                    this.f1432d = true;
                }
            }
        }
        if (i6 == 2) {
            this.f1433e = b6.c();
        }
        this.f1434f = e.a(str);
        this.f1435g = pendingIntent;
        this.f1430a = bundle;
        this.c = true;
        this.f1432d = true;
    }
}
