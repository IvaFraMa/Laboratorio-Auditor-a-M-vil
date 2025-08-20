package e3;

import android.content.Context;
import android.os.Trace;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import x1.u0;
/* loaded from: classes.dex */
public final class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f1102a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f1103b;

    public b(d dVar, Context context) {
        this.f1103b = dVar;
        this.f1102a = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        Context context = this.f1102a;
        d dVar = this.f1103b;
        u3.a.b("FlutterLoader initTask");
        try {
            dVar.getClass();
            Object obj = dVar.f1109e;
            try {
                ((FlutterJNI) obj).loadLibrary(context);
                ((FlutterJNI) obj).updateRefreshRate();
                ((ExecutorService) dVar.f1110f).execute(new b.a(16, this));
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    filesDir = new File(z3.d.t(context), "files");
                }
                String path = filesDir.getPath();
                File codeCacheDir = context.getCodeCacheDir();
                if (codeCacheDir == null) {
                    codeCacheDir = context.getCacheDir();
                }
                if (codeCacheDir == null) {
                    codeCacheDir = new File(z3.d.t(context), "cache");
                }
                String path2 = codeCacheDir.getPath();
                File dir = context.getDir("flutter", 0);
                if (dir == null) {
                    dir = new File(z3.d.t(context), "app_flutter");
                }
                dir.getPath();
                c cVar = new c(path, path2);
                Trace.endSection();
                return cVar;
            } catch (UnsatisfiedLinkError e6) {
                if (!e6.toString().contains("couldn't find \"libflutter.so\"") && !e6.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                    throw e6;
                }
                String property = System.getProperty("os.arch");
                File file = new File((String) ((u0) dVar.f1108d).f3543g);
                String[] list = file.list();
                StringBuilder sb = new StringBuilder("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                sb.append(property);
                sb.append(", and the native libraries directory (with path ");
                sb.append(file.getAbsolutePath());
                sb.append(") ");
                if (file.exists()) {
                    str = "contains the following files: " + Arrays.toString(list);
                } else {
                    str = "does not exist.";
                }
                sb.append(str);
                throw new UnsupportedOperationException(sb.toString(), e6);
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
