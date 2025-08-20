package c3;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class g implements j3.f, h {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f505a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f506b;
    public final HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f507d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f508e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f509f;

    /* renamed from: g  reason: collision with root package name */
    public int f510g;

    /* renamed from: h  reason: collision with root package name */
    public final i f511h;

    public g(FlutterJNI flutterJNI) {
        ExecutorService executorService = z2.b.a().c;
        this.f506b = new HashMap();
        this.c = new HashMap();
        this.f507d = new Object();
        this.f508e = new AtomicBoolean(false);
        this.f509f = new HashMap();
        this.f510g = 1;
        this.f511h = new i();
        new WeakHashMap();
        this.f505a = flutterJNI;
    }

    public final void a(final int i5, final long j5, final e eVar, final String str, final ByteBuffer byteBuffer) {
        i iVar;
        if (eVar != null) {
            iVar = eVar.f502b;
        } else {
            iVar = null;
        }
        String a6 = u3.a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            x.a.a(t0.a.U(a6), i5);
        } else {
            String U = t0.a.U(a6);
            try {
                if (t0.a.f2912e == null) {
                    t0.a.f2912e = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                t0.a.f2912e.invoke(null, Long.valueOf(t0.a.c), U, Integer.valueOf(i5));
            } catch (Exception e6) {
                t0.a.C("asyncTraceBegin", e6);
            }
        }
        Runnable runnable = new Runnable() { // from class: c3.c
            @Override // java.lang.Runnable
            public final void run() {
                long j6 = j5;
                FlutterJNI flutterJNI = g.this.f505a;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String a7 = u3.a.a(sb.toString());
                int i6 = Build.VERSION.SDK_INT;
                int i7 = i5;
                String U2 = t0.a.U(a7);
                if (i6 >= 29) {
                    x.a.b(U2, i7);
                } else {
                    try {
                        if (t0.a.f2913f == null) {
                            t0.a.f2913f = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        t0.a.f2913f.invoke(null, Long.valueOf(t0.a.c), U2, Integer.valueOf(i7));
                    } catch (Exception e7) {
                        t0.a.C("asyncTraceEnd", e7);
                    }
                }
                try {
                    u3.a.b("DartMessenger#handleMessageFromDart on " + str2);
                    e eVar2 = eVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    if (eVar2 != null) {
                        try {
                            eVar2.f501a.i(byteBuffer2, new f(flutterJNI, i7));
                        } catch (Error e8) {
                            Thread currentThread = Thread.currentThread();
                            if (currentThread.getUncaughtExceptionHandler() != null) {
                                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e8);
                            } else {
                                throw e8;
                            }
                        } catch (Exception e9) {
                            Log.e("DartMessenger", "Uncaught exception in binary message listener", e9);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                    }
                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i7);
                    if (byteBuffer2 != null) {
                        byteBuffer2.limit(0);
                    }
                    Trace.endSection();
                } finally {
                    flutterJNI.cleanupMessageData(j6);
                }
            }
        };
        if (iVar == null) {
            iVar = this.f511h;
        }
        iVar.f512a.post(runnable);
    }

    public final void b(String str, j3.d dVar) {
        synchronized (this.f507d) {
            if (dVar == null) {
                this.f506b.remove(str);
                return;
            }
            try {
                this.f506b.put(str, new e(dVar, null));
                List<d> list = (List) this.c.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    ByteBuffer byteBuffer = dVar2.f499a;
                    a(dVar2.f500b, dVar2.c, (e) this.f506b.get(str), str, byteBuffer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // j3.f
    public final void f(String str, j3.d dVar) {
        b(str, dVar);
    }

    @Override // j3.f
    public final void g(String str, ByteBuffer byteBuffer) {
        l(str, byteBuffer, null);
    }

    @Override // j3.f
    public final void l(String str, ByteBuffer byteBuffer, j3.e eVar) {
        u3.a.b("DartMessenger#send on " + str);
        try {
            int i5 = this.f510g;
            this.f510g = i5 + 1;
            if (eVar != null) {
                this.f509f.put(Integer.valueOf(i5), eVar);
            }
            FlutterJNI flutterJNI = this.f505a;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i5);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i5);
            }
            Trace.endSection();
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
