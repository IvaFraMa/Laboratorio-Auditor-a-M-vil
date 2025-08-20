package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import l0.c;
import m0.b;
import n0.d;
import n0.i;
import o0.a0;
import o0.b0;
import o0.c0;
import o0.d0;
import o0.e;
import o0.g;
import o0.g0;
import o0.h;
import o0.h0;
import o0.t;
import o0.v;
import o0.x;
import o0.y;
import o0.z;
/* loaded from: classes.dex */
public abstract class a implements b {

    /* renamed from: y  reason: collision with root package name */
    public static final c[] f586y = new c[0];

    /* renamed from: a  reason: collision with root package name */
    public volatile String f587a;

    /* renamed from: b  reason: collision with root package name */
    public h0 f588b;
    public final Context c;

    /* renamed from: d  reason: collision with root package name */
    public final g0 f589d;

    /* renamed from: e  reason: collision with root package name */
    public final x f590e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f591f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f592g;

    /* renamed from: h  reason: collision with root package name */
    public v f593h;

    /* renamed from: i  reason: collision with root package name */
    public o0.b f594i;

    /* renamed from: j  reason: collision with root package name */
    public IInterface f595j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f596k;

    /* renamed from: l  reason: collision with root package name */
    public z f597l;

    /* renamed from: m  reason: collision with root package name */
    public int f598m;

    /* renamed from: n  reason: collision with root package name */
    public final o0.c f599n;

    /* renamed from: o  reason: collision with root package name */
    public final o0.c f600o;
    public final int p;

    /* renamed from: q  reason: collision with root package name */
    public final String f601q;

    /* renamed from: r  reason: collision with root package name */
    public volatile String f602r;

    /* renamed from: s  reason: collision with root package name */
    public l0.a f603s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f604t;

    /* renamed from: u  reason: collision with root package name */
    public volatile c0 f605u;

    /* renamed from: v  reason: collision with root package name */
    public final AtomicInteger f606v;

    /* renamed from: w  reason: collision with root package name */
    public final Set f607w;

    /* renamed from: x  reason: collision with root package name */
    public final Account f608x;

