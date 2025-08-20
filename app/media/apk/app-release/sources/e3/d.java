package e3;

import a2.l;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.u;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import x1.u0;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public long f1106a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1107b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1108d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1109e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1110f;

    /* renamed from: g  reason: collision with root package name */
    public Future f1111g;

    public final void a(Context context, String[] strArr) {
        int i5;
        String str;
        String str2;
        if (this.f1107b) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (((g1.d) this.c) != null) {
                try {
                    u3.a.b("FlutterLoader#ensureInitializationComplete");
                    c cVar = (c) this.f1111g.get();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                    StringBuilder sb = new StringBuilder("--icu-native-lib-path=");
                    sb.append((String) ((u0) this.f1108d).f3543g);
                    String str3 = File.separator;
                    sb.append(str3);
                    sb.append("libflutter.so");
                    arrayList.add(sb.toString());
                    if (strArr != null) {
                        Collections.addAll(arrayList, strArr);
                    }
                    arrayList.add("--aot-shared-library-name=" + ((String) ((u0) this.f1108d).f3539b));
                    arrayList.add("--aot-shared-library-name=" + ((String) ((u0) this.f1108d).f3543g) + str3 + ((String) ((u0) this.f1108d).f3539b));
                    StringBuilder sb2 = new StringBuilder("--cache-dir-path=");
                    sb2.append(cVar.f1105b);
                    arrayList.add(sb2.toString());
                    if (((String) ((u0) this.f1108d).f3542f) != null) {
                        arrayList.add("--domain-network-policy=" + ((String) ((u0) this.f1108d).f3542f));
                    }
                    if (((g1.d) this.c).f1343b != null) {
                        arrayList.add("--log-tag=" + ((g1.d) this.c).f1343b);
                    }
                    Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle != null) {
                        i5 = bundle.getInt("io.flutter.embedding.android.OldGenHeapSize");
                    } else {
                        i5 = 0;
                    }
                    if (i5 == 0) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                        i5 = (int) ((memoryInfo.totalMem / 1000000.0d) / 2.0d);
                    }
                    arrayList.add("--old-gen-heap-size=" + i5);
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                    arrayList.add("--prefetched-default-font-manager");
                    if (bundle != null) {
                        if (bundle.containsKey("io.flutter.embedding.android.EnableImpeller")) {
                            if (bundle.getBoolean("io.flutter.embedding.android.EnableImpeller")) {
                                str2 = "--enable-impeller=true";
                            } else {
                                str2 = "--enable-impeller=false";
                            }
                            arrayList.add(str2);
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanValidation", false)) {
                            arrayList.add("--enable-vulkan-validation");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableOpenGLGPUTracing", false)) {
                            arrayList.add("--enable-opengl-gpu-tracing");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanGPUTracing", false)) {
                            arrayList.add("--enable-vulkan-gpu-tracing");
                        }
                        if (bundle.containsKey("io.flutter.embedding.android.DisableMergedPlatformUIThread") && bundle.getBoolean("io.flutter.embedding.android.DisableMergedPlatformUIThread")) {
                            arrayList.add("--no-enable-merged-platform-ui-thread");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableSurfaceControl", false)) {
                            arrayList.add("--enable-surface-control");
                        }
                        String string = bundle.getString("io.flutter.embedding.android.ImpellerBackend");
                        if (string != null) {
                            arrayList.add("--impeller-backend=".concat(string));
                        }
                    }
                    if (bundle != null && !bundle.getBoolean("io.flutter.embedding.android.LeakVM", true)) {
                        str = "false";
                        arrayList.add("--leak-vm=".concat(str));
                        ((FlutterJNI) this.f1109e).init(context, (String[]) arrayList.toArray(new String[0]), null, cVar.f1104a, cVar.f1105b, SystemClock.uptimeMillis() - this.f1106a);
                        this.f1107b = true;
                        Trace.endSection();
                        return;
                    }
                    str = "true";
                    arrayList.add("--leak-vm=".concat(str));
                    ((FlutterJNI) this.f1109e).init(context, (String[]) arrayList.toArray(new String[0]), null, cVar.f1104a, cVar.f1105b, SystemClock.uptimeMillis() - this.f1106a);
                    this.f1107b = true;
                    Trace.endSection();
                    return;
                } catch (Exception e6) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e6);
                    throw new RuntimeException(e6);
                }
            }
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
    }

    public final String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) ((u0) this.f1108d).f3541e);
        return l.o(sb, File.separator, str);
    }

    public final void c(Context context) {
        g1.d dVar = new g1.d();
        if (((g1.d) this.c) == null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                u3.a.b("FlutterLoader#startInitialization");
                try {
                    Context applicationContext = context.getApplicationContext();
                    this.c = dVar;
                    this.f1106a = SystemClock.uptimeMillis();
                    this.f1108d = a.a(applicationContext);
                    u a6 = u.a((DisplayManager) applicationContext.getSystemService("display"), (FlutterJNI) this.f1109e);
                    a6.f1815b.setAsyncWaitForVsyncDelegate(a6.f1816d);
                    this.f1111g = ((ExecutorService) this.f1110f).submit(new b(this, applicationContext));
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
    }
}
