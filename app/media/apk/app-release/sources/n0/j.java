package n0;

import android.os.Parcel;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public Object f2073a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2074b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2075d;

    public final void a(com.google.android.gms.common.internal.a aVar, f1.i iVar) {
        o0.l lVar = (o0.l) ((o.k) ((j) this.f2075d).f2075d).f2173b;
        q0.a aVar2 = (q0.a) ((q0.d) aVar).l();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(aVar2.c);
        int i5 = w0.b.f3343a;
        if (lVar == null) {
            obtain.writeInt(0);
        } else {
            obtain.writeInt(1);
            lVar.writeToParcel(obtain, 0);
        }
        try {
            aVar2.f3342b.transact(1, obtain, null, 1);
            obtain.recycle();
            iVar.b(null);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }
}
