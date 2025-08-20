package l0;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.l0;
import b1.z;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.protobuf.f2;
import com.google.protobuf.u;
import com.google.protobuf.v1;
import d2.x;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.SingleViewPresentation;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m2.a0;
import m2.i2;
import m2.k2;
import m2.w1;
import m2.x1;
import m2.z1;
import q.c0;
import q.w;
import s3.g2;
import x1.i0;
import x1.o0;
import x1.p0;
import z0.s;
import z0.t;
import z1.j1;
import z1.k0;
/* loaded from: classes.dex */
public final class j implements z1.e, j3.f, j3.b, j3.n, s3.o, g2 {
    public static j c;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1896a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1897b;

    /* JADX WARN: Type inference failed for: r2v2, types: [b1.k, java.lang.Object] */
    public j(int i5) {
        this.f1896a = i5;
        if (i5 == 9) {
            this.f1897b = new v0.j(10);
        } else if (i5 != 12) {
            if (i5 != 25) {
                if (i5 != 26) {
                    this.f1897b = new HashMap();
                    return;
                } else {
                    this.f1897b = new z();
                    return;
                }
            }
            ?? obj = new Object();
            obj.f340j = true;
            obj.f341k = 0.0f;
            obj.f342l = 0.5f;
            obj.f343m = 0.5f;
            obj.f344n = false;
            this.f1897b = obj;
        }
    }

