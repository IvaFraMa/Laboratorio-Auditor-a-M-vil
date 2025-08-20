package k0;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class a {
    public static final ReentrantLock c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public static a f1856d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f1857a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f1858b;

    public a(Context context) {
        this.f1858b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static a a(Context context) {
        t0.a.k(context);
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        try {
            if (f1856d == null) {
                f1856d = new a(context.getApplicationContext());
            }
            a aVar = f1856d;
            reentrantLock.unlock();
            return aVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final String b(String str) {
        ReentrantLock reentrantLock = this.f1857a;
        reentrantLock.lock();
        try {
            return this.f1858b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
