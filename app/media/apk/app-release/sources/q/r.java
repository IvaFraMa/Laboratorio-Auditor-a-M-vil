package q;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import androidx.lifecycle.m0;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import m2.d0;
/* loaded from: classes.dex */
public abstract class r implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, m0, androidx.lifecycle.h, v.g {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f2485k = new Object();

    /* renamed from: b  reason: collision with root package name */
    public Bundle f2487b;

    /* renamed from: e  reason: collision with root package name */
    public q f2489e;

    /* renamed from: g  reason: collision with root package name */
    public androidx.lifecycle.t f2491g;

    /* renamed from: h  reason: collision with root package name */
    public v.f f2492h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f2493i;

    /* renamed from: j  reason: collision with root package name */
    public final n f2494j;

    /* renamed from: a  reason: collision with root package name */
    public final int f2486a = -1;
    public final String c = UUID.randomUUID().toString();

    /* renamed from: d  reason: collision with root package name */
    public final v f2488d = new v();

    /* renamed from: f  reason: collision with root package name */
    public final androidx.lifecycle.l f2490f = androidx.lifecycle.l.f278g;

    public r() {
        new androidx.lifecycle.v();
        new AtomicInteger();
        this.f2493i = new ArrayList();
        this.f2494j = new n(this);
        i();
    }

    @Override // androidx.lifecycle.h
    public final s.b a() {
        j();
        throw null;
    }

    @Override // v.g
    public final v.e b() {
        return this.f2492h.f3115b;
    }

    @Override // androidx.lifecycle.m0
    public final d0 c() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t e() {
        return this.f2491g;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [q.q, java.lang.Object] */
    public final q f() {
        if (this.f2489e == null) {
            ?? obj = new Object();
            Object obj2 = f2485k;
            obj.f2483a = obj2;
            obj.f2484b = obj2;
            obj.c = obj2;
            this.f2489e = obj;
        }
        return this.f2489e;
    }

    public final int g() {
        return this.f2490f.ordinal();
    }

    public final v h() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void i() {
        this.f2491g = new androidx.lifecycle.t(this);
        this.f2492h = new v.f(this);
        ArrayList arrayList = this.f2493i;
        n nVar = this.f2494j;
        if (!arrayList.contains(nVar)) {
            if (this.f2486a >= 0) {
                nVar.a();
            } else {
                arrayList.add(nVar);
            }
        }
    }

    public final void j() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final void startActivityForResult(Intent intent, int i5) {
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
