package n0;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.lifecycle.l0;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* renamed from: o  reason: collision with root package name */
    public static final Status f2051o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: q  reason: collision with root package name */
    public static final Object f2052q = new Object();

    /* renamed from: r  reason: collision with root package name */
    public static e f2053r;

    /* renamed from: a  reason: collision with root package name */
    public long f2054a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2055b;
    public o0.l c;

    /* renamed from: d  reason: collision with root package name */
    public q0.c f2056d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f2057e;

    /* renamed from: f  reason: collision with root package name */
    public final l0.d f2058f;

    /* renamed from: g  reason: collision with root package name */
    public final f.e f2059g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicInteger f2060h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f2061i;

    /* renamed from: j  reason: collision with root package name */
    public final ConcurrentHashMap f2062j;

    /* renamed from: k  reason: collision with root package name */
    public final g.c f2063k;

    /* renamed from: l  reason: collision with root package name */
    public final g.c f2064l;

    /* renamed from: m  reason: collision with root package name */
    public final w0.e f2065m;

    /* renamed from: n  reason: collision with root package name */
    public volatile boolean f2066n;

    /* JADX WARN: Type inference failed for: r2v5, types: [w0.e, android.os.Handler] */
    public e(Context context, Looper looper) {
        l0.d dVar = l0.d.f1891d;
        this.f2054a = 10000L;
        this.f2055b = false;
        boolean z5 = true;
        this.f2060h = new AtomicInteger(1);
        this.f2061i = new AtomicInteger(0);
        this.f2062j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f2063k = new g.c(0);
        this.f2064l = new g.c(0);
        this.f2066n = true;
        this.f2057e = context;
        ?? handler = new Handler(looper, this);
        this.f2065m = handler;
        this.f2058f = dVar;
        this.f2059g = new f.e();
        PackageManager packageManager = context.getPackageManager();
        if (m2.d0.f1981i == null) {
            m2.d0.f1981i = Boolean.valueOf((Build.VERSION.SDK_INT < 26 || !packageManager.hasSystemFeature("android.hardware.type.automotive")) ? false : false);
        }
        if (m2.d0.f1981i.booleanValue()) {
            this.f2066n = false;
        }
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static Status c(a aVar, l0.a aVar2) {
        String valueOf = String.valueOf(aVar2);
        return new Status(17, "API: " + ((String) aVar.f2033b.c) + " is not available on this device. Connection failed with: " + valueOf, aVar2.f1885e, aVar2);
    }

    public static e e(Context context) {
        e eVar;
        synchronized (f2052q) {
            try {
                if (f2053r == null) {
                    Looper looper = o0.g0.a().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = l0.d.c;
                    f2053r = new e(applicationContext, looper);
                }
                eVar = f2053r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final boolean a() {
        if (this.f2055b) {
            return false;
        }
        o0.j.b().getClass();
        int i5 = ((SparseIntArray) this.f2059g.f1222b).get(203400000, -1);
        if (i5 != -1 && i5 != 0) {
            return false;
        }
        return true;
    }

    public final boolean b(l0.a aVar, int i5) {
        PendingIntent pendingIntent;
        Boolean bool;
        boolean booleanValue;
        boolean isInstantApp;
        PendingIntent pendingIntent2;
        Boolean bool2;
        l0.d dVar = this.f2058f;
        Context context = this.f2057e;
        dVar.getClass();
        synchronized (t0.a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = t0.a.f2909a;
            pendingIntent = null;
            if (context2 != null && (bool2 = t0.a.f2910b) != null && context2 == applicationContext) {
                booleanValue = bool2.booleanValue();
            }
            t0.a.f2910b = null;
            if (Build.VERSION.SDK_INT >= 26) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                bool = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    t0.a.f2910b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    bool = Boolean.FALSE;
                }
                t0.a.f2909a = applicationContext;
                booleanValue = t0.a.f2910b.booleanValue();
            }
            t0.a.f2910b = bool;
            t0.a.f2909a = applicationContext;
            booleanValue = t0.a.f2910b.booleanValue();
        }
        if (booleanValue) {
            return false;
        }
        int i6 = aVar.f1884d;
        if (i6 == 0 || (pendingIntent2 = aVar.f1885e) == null) {
            Intent a6 = dVar.a(context, i6, null);
            if (a6 != null) {
                pendingIntent = PendingIntent.getActivity(context, 0, a6, x0.c.f3385a | 134217728);
            }
            pendingIntent2 = pendingIntent;
        }
        if (pendingIntent2 == null) {
            return false;
        }
        int i7 = aVar.f1884d;
        int i8 = GoogleApiActivity.f580b;
        Intent intent = new Intent(context, GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent2);
        intent.putExtra("failing_client_id", i5);
        intent.putExtra("notify_manager", true);
        dVar.f(context, i7, PendingIntent.getActivity(context, 0, intent, w0.d.f3346a | 134217728));
        return true;
    }

    public final q d(m0.e eVar) {
        a aVar = eVar.f1962e;
        ConcurrentHashMap concurrentHashMap = this.f2062j;
        q qVar = (q) concurrentHashMap.get(aVar);
        if (qVar == null) {
            qVar = new q(this, eVar);
            concurrentHashMap.put(aVar, qVar);
        }
        if (qVar.f2083b.e()) {
            this.f2064l.add(aVar);
        }
        qVar.m();
        return qVar;
    }

    public final void f(l0.a aVar, int i5) {
        if (b(aVar, i5)) {
            return;
        }
        w0.e eVar = this.f2065m;
        eVar.sendMessage(eVar.obtainMessage(5, i5, 0, aVar));
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [q0.c, m0.e] */
    /* JADX WARN: Type inference failed for: r0v66, types: [q0.c, m0.e] */
    /* JADX WARN: Type inference failed for: r6v5, types: [q0.c, m0.e] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        q qVar;
        Status status;
        l0.c[] b6;
        int i5 = message.what;
        w0.e eVar = this.f2065m;
        ConcurrentHashMap concurrentHashMap = this.f2062j;
        l0 l0Var = q0.c.f2511i;
        Context context = this.f2057e;
        long j5 = 300000;
        switch (i5) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j5 = 10000;
                }
                this.f2054a = j5;
                eVar.removeMessages(12);
                for (a aVar : concurrentHashMap.keySet()) {
                    eVar.sendMessageDelayed(eVar.obtainMessage(12, aVar), this.f2054a);
                }
                break;
            case 2:
                a2.l.u(message.obj);
                throw null;
            case 3:
                for (q qVar2 : concurrentHashMap.values()) {
                    t0.a.g(qVar2.f2092l.f2065m);
                    qVar2.f2091k = null;
                    qVar2.m();
                }
                break;
            case 4:
            case 8:
            case 13:
                y yVar = (y) message.obj;
                q qVar3 = (q) concurrentHashMap.get(yVar.c.f1962e);
                if (qVar3 == null) {
                    qVar3 = d(yVar.c);
                }
                boolean e6 = qVar3.f2083b.e();
                v vVar = yVar.f2110a;
                if (e6 && this.f2061i.get() != yVar.f2111b) {
                    vVar.c(f2051o);
                    qVar3.p();
                    break;
                } else {
                    qVar3.n(vVar);
                    break;
                }
                break;
            case 5:
                int i6 = message.arg1;
                l0.a aVar2 = (l0.a) message.obj;
                Iterator it = concurrentHashMap.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        qVar = (q) it.next();
                        if (qVar.f2087g == i6) {
                        }
                    } else {
                        qVar = null;
                    }
                }
                if (qVar != null) {
                    int i7 = aVar2.f1884d;
                    if (i7 == 13) {
                        this.f2058f.getClass();
                        AtomicBoolean atomicBoolean = l0.i.f1894a;
                        qVar.e(new Status(17, "Error resolution was canceled by the user, original error message: " + l0.a.a(i7) + ": " + aVar2.f1886f, null, null));
                        break;
                    } else {
                        qVar.e(c(qVar.c, aVar2));
                        break;
                    }
                } else {
                    Log.wtf("GoogleApiManager", a2.l.p("Could not find API instance ", i6, " while trying to fail enqueued calls.").toString(), new Exception());
                    break;
                }
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    c.b((Application) context.getApplicationContext());
                    c cVar = c.f2044e;
                    cVar.a(new n(this));
                    AtomicBoolean atomicBoolean2 = cVar.f2046b;
                    boolean z5 = atomicBoolean2.get();
                    AtomicBoolean atomicBoolean3 = cVar.f2045a;
                    if (!z5) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean3.set(true);
                        }
                    }
                    if (!atomicBoolean3.get()) {
                        this.f2054a = 300000L;
                        break;
                    }
                }
                break;
            case 7:
                d((m0.e) message.obj);
                break;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                if (concurrentHashMap.containsKey(message.obj)) {
                    q qVar4 = (q) concurrentHashMap.get(message.obj);
                    t0.a.g(qVar4.f2092l.f2065m);
                    if (qVar4.f2089i) {
                        qVar4.m();
                        break;
                    }
                }
                break;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                g.c cVar2 = this.f2064l;
                Iterator it2 = cVar2.iterator();
                while (it2.hasNext()) {
                    q qVar5 = (q) concurrentHashMap.remove((a) it2.next());
                    if (qVar5 != null) {
                        qVar5.p();
                    }
                }
                cVar2.clear();
                break;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    q qVar6 = (q) concurrentHashMap.get(message.obj);
                    e eVar2 = qVar6.f2092l;
                    t0.a.g(eVar2.f2065m);
                    boolean z6 = qVar6.f2089i;
                    if (z6) {
                        if (z6) {
                            e eVar3 = qVar6.f2092l;
                            w0.e eVar4 = eVar3.f2065m;
                            a aVar3 = qVar6.c;
                            eVar4.removeMessages(11, aVar3);
                            eVar3.f2065m.removeMessages(9, aVar3);
                            qVar6.f2089i = false;
                        }
                        if (eVar2.f2058f.b(eVar2.f2057e, l0.e.f1892a) == 18) {
                            status = new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null);
                        } else {
                            status = new Status(22, "API failed to connect while resuming due to an unknown error.", null, null);
                        }
                        qVar6.e(status);
                        qVar6.f2083b.d("Timing out connection while resuming.");
                        break;
                    }
                }
                break;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                if (concurrentHashMap.containsKey(message.obj)) {
                    q qVar7 = (q) concurrentHashMap.get(message.obj);
                    t0.a.g(qVar7.f2092l.f2065m);
                    com.google.android.gms.common.internal.a aVar4 = qVar7.f2083b;
                    if (aVar4.p() && qVar7.f2086f.size() == 0) {
                        k kVar = qVar7.f2084d;
                        if (kVar.f2076a.isEmpty() && kVar.f2077b.isEmpty()) {
                            aVar4.d("Timing out service connection.");
                            break;
                        } else {
                            qVar7.j();
                            break;
                        }
                    }
                }
                break;
            case 14:
                a2.l.u(message.obj);
                throw null;
            case 15:
                r rVar = (r) message.obj;
                if (concurrentHashMap.containsKey(rVar.f2093a)) {
                    q qVar8 = (q) concurrentHashMap.get(rVar.f2093a);
                    if (qVar8.f2090j.contains(rVar) && !qVar8.f2089i) {
                        if (!qVar8.f2083b.p()) {
                            qVar8.m();
                            break;
                        } else {
                            qVar8.g();
                            break;
                        }
                    }
                }
                break;
            case 16:
                r rVar2 = (r) message.obj;
                if (concurrentHashMap.containsKey(rVar2.f2093a)) {
                    q qVar9 = (q) concurrentHashMap.get(rVar2.f2093a);
                    if (qVar9.f2090j.remove(rVar2)) {
                        e eVar5 = qVar9.f2092l;
                        eVar5.f2065m.removeMessages(15, rVar2);
                        eVar5.f2065m.removeMessages(16, rVar2);
                        LinkedList linkedList = qVar9.f2082a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean hasNext = it3.hasNext();
                            l0.c cVar3 = rVar2.f2094b;
                            if (hasNext) {
                                v vVar2 = (v) it3.next();
                                if ((vVar2 instanceof v) && (b6 = vVar2.b(qVar9)) != null) {
                                    int length = b6.length;
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= length) {
                                            break;
                                        } else if (x4.x.m(b6[i8], cVar3)) {
                                            if (i8 >= 0) {
                                                arrayList.add(vVar2);
                                            }
                                        } else {
                                            i8++;
                                        }
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    v vVar3 = (v) arrayList.get(i9);
                                    linkedList.remove(vVar3);
                                    vVar3.d(new m0.j(cVar3));
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                o0.l lVar = this.c;
                if (lVar != null) {
                    if (lVar.c > 0 || a()) {
                        if (this.f2056d == null) {
                            this.f2056d = new m0.e(context, l0Var, m0.d.f1957b);
                        }
                        this.f2056d.b(lVar);
                    }
                    this.c = null;
                    break;
                }
                break;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                x xVar = (x) message.obj;
                long j6 = xVar.c;
                o0.i iVar = xVar.f2107a;
                int i10 = xVar.f2108b;
                if (j6 == 0) {
                    o0.l lVar2 = new o0.l(i10, Arrays.asList(iVar));
                    if (this.f2056d == null) {
                        this.f2056d = new m0.e(context, l0Var, m0.d.f1957b);
                    }
                    this.f2056d.b(lVar2);
                    break;
                } else {
                    o0.l lVar3 = this.c;
                    if (lVar3 != null) {
                        List list = lVar3.f2266d;
                        if (lVar3.c == i10 && (list == null || list.size() < xVar.f2109d)) {
                            o0.l lVar4 = this.c;
                            if (lVar4.f2266d == null) {
                                lVar4.f2266d = new ArrayList();
                            }
                            lVar4.f2266d.add(iVar);
                        } else {
                            eVar.removeMessages(17);
                            o0.l lVar5 = this.c;
                            if (lVar5 != null) {
                                if (lVar5.c > 0 || a()) {
                                    if (this.f2056d == null) {
                                        this.f2056d = new m0.e(context, l0Var, m0.d.f1957b);
                                    }
                                    this.f2056d.b(lVar5);
                                }
                                this.c = null;
                            }
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(iVar);
                        this.c = new o0.l(i10, arrayList2);
                        eVar.sendMessageDelayed(eVar.obtainMessage(17), xVar.c);
                        break;
                    }
                }
                break;
            case 19:
                this.f2055b = false;
                break;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i5);
                return false;
        }
        return true;
    }
}
