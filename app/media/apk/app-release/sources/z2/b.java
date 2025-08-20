package z2;

import e3.d;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import v0.j;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d  reason: collision with root package name */
    public static b f4591d;

    /* renamed from: a  reason: collision with root package name */
    public d f4592a;

    /* renamed from: b  reason: collision with root package name */
    public j f4593b;
    public ExecutorService c;

    /* JADX WARN: Type inference failed for: r0v2, types: [z2.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [z2.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, e3.d] */
    /* JADX WARN: Type inference failed for: r1v5, types: [z2.a, java.lang.Object, java.util.concurrent.ThreadFactory] */
    public static b a() {
        if (f4591d == null) {
            ?? obj = new Object();
            if (obj.f4593b == null) {
                obj.f4593b = new j(25, 0);
            }
            if (obj.c == null) {
                ?? obj2 = new Object();
                obj2.c = 0;
                obj.c = Executors.newCachedThreadPool(obj2);
            }
            if (obj.f4592a == null) {
                obj.f4593b.getClass();
                FlutterJNI flutterJNI = new FlutterJNI();
                ExecutorService executorService = obj.c;
                ?? obj3 = new Object();
                obj3.f1107b = false;
                obj3.f1109e = flutterJNI;
                obj3.f1110f = executorService;
                obj.f4592a = obj3;
            }
            d dVar = obj.f4592a;
            j jVar = obj.f4593b;
            ExecutorService executorService2 = obj.c;
            ?? obj4 = new Object();
            obj4.f4592a = dVar;
            obj4.f4593b = jVar;
            obj4.c = executorService2;
            f4591d = obj4;
        }
        return f4591d;
    }
}