    public a(Context context, Looper looper, int i5, e eVar, d dVar, i iVar) {
        synchronized (g0.f2242h) {
            try {
                if (g0.f2243i == null) {
                    g0.f2243i = new g0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g0 g0Var = g0.f2243i;
        Object obj = l0.d.c;
        if (dVar != null) {
            if (iVar != null) {
                o0.c cVar = new o0.c(dVar);
                o0.c cVar2 = new o0.c(iVar);
                String str = eVar.f2213e;
                this.f587a = null;
                this.f591f = new Object();
                this.f592g = new Object();
                this.f596k = new ArrayList();
                this.f598m = 1;
                this.f603s = null;
                this.f604t = false;
                this.f605u = null;
                this.f606v = new AtomicInteger(0);
                if (context != null) {
                    this.c = context;
                    if (looper != null) {
                        t0.a.j(g0Var, "Supervisor must not be null");
                        this.f589d = g0Var;
                        this.f590e = new x(this, looper);
                        this.p = i5;
                        this.f599n = cVar;
                        this.f600o = cVar2;
                        this.f601q = str;
                        this.f608x = eVar.f2210a;
                        Set<Scope> set = eVar.c;
                        for (Scope scope : set) {
                            if (!set.contains(scope)) {
                                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
                            }
                        }
                        this.f607w = set;
                        return;
                    }
                    throw new NullPointerException("Looper must not be null");
                }
                throw new NullPointerException("Context must not be null");
            }
            throw new NullPointerException("null reference");
        }
        throw new NullPointerException("null reference");
    }

    public static /* bridge */ /* synthetic */ void r(a aVar) {
        int i5;
        int i6;
        synchronized (aVar.f591f) {
            i5 = aVar.f598m;
        }
        if (i5 == 3) {
            aVar.f604t = true;
            i6 = 5;
        } else {
            i6 = 4;
        }
        x xVar = aVar.f590e;
        xVar.sendMessage(xVar.obtainMessage(i6, aVar.f606v.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean s(a aVar, int i5, int i6, IInterface iInterface) {
        synchronized (aVar.f591f) {
            try {
                if (aVar.f598m != i5) {
                    return false;
                }
                aVar.t(i6, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // m0.b
    public final Set b() {
        return e() ? this.f607w : Collections.emptySet();
    }

    @Override // m0.b
    public final void c() {
        this.f606v.incrementAndGet();
        synchronized (this.f596k) {
            try {
                int size = this.f596k.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((t) this.f596k.get(i5)).d();
                }
                this.f596k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f592g) {
            this.f593h = null;
        }
        t(1, null);
    }

    @Override // m0.b
    public final void d(String str) {
        this.f587a = str;
        c();
    }

    @Override // m0.b
    public /* bridge */ /* synthetic */ boolean e() {
        return false;
    }

    @Override // m0.b
    public final void g(h hVar, Set set) {
        Bundle k5 = k();
        String str = this.f602r;
        int i5 = l0.e.f1892a;
        Scope[] scopeArr = g.f2228q;
        Bundle bundle = new Bundle();
        int i6 = this.p;
        c[] cVarArr = g.f2229r;
        g gVar = new g(6, i6, i5, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        gVar.f2232f = this.c.getPackageName();
        gVar.f2235i = k5;
        if (set != null) {
            gVar.f2234h = (Scope[]) set.toArray(new Scope[0]);
        }
        if (e()) {
            Account account = this.f608x;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            gVar.f2236j = account;
            if (hVar != null) {
                gVar.f2233g = ((w0.a) hVar).f3342b;
            }
        }
        gVar.f2237k = f586y;
        gVar.f2238l = j();
        try {
            synchronized (this.f592g) {
                try {
                    v vVar = this.f593h;
                    if (vVar != null) {
                        vVar.a(new y(this, this.f606v.get()), gVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e6) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e6);
            int i7 = this.f606v.get();
            x xVar = this.f590e;
            xVar.sendMessage(xVar.obtainMessage(6, i7, 3));
        } catch (RemoteException e7) {
            e = e7;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i8 = this.f606v.get();
            a0 a0Var = new a0(this, 8, null, null);
            x xVar2 = this.f590e;
            xVar2.sendMessage(xVar2.obtainMessage(1, i8, -1, a0Var));
        } catch (SecurityException e8) {
            throw e8;
        } catch (RuntimeException e9) {
            e = e9;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i82 = this.f606v.get();
            a0 a0Var2 = new a0(this, 8, null, null);
            x xVar22 = this.f590e;
            xVar22.sendMessage(xVar22.obtainMessage(1, i82, -1, a0Var2));
        }
    }

    public abstract IInterface i(IBinder iBinder);

    public /* bridge */ /* synthetic */ c[] j() {
        return f586y;
    }

    public abstract Bundle k();

    public final IInterface l() {
        IInterface iInterface;
        synchronized (this.f591f) {
            try {
                if (this.f598m != 5) {
                    if (p()) {
                        iInterface = this.f595j;
                        t0.a.j(iInterface, "Client is connected but service is null");
                    } else {
                        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                    }
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String m();

    public abstract String n();

    public boolean o() {
        if (h() >= 211700000) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        boolean z5;
        synchronized (this.f591f) {
            if (this.f598m == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final boolean q() {
        boolean z5;
        synchronized (this.f591f) {
            int i5 = this.f598m;
            z5 = true;
            if (i5 != 2 && i5 != 3) {
                z5 = false;
            }
        }
        return z5;
    }

    public final void t(int i5, IInterface iInterface) {
        boolean z5;
        h0 h0Var;
        boolean z6 = false;
        if (i5 != 4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (iInterface != null) {
            z6 = true;
        }
        if (z5 == z6) {
            synchronized (this.f591f) {
                try {
                    this.f598m = i5;
                    this.f595j = iInterface;
                    if (i5 != 1) {
                        if (i5 != 2 && i5 != 3) {
                            if (i5 == 4) {
                                t0.a.k(iInterface);
                                System.currentTimeMillis();
                            }
                        } else {
                            z zVar = this.f597l;
                            if (zVar != null && (h0Var = this.f588b) != null) {
                                Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) h0Var.f2251d) + " on " + ((String) h0Var.f2252e));
                                g0 g0Var = this.f589d;
                                String str = (String) this.f588b.f2251d;
                                t0.a.k(str);
                                String str2 = (String) this.f588b.f2252e;
                                if (this.f601q == null) {
                                    this.c.getClass();
                                }
                                g0Var.b(str, str2, zVar, this.f588b.c);
                                this.f606v.incrementAndGet();
                            }
                            z zVar2 = new z(this, this.f606v.get());
                            this.f597l = zVar2;
                            String n5 = n();
                            boolean o5 = o();
                            this.f588b = new h0(n5, o5);
                            if (o5 && h() < 17895000) {
                                throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f588b.f2251d)));
                            }
                            g0 g0Var2 = this.f589d;
                            String str3 = (String) this.f588b.f2251d;
                            t0.a.k(str3);
                            String str4 = (String) this.f588b.f2252e;
                            String str5 = this.f601q;
                            if (str5 == null) {
                                str5 = this.c.getClass().getName();
                            }
                            if (!g0Var2.c(new d0(str3, str4, this.f588b.c), zVar2, str5)) {
                                h0 h0Var2 = this.f588b;
                                Log.w("GmsClient", "unable to connect to service: " + ((String) h0Var2.f2251d) + " on " + ((String) h0Var2.f2252e));
                                int i6 = this.f606v.get();
                                b0 b0Var = new b0(this, 16);
                                x xVar = this.f590e;
                                xVar.sendMessage(xVar.obtainMessage(7, i6, -1, b0Var));
                            }
                        }
                    } else {
                        z zVar3 = this.f597l;
                        if (zVar3 != null) {
                            g0 g0Var3 = this.f589d;
                            String str6 = (String) this.f588b.f2251d;
                            t0.a.k(str6);
                            String str7 = (String) this.f588b.f2252e;
                            if (this.f601q == null) {
                                this.c.getClass();
                            }
                            g0Var3.b(str6, str7, zVar3, this.f588b.c);
                            this.f597l = null;
                        }
                    }
                } finally {
                }
            }
            return;
        }
        throw new IllegalArgumentException();
    }
}