    public static void B(Context context) {
        t0.a.k(context);
        synchronized (j.class) {
            try {
                if (c == null) {
                    r.a(context);
                    c = new j(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean D(int i5) {
        return (48 <= i5 && i5 <= 57) || i5 == 35 || i5 == 42;
    }

    public static final n c0(PackageInfo packageInfo, n... nVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            o oVar = new o(packageInfo.signatures[0].toByteArray());
            for (int i5 = 0; i5 < nVarArr.length; i5++) {
                if (nVarArr[i5].equals(oVar)) {
                    return nVarArr[i5];
                }
            }
        }
        return null;
    }

    public static final boolean d0(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z5;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z5 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            } else {
                z5 = true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
            z5 = true;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z5 ? c0(packageInfo2, q.f1903a) : c0(packageInfo2, q.f1903a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList t(k2.g gVar) {
        ArrayList arrayList = new ArrayList();
        for (k2.e eVar : gVar.x()) {
            a2.m l5 = a2.m.l(eVar.y());
            int i5 = 2;
            if (c0.b(eVar.A(), 2)) {
                i5 = 3;
            } else if (eVar.z().equals(k2.d.f1869e)) {
                i5 = 1;
            }
            arrayList.add(new a2.d(l5, i5));
        }
        return arrayList;
    }

    public final c2.g A(j1 j1Var) {
        k0 k0Var = k0.c;
        z3.d.x("Only queries with purpose %s may be stored, got %s", k0Var.equals(j1Var.f4495d), k0Var, j1Var.f4495d);
        c2.e L = c2.g.L();
        L.d();
        c2.g.z((c2.g) L.f671d, j1Var.f4494b);
        L.d();
        c2.g.C((c2.g) L.f671d, j1Var.c);
        ((x) this.f1897b).getClass();
        f2 l5 = x.l(j1Var.f4497f.c);
        L.d();
        c2.g.x((c2.g) L.f671d, l5);
        ((x) this.f1897b).getClass();
        f2 l6 = x.l(j1Var.f4496e.c);
        L.d();
        c2.g.A((c2.g) L.f671d, l6);
        L.d();
        c2.g.B((c2.g) L.f671d, j1Var.f4498g);
        o0 o0Var = j1Var.f4493a;
        if (o0Var.f()) {
            x xVar = (x) this.f1897b;
            xVar.getClass();
            w1 z5 = x1.z();
            String k5 = x.k(xVar.f996a, o0Var.f3497d);
            z5.d();
            x1.v((x1) z5.f671d, k5);
            L.d();
            c2.g.w((c2.g) L.f671d, (x1) z5.b());
        } else {
            z1 j5 = ((x) this.f1897b).j(o0Var);
            L.d();
            c2.g.v((c2.g) L.f671d, j5);
        }
        return (c2.g) L.b();
    }

    public final boolean C(int i5) {
        return ((FlutterJNI) this.f1897b).isCodePointEmoji(i5);
    }

    public final boolean E(int i5) {
        return ((FlutterJNI) this.f1897b).isCodePointVariantSelector(i5);
    }

    public final void F(int i5, double d6, double d7) {
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            return;
        }
        io.flutter.plugin.platform.j jVar = (io.flutter.plugin.platform.j) ((io.flutter.plugin.platform.o) this.f1897b).f1682n.get(i5);
        if (jVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i5);
            return;
        }
        int n5 = ((io.flutter.plugin.platform.o) this.f1897b).n(d6);
        int n6 = ((io.flutter.plugin.platform.o) this.f1897b).n(d7);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jVar.getLayoutParams();
        layoutParams.topMargin = n5;
        layoutParams.leftMargin = n6;
        jVar.setLayoutParams(layoutParams);
    }

    public final void G(s sVar) {
        t tVar = (t) this.f1897b;
        tVar.f4409a = sVar;
        Iterator it = tVar.c.iterator();
        while (it.hasNext()) {
            s sVar2 = ((t) this.f1897b).f4409a;
            ((u0.f) it.next()).a();
        }
        ((t) this.f1897b).c.clear();
        ((t) this.f1897b).f4410b = null;
    }

    public final void H(i3.i iVar) {
        float f6 = ((io.flutter.plugin.platform.o) this.f1897b).c.getResources().getDisplayMetrics().density;
        int i5 = iVar.f1489a;
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            MotionEvent m5 = ((io.flutter.plugin.platform.o) this.f1897b).m(f6, iVar, true);
            SingleViewPresentation singleViewPresentation = ((io.flutter.plugin.platform.z) ((io.flutter.plugin.platform.o) this.f1897b).f1677i.get(Integer.valueOf(i5))).f1710a;
            if (singleViewPresentation != null) {
                singleViewPresentation.dispatchTouchEvent(m5);
                return;
            }
            return;
        }
        io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) ((io.flutter.plugin.platform.o) this.f1897b).f1679k.get(i5);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i5);
            return;
        }
        z0.n nVar = ((s3.i) gVar).f2731e;
        if (nVar == null) {
            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i5);
            return;
        }
        nVar.dispatchTouchEvent(((io.flutter.plugin.platform.o) this.f1897b).m(f6, iVar, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [io.flutter.plugin.platform.n] */
    public final void I(i3.h hVar, final p1.a aVar) {
        io.flutter.plugin.platform.h hVar2;
        int n5 = ((io.flutter.plugin.platform.o) this.f1897b).n(hVar.f1488b);
        int n6 = ((io.flutter.plugin.platform.o) this.f1897b).n(hVar.c);
        int i5 = hVar.f1487a;
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            final float h5 = ((io.flutter.plugin.platform.o) this.f1897b).h();
            final io.flutter.plugin.platform.z zVar = (io.flutter.plugin.platform.z) ((io.flutter.plugin.platform.o) this.f1897b).f1677i.get(Integer.valueOf(i5));
            io.flutter.plugin.platform.o.b((io.flutter.plugin.platform.o) this.f1897b, zVar);
            zVar.c(n5, n6, new Runnable() { // from class: io.flutter.plugin.platform.n
                @Override // java.lang.Runnable
                public final void run() {
                    float h6;
                    int i6;
                    l0.j jVar = l0.j.this;
                    z zVar2 = zVar;
                    o.c((o) jVar.f1897b, zVar2);
                    o oVar = (o) jVar.f1897b;
                    if (oVar.c == null) {
                        h6 = h5;
                    } else {
                        h6 = oVar.h();
                    }
                    o oVar2 = (o) jVar.f1897b;
                    h hVar3 = zVar2.f1714f;
                    int i7 = 0;
                    if (hVar3 != null) {
                        i6 = hVar3.getWidth();
                    } else {
                        i6 = 0;
                    }
                    oVar2.getClass();
                    double d6 = h6;
                    int round = (int) Math.round(i6 / d6);
                    o oVar3 = (o) jVar.f1897b;
                    h hVar4 = zVar2.f1714f;
                    if (hVar4 != null) {
                        i7 = hVar4.getHeight();
                    }
                    oVar3.getClass();
                    aVar.g(new p0(round, (int) Math.round(i7 / d6), 1));
                }
            });
            return;
        }
        io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) ((io.flutter.plugin.platform.o) this.f1897b).f1679k.get(i5);
        io.flutter.plugin.platform.j jVar = (io.flutter.plugin.platform.j) ((io.flutter.plugin.platform.o) this.f1897b).f1682n.get(i5);
        if (gVar != null && jVar != null) {
            if ((n5 > jVar.getRenderTargetWidth() || n6 > jVar.getRenderTargetHeight()) && (hVar2 = jVar.f1660f) != null) {
                hVar2.h(n5, n6);
            }
            ViewGroup.LayoutParams layoutParams = jVar.getLayoutParams();
            layoutParams.width = n5;
            layoutParams.height = n6;
            jVar.setLayoutParams(layoutParams);
            z0.n nVar = ((s3.i) gVar).f2731e;
            if (nVar != null) {
                ViewGroup.LayoutParams layoutParams2 = nVar.getLayoutParams();
                layoutParams2.width = n5;
                layoutParams2.height = n6;
                nVar.setLayoutParams(layoutParams2);
            }
            aVar.g(new p0((int) Math.round(jVar.getRenderTargetWidth() / ((io.flutter.plugin.platform.o) this.f1897b).h()), (int) Math.round(jVar.getRenderTargetHeight() / ((io.flutter.plugin.platform.o) this.f1897b).h()), 1));
            return;
        }
        Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i5);
    }

    public final void J(int i5, int i6) {
        z0.n nVar;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalStateException("Trying to set unknown direction value: " + i6 + "(view id: " + i5 + ")");
        }
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            nVar = ((io.flutter.plugin.platform.z) ((io.flutter.plugin.platform.o) this.f1897b).f1677i.get(Integer.valueOf(i5))).b();
        } else {
            io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) ((io.flutter.plugin.platform.o) this.f1897b).f1679k.get(i5);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i5);
                return;
            }
            nVar = ((s3.i) gVar).f2731e;
        }
        if (nVar == null) {
            Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i5);
            return;
        }
        nVar.setLayoutDirection(i6);
    }

    public final Class K() {
        Class<?> loadClass = ((ClassLoader) this.f1897b).loadClass("java.util.function.Consumer");
        h4.i.f(loadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return loadClass;
    }

    public final void L(int i5, boolean z5) {
        ((u) this.f1897b).r0(i5, z5);
    }

    public final void M(int i5, com.google.protobuf.n nVar) {
        ((u) this.f1897b).t0(i5, nVar);
    }

    public final void N(int i5, double d6) {
        u uVar = (u) this.f1897b;
        uVar.getClass();
        uVar.x0(Double.doubleToRawLongBits(d6), i5);
    }

    public final void O(int i5, int i6) {
        ((u) this.f1897b).z0(i5, i6);
    }

    public final void P(int i5, int i6) {
        ((u) this.f1897b).v0(i5, i6);
    }

    public final void Q(long j5, int i5) {
        ((u) this.f1897b).x0(j5, i5);
    }

    public final void R(float f6, int i5) {
        u uVar = (u) this.f1897b;
        uVar.getClass();
        uVar.v0(i5, Float.floatToRawIntBits(f6));
    }

    public final void S(int i5, v1 v1Var, Object obj) {
        u uVar = (u) this.f1897b;
        uVar.F0(i5, 3);
        v1Var.d((com.google.protobuf.b) obj, uVar.c);
        uVar.F0(i5, 4);
    }

    public final void T(int i5, int i6) {
        ((u) this.f1897b).z0(i5, i6);
    }

    public final void U(long j5, int i5) {
        ((u) this.f1897b).I0(j5, i5);
    }

    public final void V(int i5, v1 v1Var, Object obj) {
        ((u) this.f1897b).B0(i5, (com.google.protobuf.b) obj, v1Var);
    }

    public final void W(int i5, int i6) {
        ((u) this.f1897b).v0(i5, i6);
    }

    public final void X(long j5, int i5) {
        ((u) this.f1897b).x0(j5, i5);
    }

    public final void Y(int i5, int i6) {
        ((u) this.f1897b).G0(i5, (i6 >> 31) ^ (i6 << 1));
    }

    public final void Z(long j5, int i5) {
        ((u) this.f1897b).I0((j5 >> 63) ^ (j5 << 1), i5);
    }

    @Override // s3.o, s3.g2
    public final void a(float f6) {
        switch (this.f1896a) {
            case 25:
                ((b1.k) this.f1897b).f339i = f6;
                return;
            default:
                ((z) this.f1897b).f399e = f6;
                return;
        }
    }

    public final void a0(int i5, int i6) {
        ((u) this.f1897b).G0(i5, i6);
    }

    @Override // s3.o, s3.g2
    public final void b(boolean z5) {
        switch (this.f1896a) {
            case 25:
                ((b1.k) this.f1897b).f340j = z5;
                return;
            default:
                ((z) this.f1897b).f398d = z5;
                return;
        }
    }

    public final void b0(long j5, int i5) {
        ((u) this.f1897b).I0(j5, i5);
    }

    @Override // s3.o, s3.g2
    public final void c(float f6) {
        boolean z5 = true;
        switch (this.f1896a) {
            case 25:
                b1.k kVar = (b1.k) this.f1897b;
                kVar.getClass();
                t0.a.f("Transparency must be in the range [0..1]", (f6 < 0.0f || f6 > 1.0f) ? false : false);
                kVar.f341k = f6;
                return;
            default:
                z zVar = (z) this.f1897b;
                zVar.getClass();
                t0.a.f("Transparency must be in the range [0..1]", (f6 < 0.0f || f6 > 1.0f) ? false : false);
                zVar.f401g = f6;
                return;
        }
    }

    @Override // s3.o
    public final void d(float f6, float f7) {
        b1.k kVar = (b1.k) this.f1897b;
        kVar.f342l = f6;
        kVar.f343m = f7;
    }

    @Override // s3.o
    public final void e(b1.b bVar) {
        b1.k kVar = (b1.k) this.f1897b;
        kVar.getClass();
        kVar.c = bVar;
    }

    @Override // j3.f
    public final void f(String str, j3.d dVar) {
        ((c3.g) this.f1897b).b(str, dVar);
    }

    @Override // j3.f
    public final void g(String str, ByteBuffer byteBuffer) {
        ((c3.g) this.f1897b).l(str, byteBuffer, null);
    }

    @Override // s3.o
    public final void h(boolean z5) {
        ((b1.k) this.f1897b).f344n = z5;
    }

    @Override // s3.o
    public final void i(LatLng latLng, Float f6, Float f7) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8 = true;
        if (f7 != null) {
            b1.k kVar = (b1.k) this.f1897b;
            float floatValue = f6.floatValue();
            float floatValue2 = f7.floatValue();
            if (kVar.f337g == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            t0.a.l("Position has already been set using positionFromBounds", z6);
            if (floatValue >= 0.0f) {
                z7 = true;
            } else {
                z7 = false;
            }
            t0.a.f("Width must be non-negative", z7);
            if (floatValue2 < 0.0f) {
                z8 = false;
            }
            t0.a.f("Height must be non-negative", z8);
            kVar.f334d = latLng;
            kVar.f335e = floatValue;
            kVar.f336f = floatValue2;
            return;
        }
        b1.k kVar2 = (b1.k) this.f1897b;
        float floatValue3 = f6.floatValue();
        if (kVar2.f337g == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        t0.a.l("Position has already been set using positionFromBounds", z5);
        if (floatValue3 < 0.0f) {
            z8 = false;
        }
        t0.a.f("Width must be non-negative", z8);
        kVar2.f334d = latLng;
        kVar2.f335e = floatValue3;
        kVar2.f336f = -1.0f;
    }

    @Override // s3.g2
    public final void j(boolean z5) {
        ((z) this.f1897b).f400f = z5;
    }

    @Override // s3.o
    public final void k(float f6) {
        ((b1.k) this.f1897b).f338h = ((f6 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // j3.f
    public final void l(String str, ByteBuffer byteBuffer, j3.e eVar) {
        ((c3.g) this.f1897b).l(str, byteBuffer, eVar);
    }

    @Override // j3.b
    public final void m(Object obj, f.e eVar) {
        Integer num;
        if (((o.k) ((w) this.f1897b).c) == null) {
            eVar.k(null);
            return;
        }
        HashMap hashMap = (HashMap) obj;
        String str = (String) hashMap.get("type");
        HashMap hashMap2 = (HashMap) hashMap.get("data");
        str.getClass();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1140076541:
                if (str.equals("tooltip")) {
                    c6 = 0;
                    break;
                }
                break;
            case -649620375:
                if (str.equals("announce")) {
                    c6 = 1;
                    break;
                }
                break;
            case 114595:
                if (str.equals("tap")) {
                    c6 = 2;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    c6 = 3;
                    break;
                }
                break;
            case 114203431:
                if (str.equals("longPress")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        if (c6 == 4 && (num = (Integer) hashMap.get("nodeId")) != null) {
                            ((io.flutter.view.j) ((o.k) ((w) this.f1897b).c).f2173b).g(num.intValue(), 2);
                        }
                    } else {
                        Integer num2 = (Integer) hashMap.get("nodeId");
                        if (num2 != null) {
                            ((io.flutter.view.j) ((o.k) ((w) this.f1897b).c).f2173b).g(num2.intValue(), 8);
                        }
                    }
                } else {
                    Integer num3 = (Integer) hashMap.get("nodeId");
                    if (num3 != null) {
                        ((io.flutter.view.j) ((o.k) ((w) this.f1897b).c).f2173b).g(num3.intValue(), 1);
                    }
                }
            } else {
                String str2 = (String) hashMap2.get("message");
                if (str2 != null) {
                    ((io.flutter.view.j) ((o.k) ((w) this.f1897b).c).f2173b).f1778a.announceForAccessibility(str2);
                }
            }
        } else {
            String str3 = (String) hashMap2.get("message");
            if (str3 != null) {
                o.k kVar = (o.k) ((w) this.f1897b).c;
                if (Build.VERSION.SDK_INT >= 28) {
                    kVar.getClass();
                } else {
                    int i5 = io.flutter.view.j.f1777z;
                    AccessibilityEvent d6 = ((io.flutter.view.j) kVar.f2173b).d(0, 32);
                    d6.getText().add(str3);
                    ((io.flutter.view.j) kVar.f2173b).h(d6);
                }
            }
        }
        eVar.k(null);
    }

    @Override // j3.n
    public final void n(j3.m mVar, i3.j jVar) {
        switch (this.f1896a) {
            case 19:
                jVar.c(null);
                return;
            case 20:
                if (((m3.a) ((w) this.f1897b).c) != null) {
                    String str = mVar.f1844b;
                    Object obj = mVar.c;
                    str.getClass();
                    try {
                        if (!str.equals("ProcessText.processTextAction")) {
                            if (!str.equals("ProcessText.queryTextActions")) {
                                jVar.b();
                                return;
                            }
                            jVar.c(((m3.a) ((w) this.f1897b).c).h());
                        } else {
                            ArrayList arrayList = (ArrayList) obj;
                            boolean booleanValue = ((Boolean) arrayList.get(2)).booleanValue();
                            ((m3.a) ((w) this.f1897b).c).g((String) arrayList.get(0), (String) arrayList.get(1), booleanValue, jVar);
                        }
                        return;
                    } catch (IllegalStateException e6) {
                        jVar.a("error", e6.getMessage(), null);
                        return;
                    }
                }
                return;
            default:
                if (((io.flutter.plugin.editing.g) ((l0) this.f1897b).f281b) != null) {
                    String str2 = mVar.f1844b;
                    Object obj2 = mVar.c;
                    str2.getClass();
                    if (!str2.equals("SpellCheck.initiateSpellCheck")) {
                        jVar.b();
                        return;
                    }
                    try {
                        ArrayList arrayList2 = (ArrayList) obj2;
                        ((io.flutter.plugin.editing.g) ((l0) this.f1897b).f281b).a((String) arrayList2.get(0), (String) arrayList2.get(1), jVar);
                        return;
                    } catch (IllegalStateException e7) {
                        jVar.a("error", e7.getMessage(), null);
                        return;
                    }
                }
                return;
        }
    }

    @Override // s3.o
    public final void o(LatLngBounds latLngBounds) {
        boolean z5;
        b1.k kVar = (b1.k) this.f1897b;
        LatLng latLng = kVar.f334d;
        String valueOf = String.valueOf(latLng);
        if (latLng == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        t0.a.l("Position has already been set using position: ".concat(valueOf), z5);
        kVar.f337g = latLngBounds;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractMap, java.util.HashMap, a3.h0] */
    public final void p(String str) {
        Object orDefault;
        PointerIcon systemIcon;
        f.e eVar = (f.e) this.f1897b;
        l3.a aVar = (l3.a) eVar.f1222b;
        eVar.getClass();
        if (f.e.f1220d == null) {
            ?? hashMap = new HashMap();
            hashMap.put("alias", 1010);
            hashMap.put("allScroll", 1013);
            hashMap.put("basic", 1000);
            hashMap.put("cell", 1006);
            hashMap.put("click", 1002);
            hashMap.put("contextMenu", 1001);
            hashMap.put("copy", 1011);
            hashMap.put("forbidden", 1012);
            hashMap.put("grab", 1020);
            hashMap.put("grabbing", 1021);
            hashMap.put("help", 1003);
            hashMap.put("move", 1013);
            hashMap.put("none", 0);
            hashMap.put("noDrop", 1012);
            hashMap.put("precise", 1007);
            hashMap.put("text", 1008);
            hashMap.put("resizeColumn", 1014);
            hashMap.put("resizeDown", 1015);
            hashMap.put("resizeUpLeft", 1016);
            hashMap.put("resizeDownRight", 1017);
            hashMap.put("resizeLeft", 1014);
            hashMap.put("resizeLeftRight", 1014);
            hashMap.put("resizeRight", 1014);
            hashMap.put("resizeRow", 1015);
            hashMap.put("resizeUp", 1015);
            hashMap.put("resizeUpDown", 1015);
            hashMap.put("resizeUpLeft", 1017);
            hashMap.put("resizeUpRight", 1016);
            hashMap.put("resizeUpLeftDownRight", 1017);
            hashMap.put("resizeUpRightDownLeft", 1016);
            hashMap.put("verticalText", 1009);
            hashMap.put("wait", 1004);
            hashMap.put("zoomIn", 1018);
            hashMap.put("zoomOut", 1019);
            f.e.f1220d = hashMap;
        }
        orDefault = f.e.f1220d.getOrDefault(str, 1000);
        systemIcon = PointerIcon.getSystemIcon(((a3.w) ((l3.a) eVar.f1222b)).getContext(), ((Integer) orDefault).intValue());
        aVar.setPointerIcon(systemIcon);
    }

    public final void q(int i5) {
        z0.n nVar;
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            nVar = ((io.flutter.plugin.platform.z) ((io.flutter.plugin.platform.o) this.f1897b).f1677i.get(Integer.valueOf(i5))).b();
        } else {
            io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) ((io.flutter.plugin.platform.o) this.f1897b).f1679k.get(i5);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i5);
                return;
            }
            nVar = ((s3.i) gVar).f2731e;
        }
        if (nVar == null) {
            Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i5);
            return;
        }
        nVar.clearFocus();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [io.flutter.plugin.platform.m] */
    public final long r(final i3.g gVar) {
        io.flutter.plugin.platform.j jVar;
        long j5;
        Canvas lockHardwareCanvas;
        io.flutter.plugin.platform.o.a((io.flutter.plugin.platform.o) this.f1897b, gVar);
        SparseArray sparseArray = ((io.flutter.plugin.platform.o) this.f1897b).f1682n;
        int i5 = gVar.f1479a;
        if (sparseArray.get(i5) == null) {
            io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f1897b;
            if (oVar.f1673e != null) {
                if (oVar.f1672d != null) {
                    s3.i d6 = oVar.d(gVar, true);
                    z0.n nVar = d6.f2731e;
                    if (nVar.getParent() == null) {
                        int i6 = Build.VERSION.SDK_INT;
                        double d7 = gVar.f1481d;
                        double d8 = gVar.c;
                        if (i6 < 23 || t0.a.T(nVar, new p1.a(16, io.flutter.plugin.platform.o.f1669w))) {
                            if (gVar.f1485h == 2) {
                                ((io.flutter.plugin.platform.o) this.f1897b).getClass();
                                io.flutter.plugin.platform.o.f(19);
                                return -2L;
                            }
                            final io.flutter.plugin.platform.o oVar2 = (io.flutter.plugin.platform.o) this.f1897b;
                            if (!oVar2.f1688u) {
                                oVar2.getClass();
                                io.flutter.plugin.platform.o.f(20);
                                io.flutter.plugin.platform.h k5 = io.flutter.plugin.platform.o.k(oVar2.f1673e);
                                int n5 = oVar2.n(d8);
                                int n6 = oVar2.n(d7);
                                Context context = oVar2.c;
                                io.flutter.plugin.platform.a aVar = oVar2.f1676h;
                                int i7 = gVar.f1479a;
                                ?? r11 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.m
                                    @Override // android.view.View.OnFocusChangeListener
                                    public final void onFocusChange(View view, boolean z5) {
                                        int i8 = r3;
                                        i3.g gVar2 = gVar;
                                        o oVar3 = oVar2;
                                        switch (i8) {
                                            case 0:
                                                if (z5) {
                                                    oVar3.f1675g.P(gVar2.f1479a);
                                                    return;
                                                }
                                                io.flutter.plugin.editing.j jVar2 = oVar3.f1674f;
                                                if (jVar2 != null) {
                                                    jVar2.b(gVar2.f1479a);
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (z5) {
                                                    oVar3.f1675g.P(gVar2.f1479a);
                                                    return;
                                                } else {
                                                    oVar3.getClass();
                                                    return;
                                                }
                                        }
                                    }
                                };
                                io.flutter.plugin.platform.w wVar = io.flutter.plugin.platform.z.f1709i;
                                io.flutter.plugin.platform.z zVar = null;
                                if (n5 != 0 && n6 != 0) {
                                    DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                                    k5.h(n5, n6);
                                    VirtualDisplay createVirtualDisplay = displayManager.createVirtualDisplay(c0.c("flutter-vd#", i7), n5, n6, displayMetrics.densityDpi, k5.getSurface(), 0, io.flutter.plugin.platform.z.f1709i, null);
                                    if (createVirtualDisplay != null) {
                                        zVar = new io.flutter.plugin.platform.z(context, aVar, createVirtualDisplay, d6, k5, r11, i7);
                                    }
                                }
                                if (zVar != null) {
                                    oVar2.f1677i.put(Integer.valueOf(i5), zVar);
                                    z0.n nVar2 = d6.f2731e;
                                    oVar2.f1678j.put(nVar2.getContext(), nVar2);
                                    return k5.b();
                                }
                                throw new IllegalStateException("Failed creating virtual display for a " + gVar.f1480b + " with id: " + i5);
                            }
                        }
                        final io.flutter.plugin.platform.o oVar3 = (io.flutter.plugin.platform.o) this.f1897b;
                        oVar3.getClass();
                        io.flutter.plugin.platform.o.f(23);
                        int n7 = oVar3.n(d8);
                        int n8 = oVar3.n(d7);
                        if (oVar3.f1688u) {
                            jVar = new io.flutter.plugin.platform.j(oVar3.c);
                            j5 = -1;
                        } else {
                            io.flutter.plugin.platform.h k6 = io.flutter.plugin.platform.o.k(oVar3.f1673e);
                            io.flutter.plugin.platform.j jVar2 = new io.flutter.plugin.platform.j(oVar3.c);
                            jVar2.f1660f = k6;
                            Surface surface = k6.getSurface();
                            if (surface != null) {
                                lockHardwareCanvas = surface.lockHardwareCanvas();
                                try {
                                    lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                                } finally {
                                    surface.unlockCanvasAndPost(lockHardwareCanvas);
                                }
                            }
                            long b6 = k6.b();
                            jVar = jVar2;
                            j5 = b6;
                        }
                        jVar.setTouchProcessor(oVar3.f1671b);
                        io.flutter.plugin.platform.h hVar = jVar.f1660f;
                        if (hVar != null) {
                            hVar.h(n7, n8);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n7, n8);
                        int n9 = oVar3.n(gVar.f1482e);
                        int n10 = oVar3.n(gVar.f1483f);
                        layoutParams.topMargin = n9;
                        layoutParams.leftMargin = n10;
                        jVar.setLayoutParams(layoutParams);
                        z0.n nVar3 = d6.f2731e;
                        nVar3.setLayoutParams(new FrameLayout.LayoutParams(n7, n8));
                        nVar3.setImportantForAccessibility(4);
                        jVar.addView(nVar3);
                        jVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.m
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z5) {
                                int i8 = r3;
                                i3.g gVar2 = gVar;
                                o oVar32 = oVar3;
                                switch (i8) {
                                    case 0:
                                        if (z5) {
                                            oVar32.f1675g.P(gVar2.f1479a);
                                            return;
                                        }
                                        io.flutter.plugin.editing.j jVar22 = oVar32.f1674f;
                                        if (jVar22 != null) {
                                            jVar22.b(gVar2.f1479a);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (z5) {
                                            oVar32.f1675g.P(gVar2.f1479a);
                                            return;
                                        } else {
                                            oVar32.getClass();
                                            return;
                                        }
                                }
                            }
                        });
                        oVar3.f1672d.addView(jVar);
                        oVar3.f1682n.append(i5, jVar);
                        return j5;
                    }
                    throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
                }
                throw new IllegalStateException(c0.c("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: ", i5));
            }
            throw new IllegalStateException(c0.c("Texture registry is null. This means that platform views controller was detached, view id: ", i5));
        }
        throw new IllegalStateException(c0.c("Trying to create an already created platform view, view id: ", i5));
    }

    public final a0.d s(Object obj, q4.d dVar, Activity activity, f0.b bVar) {
        h4.i.g(obj, "obj");
        h4.i.g(activity, "activity");
        Object newProxyInstance = Proxy.newProxyInstance((ClassLoader) this.f1897b, new Class[]{K()}, new a0.c(dVar, bVar));
        h4.i.f(newProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, K()).invoke(obj, activity, newProxyInstance);
        return new a0.d(obj.getClass().getMethod("removeWindowLayoutInfoListener", K()), obj, newProxyInstance);
    }

    public final a2.n u(c2.b bVar) {
        int d6 = c0.d(bVar.A());
        if (d6 != 0) {
            if (d6 != 1) {
                if (d6 == 2) {
                    c2.i D = bVar.D();
                    a2.i b6 = ((x) this.f1897b).b(D.y());
                    f2 z5 = D.z();
                    ((x) this.f1897b).getClass();
                    a2.q f6 = x.f(z5);
                    a2.n nVar = new a2.n(b6);
                    nVar.f46d = f6;
                    nVar.c = 4;
                    nVar.f48f = new a2.o();
                    nVar.f49g = 2;
                    return nVar;
                }
                z3.d.q("Unknown MaybeDocument %s", bVar);
                throw null;
            }
            m2.s z6 = bVar.z();
            boolean B = bVar.B();
            a2.i b7 = ((x) this.f1897b).b(z6.A());
            f2 B2 = z6.B();
            ((x) this.f1897b).getClass();
            a2.q f7 = x.f(B2);
            a2.o e6 = a2.o.e(z6.z());
            a2.n nVar2 = new a2.n(b7);
            nVar2.a(f7, e6);
            if (B) {
                nVar2.f49g = 2;
            }
            return nVar2;
        }
        c2.d C = bVar.C();
        boolean B3 = bVar.B();
        a2.i b8 = ((x) this.f1897b).b(C.y());
        f2 z7 = C.z();
        ((x) this.f1897b).getClass();
        a2.n h5 = a2.n.h(b8, x.f(z7));
        if (B3) {
            h5.f49g = 2;
        }
        return h5;
    }

    public final b2.i v(c2.k kVar) {
        int B = kVar.B();
        f2 C = kVar.C();
        ((x) this.f1897b).getClass();
        l1.p pVar = new l1.p(C.z(), C.y());
        int A = kVar.A();
        ArrayList arrayList = new ArrayList(A);
        for (int i5 = 0; i5 < A; i5++) {
            arrayList.add(((x) this.f1897b).c(kVar.z(i5)));
        }
        ArrayList arrayList2 = new ArrayList(kVar.E());
        int i6 = 0;
        while (i6 < kVar.E()) {
            k2 D = kVar.D(i6);
            int i7 = i6 + 1;
            if (i7 < kVar.E() && kVar.D(i7).K()) {
                z3.d.x("TransformMutation should be preceded by a patch or set mutation", kVar.D(i6).L(), new Object[0]);
                i2 O = k2.O(D);
                for (a0 a0Var : kVar.D(i7).E().x()) {
                    O.d();
                    k2.w((k2) O.f671d, a0Var);
                }
                arrayList2.add(((x) this.f1897b).c((k2) O.b()));
                i6 = i7;
            } else {
                arrayList2.add(((x) this.f1897b).c(D));
            }
            i6++;
        }
        return new b2.i(B, pVar, arrayList, arrayList2);
    }

    public final j1 w(c2.g gVar) {
        o0 e6;
        boolean z5;
        a2.p m5;
        int J = gVar.J();
        f2 I = gVar.I();
        ((x) this.f1897b).getClass();
        a2.q f6 = x.f(I);
        f2 E = gVar.E();
        ((x) this.f1897b).getClass();
        a2.q f7 = x.f(E);
        com.google.protobuf.n H = gVar.H();
        long F = gVar.F();
        int ordinal = gVar.K().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x1 D = gVar.D();
                ((x) this.f1897b).getClass();
                int y5 = D.y();
                if (y5 == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("DocumentsTarget contained other than 1 document %d", z5, Integer.valueOf(y5));
                a2.p l5 = a2.p.l(D.x());
                z3.d.x("Tried to deserialize invalid key %s", x.n(l5), l5);
                if (l5.c.size() == 4) {
                    m5 = a2.p.f51d;
                } else {
                    m5 = x.m(l5);
                }
                e6 = new i0(m5, null).i();
            } else {
                z3.d.q("Unknown targetType %d", gVar.K());
                throw null;
            }
        } else {
            z1 G = gVar.G();
            ((x) this.f1897b).getClass();
            e6 = x.e(G.y(), G.z());
        }
        return new j1(e6, J, F, k0.c, f6, f7, H, null);
    }

    public final void x(int i5) {
        f3.a aVar;
        io.flutter.plugin.platform.i iVar;
        ViewGroup viewGroup;
        io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) ((io.flutter.plugin.platform.o) this.f1897b).f1679k.get(i5);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i5);
            return;
        }
        z0.n nVar = ((s3.i) gVar).f2731e;
        if (nVar != null && (viewGroup = (ViewGroup) nVar.getParent()) != null) {
            viewGroup.removeView(nVar);
        }
        ((io.flutter.plugin.platform.o) this.f1897b).f1679k.remove(i5);
        try {
            ((s3.i) gVar).N();
        } catch (RuntimeException e6) {
            Log.e("PlatformViewsController", "Disposing platform view threw an exception", e6);
        }
        if (((io.flutter.plugin.platform.o) this.f1897b).o(i5)) {
            io.flutter.plugin.platform.z zVar = (io.flutter.plugin.platform.z) ((io.flutter.plugin.platform.o) this.f1897b).f1677i.get(Integer.valueOf(i5));
            z0.n b6 = zVar.b();
            if (b6 != null) {
                ((io.flutter.plugin.platform.o) this.f1897b).f1678j.remove(b6.getContext());
            }
            zVar.a();
            ((io.flutter.plugin.platform.o) this.f1897b).f1677i.remove(Integer.valueOf(i5));
            return;
        }
        io.flutter.plugin.platform.j jVar = (io.flutter.plugin.platform.j) ((io.flutter.plugin.platform.o) this.f1897b).f1682n.get(i5);
        if (jVar != null) {
            jVar.removeAllViews();
            io.flutter.plugin.platform.h hVar = jVar.f1660f;
            if (hVar != null) {
                hVar.release();
                jVar.f1660f = null;
            }
            ViewTreeObserver viewTreeObserver = jVar.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (iVar = jVar.f1661g) != null) {
                jVar.f1661g = null;
                viewTreeObserver.removeOnGlobalFocusChangeListener(iVar);
            }
            ViewGroup viewGroup2 = (ViewGroup) jVar.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(jVar);
            }
            ((io.flutter.plugin.platform.o) this.f1897b).f1682n.remove(i5);
            return;
        }
        f3.b bVar = (f3.b) ((io.flutter.plugin.platform.o) this.f1897b).f1680l.get(i5);
        if (bVar != null) {
            bVar.removeAllViews();
            ViewTreeObserver viewTreeObserver2 = bVar.getViewTreeObserver();
            if (viewTreeObserver2.isAlive() && (aVar = bVar.f1268h) != null) {
                bVar.f1268h = null;
                viewTreeObserver2.removeOnGlobalFocusChangeListener(aVar);
            }
            ViewGroup viewGroup3 = (ViewGroup) bVar.getParent();
            if (viewGroup3 != null) {
                viewGroup3.removeView(bVar);
            }
            ((io.flutter.plugin.platform.o) this.f1897b).f1680l.remove(i5);
        }
    }

    public final c2.b y(a2.g gVar) {
        c2.a E = c2.b.E();
        a2.n nVar = (a2.n) gVar;
        boolean e6 = nVar.e();
        a2.i iVar = nVar.f45b;
        if (e6) {
            c2.c A = c2.d.A();
            String h5 = ((x) this.f1897b).h(iVar);
            A.d();
            c2.d.v((c2.d) A.f671d, h5);
            l1.p pVar = nVar.f46d.c;
            ((x) this.f1897b).getClass();
            f2 l5 = x.l(pVar);
            A.d();
            c2.d.w((c2.d) A.f671d, l5);
            E.d();
            c2.b.w((c2.b) E.f671d, (c2.d) A.b());
        } else if (nVar.d()) {
            m2.q C = m2.s.C();
            String h6 = ((x) this.f1897b).h(iVar);
            C.d();
            m2.s.v((m2.s) C.f671d, h6);
            Map y5 = nVar.f48f.b().N().y();
            C.d();
            m2.s.w((m2.s) C.f671d).putAll(y5);
            l1.p pVar2 = nVar.f46d.c;
            ((x) this.f1897b).getClass();
            f2 l6 = x.l(pVar2);
            C.d();
            m2.s.x((m2.s) C.f671d, l6);
            E.d();
            c2.b.x((c2.b) E.f671d, (m2.s) C.b());
        } else if (c0.b(nVar.c, 4)) {
            c2.h A2 = c2.i.A();
            String h7 = ((x) this.f1897b).h(iVar);
            A2.d();
            c2.i.v((c2.i) A2.f671d, h7);
            l1.p pVar3 = nVar.f46d.c;
            ((x) this.f1897b).getClass();
            f2 l7 = x.l(pVar3);
            A2.d();
            c2.i.w((c2.i) A2.f671d, l7);
            E.d();
            c2.b.y((c2.b) E.f671d, (c2.i) A2.b());
        } else {
            z3.d.q("Cannot encode invalid document %s", nVar);
            throw null;
        }
        boolean b6 = c0.b(nVar.f49g, 2);
        E.d();
        c2.b.v((c2.b) E.f671d, b6);
        return (c2.b) E.b();
    }

    public final c2.k z(b2.i iVar) {
        c2.j F = c2.k.F();
        int i5 = iVar.f411a;
        F.d();
        c2.k.v((c2.k) F.f671d, i5);
        ((x) this.f1897b).getClass();
        f2 l5 = x.l(iVar.f412b);
        F.d();
        c2.k.y((c2.k) F.f671d, l5);
        for (b2.h hVar : iVar.c) {
            k2 i6 = ((x) this.f1897b).i(hVar);
            F.d();
            c2.k.w((c2.k) F.f671d, i6);
        }
        for (b2.h hVar2 : iVar.f413d) {
            k2 i7 = ((x) this.f1897b).i(hVar2);
            F.d();
            c2.k.x((c2.k) F.f671d, i7);
        }
        return (c2.k) F.b();
    }

    public /* synthetic */ j(int i5, Object obj) {
        this.f1896a = i5;
        this.f1897b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(a2.l lVar) {
        this(12);
        this.f1896a = 12;
    }

    public j(Context context) {
        this.f1896a = 0;
        this.f1897b = context.getApplicationContext();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(c3.g gVar) {
        this(16, gVar);
        this.f1896a = 16;
    }

    public j(u uVar) {
        this.f1896a = 13;
        Charset charset = com.google.protobuf.o0.f724a;
        if (uVar != null) {
            this.f1897b = uVar;
            uVar.c = this;
            return;
        }
        throw new NullPointerException("output");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(e3.d dVar) {
        this(15, dVar);
        this.f1896a = 15;
    }

    public j(j3.f fVar) {
        this.f1896a = 18;
        this.f1897b = new w(fVar, "flutter/keyevent", j3.k.f1841a, null);
    }

    public j(ClassLoader classLoader) {
        this.f1896a = 5;
        this.f1897b = classLoader;
    }
}
