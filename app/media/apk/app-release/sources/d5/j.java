package d5;

import c5.z;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1027a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f1028b;
    public static final int c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f1029d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f1030e;

    /* renamed from: f  reason: collision with root package name */
    public static final f f1031f;

    /* renamed from: g  reason: collision with root package name */
    public static final a.a f1032g;

    /* renamed from: h  reason: collision with root package name */
    public static final a.a f1033h;

    static {
        String str;
        int i5 = z.f567a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f1027a = str;
        f1028b = h4.i.y("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i6 = z.f567a;
        if (i6 < 2) {
            i6 = 2;
        }
        c = h4.i.z("kotlinx.coroutines.scheduler.core.pool.size", i6, 1, 0, 8);
        f1029d = h4.i.z("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f1030e = TimeUnit.SECONDS.toNanos(h4.i.y("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1031f = f.f1023e;
        f1032g = new a.a(0);
        f1033h = new a.a(1);
    }
}
