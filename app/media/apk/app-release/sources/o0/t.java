package o0;

import android.app.PendingIntent;
import android.os.Bundle;
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public Object f2282a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2283b;
    public final /* synthetic */ com.google.android.gms.common.internal.a c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2284d;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f2285e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f2286f;

    public t(com.google.android.gms.common.internal.a aVar, int i5, Bundle bundle) {
        this.f2286f = aVar;
        Boolean bool = Boolean.TRUE;
        this.c = aVar;
        this.f2282a = bool;
        this.f2283b = false;
        this.f2284d = i5;
        this.f2285e = bundle;
    }

    public final /* bridge */ void a() {
        l0.a aVar;
        com.google.android.gms.common.internal.a aVar2 = this.f2286f;
        PendingIntent pendingIntent = null;
        int i5 = this.f2284d;
        if (i5 == 0) {
            if (!c()) {
                aVar2.t(1, null);
                aVar = new l0.a(8, null);
            } else {
                return;
            }
        } else {
            aVar2.t(1, null);
            Bundle bundle = this.f2285e;
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
            }
            aVar = new l0.a(i5, pendingIntent);
        }
        b(aVar);
    }

    public abstract void b(l0.a aVar);

    public abstract boolean c();

    public final void d() {
        synchronized (this) {
            this.f2282a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.c.f596k) {
            this.c.f596k.remove(this);
        }
    }
}
