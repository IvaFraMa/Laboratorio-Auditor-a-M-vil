package m0;

import android.content.Context;
import android.os.Build;
import androidx.lifecycle.l0;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import o0.m;
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1959a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1960b;
    public final l0 c;

    /* renamed from: d  reason: collision with root package name */
    public final a f1961d;

    /* renamed from: e  reason: collision with root package name */
    public final n0.a f1962e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1963f;

    /* renamed from: g  reason: collision with root package name */
    public final l1.b f1964g;

    /* renamed from: h  reason: collision with root package name */
    public final n0.e f1965h;

    public e(Context context, l0 l0Var, d dVar) {
        boolean z5;
        m mVar = m.f2267b;
        if (context != null) {
            t0.a.j(l0Var, "Api must not be null.");
            if (dVar != null) {
                this.f1959a = context.getApplicationContext();
                if (Build.VERSION.SDK_INT >= 30) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String str = null;
                if (z5) {
                    try {
                        str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                }
                this.f1960b = str;
                this.c = l0Var;
                this.f1961d = mVar;
                this.f1962e = new n0.a(l0Var, str);
                n0.e e6 = n0.e.e(this.f1959a);
                this.f1965h = e6;
                this.f1963f = e6.f2060h.getAndIncrement();
                this.f1964g = dVar.f1958a;
                w0.e eVar = e6.f2065m;
                eVar.sendMessage(eVar.obtainMessage(7, this));
                return;
            }
            throw new NullPointerException("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        }
        throw new NullPointerException("Null context is not permitted.");
    }

    public final o0.d a() {
        o0.d dVar = new o0.d();
        dVar.c = null;
        Set emptySet = Collections.emptySet();
        if (((g.c) dVar.f2204d) == null) {
            dVar.f2204d = new g.c(0);
        }
        ((g.c) dVar.f2204d).addAll(emptySet);
        Context context = this.f1959a;
        dVar.f2205e = context.getClass().getName();
        dVar.f2203b = context.getPackageName();
        return dVar;
    }
}
