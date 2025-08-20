package v3;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import x3.b6;
import x3.o3;
/* loaded from: classes.dex */
public final class x0 implements u1, b6, o3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3306a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0() {
        this(2);
        this.f3306a = 2;
    }

    public static e5.d a() {
        e5.d dVar = e5.d.p;
        h4.i.d(dVar);
        e5.d dVar2 = dVar.f1196k;
        long nanoTime = System.nanoTime();
        if (dVar2 == null) {
            e5.d.f1192m.await(e5.d.f1193n, TimeUnit.MILLISECONDS);
            e5.d dVar3 = e5.d.p;
            h4.i.d(dVar3);
            if (dVar3.f1196k != null || System.nanoTime() - nanoTime < e5.d.f1194o) {
                return null;
            }
            return e5.d.p;
        }
        long j5 = 0 - nanoTime;
        if (j5 > 0) {
            e5.d.f1192m.await(j5, TimeUnit.NANOSECONDS);
            return null;
        }
        e5.d dVar4 = e5.d.p;
        h4.i.d(dVar4);
        dVar4.f1196k = dVar2.f1196k;
        dVar2.f1196k = null;
        return dVar2;
    }

    public static void b(int i5, int i6) {
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException("index: " + i5 + ", size: " + i6);
        }
    }

    public static void c(int i5, int i6) {
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException("index: " + i5 + ", size: " + i6);
        }
    }

    public static e5.h f(String str) {
        h4.i.g(str, "<this>");
        byte[] bytes = str.getBytes(w4.a.f3383a);
        h4.i.f(bytes, "this as java.lang.String).getBytes(charset)");
        e5.h hVar = new e5.h(bytes);
        hVar.f1200e = str;
        return hVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [x3.j1, java.lang.Object] */
    public static x3.j1 g() {
        ?? obj = new Object();
        obj.f3792a = new Random();
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        obj.f3793b = TimeUnit.MINUTES.toNanos(2L);
        obj.c = 1.6d;
        obj.f3794d = 0.2d;
        obj.f3795e = nanos;
        return obj;
    }

    public final ExecutorService d() {
        int i5 = this.f3306a;
        switch (i5) {
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                switch (i5) {
                    case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        return Executors.newCachedThreadPool(x3.t1.e("grpc-default-executor-%d"));
                    default:
                        return Executors.newCachedThreadPool(x3.t1.e("grpc-okhttp-%d"));
                }
            case 13:
                ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, x3.t1.e("grpc-timer-%d"));
                try {
                    newScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(newScheduledThreadPool, Boolean.TRUE);
                } catch (NoSuchMethodException unused) {
                } catch (RuntimeException e6) {
                    throw e6;
                } catch (Exception e7) {
                    throw new RuntimeException(e7);
                }
                return Executors.unconfigurableScheduledExecutorService(newScheduledThreadPool);
            default:
                switch (i5) {
                    case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        return Executors.newCachedThreadPool(x3.t1.e("grpc-default-executor-%d"));
                    default:
                        return Executors.newCachedThreadPool(x3.t1.e("grpc-okhttp-%d"));
                }
        }
    }

    @Override // x3.o3
    public final int e() {
        return 443;
    }

    public final String toString() {
        switch (this.f3306a) {
            case 0:
                return "service config is unused";
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return "grpc-default-executor";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x0(int i5) {
        this.f3306a = i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(Object obj) {
        this(4);
        this.f3306a = 4;
    }
}
