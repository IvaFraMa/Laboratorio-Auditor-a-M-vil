package x4;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class v0 implements m0 {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4221d = AtomicIntegerFieldUpdater.newUpdater(v0.class, "_isCompleting");

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4222e = AtomicReferenceFieldUpdater.newUpdater(v0.class, Object.class, "_rootCause");

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4223f = AtomicReferenceFieldUpdater.newUpdater(v0.class, Object.class, "_exceptionsHolder");
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;
    public final a1 c;

    public v0(a1 a1Var, Throwable th) {
        this.c = a1Var;
        this._rootCause = th;
    }

    public final void a(Throwable th) {
        Throwable c = c();
        if (c == null) {
            f4222e.set(this, th);
        } else if (th == c) {
        } else {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4223f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
            } else if (obj instanceof Throwable) {
                if (th == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th);
                atomicReferenceFieldUpdater.set(this, arrayList);
            } else if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    @Override // x4.m0
    public final boolean b() {
        return c() == null;
    }

    public final Throwable c() {
        return (Throwable) f4222e.get(this);
    }

    public final boolean d() {
        return c() != null;
    }

    public final boolean e() {
        return f4221d.get(this) != 0;
    }

    @Override // x4.m0
    public final a1 f() {
        return this.c;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4223f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable c = c();
        if (c != null) {
            arrayList.add(0, c);
        }
        if (th != null && !h4.i.b(th, c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, y0.f4233e);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + c() + ", exceptions=" + f4223f.get(this) + ", list=" + this.c + ']';
    }
}
