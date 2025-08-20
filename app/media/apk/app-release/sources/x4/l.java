package x4;

import java.util.concurrent.CancellationException;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4197a;

    /* renamed from: b  reason: collision with root package name */
    public final p4.l f4198b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Throwable f4199d;

    public l(Object obj, p4.l lVar, Object obj2, Throwable th) {
        this.f4197a = obj;
        this.f4198b = lVar;
        this.c = obj2;
        this.f4199d = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    public static l a(l lVar, CancellationException cancellationException, int i5) {
        Object obj;
        p4.l lVar2;
        Object obj2 = null;
        if ((i5 & 1) != 0) {
            obj = lVar.f4197a;
        } else {
            obj = null;
        }
        if ((i5 & 2) != 0) {
            lVar.getClass();
        }
        if ((i5 & 4) != 0) {
            lVar2 = lVar.f4198b;
        } else {
            lVar2 = null;
        }
        if ((i5 & 8) != 0) {
            obj2 = lVar.c;
        }
        CancellationException cancellationException2 = cancellationException;
        if ((i5 & 16) != 0) {
            cancellationException2 = lVar.f4199d;
        }
        lVar.getClass();
        return new l(obj, lVar2, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return h4.i.b(this.f4197a, lVar.f4197a) && h4.i.b(null, null) && h4.i.b(this.f4198b, lVar.f4198b) && h4.i.b(this.c, lVar.c) && h4.i.b(this.f4199d, lVar.f4199d);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f4197a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 961;
        p4.l lVar = this.f4198b;
        int hashCode2 = (hashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.c;
        int hashCode3 = (hashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f4199d;
        return hashCode3 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f4197a + ", cancelHandler=null, onCancellation=" + this.f4198b + ", idempotentResume=" + this.c + ", cancelCause=" + this.f4199d + ')';
    }

    public /* synthetic */ l(Object obj, p4.l lVar, CancellationException cancellationException, int i5) {
        this(obj, (i5 & 4) != 0 ? null : lVar, (Object) null, (i5 & 16) != 0 ? null : cancellationException);
    }
}
