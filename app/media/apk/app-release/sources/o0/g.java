package o0;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
/* loaded from: classes.dex */
public final class g extends p0.a {
    public static final Parcelable.Creator<g> CREATOR = new y.a(11);

    /* renamed from: q  reason: collision with root package name */
    public static final Scope[] f2228q = new Scope[0];

    /* renamed from: r  reason: collision with root package name */
    public static final l0.c[] f2229r = new l0.c[0];
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2230d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2231e;

    /* renamed from: f  reason: collision with root package name */
    public String f2232f;

    /* renamed from: g  reason: collision with root package name */
    public IBinder f2233g;

    /* renamed from: h  reason: collision with root package name */
    public Scope[] f2234h;

    /* renamed from: i  reason: collision with root package name */
    public Bundle f2235i;

    /* renamed from: j  reason: collision with root package name */
    public Account f2236j;

    /* renamed from: k  reason: collision with root package name */
    public l0.c[] f2237k;

    /* renamed from: l  reason: collision with root package name */
    public l0.c[] f2238l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f2239m;

    /* renamed from: n  reason: collision with root package name */
    public final int f2240n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f2241o;
    public final String p;

    public g(int i5, int i6, int i7, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, l0.c[] cVarArr, l0.c[] cVarArr2, boolean z5, int i8, boolean z6, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? f2228q : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        l0.c[] cVarArr3 = f2229r;
        l0.c[] cVarArr4 = cVarArr == null ? cVarArr3 : cVarArr;
        cVarArr3 = cVarArr2 != null ? cVarArr2 : cVarArr3;
        this.c = i5;
        this.f2230d = i6;
        this.f2231e = i7;
        if ("com.google.android.gms".equals(str)) {
            this.f2232f = "com.google.android.gms";
        } else {
            this.f2232f = str;
        }
        if (i5 < 2) {
            account2 = null;
            if (iBinder != null) {
                int i9 = a.f2194b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface aVar = queryLocalInterface instanceof h ? (h) queryLocalInterface : new w0.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (aVar != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            i0 i0Var = (i0) aVar;
                            Parcel a6 = i0Var.a(i0Var.c(), 2);
                            Account account3 = (Account) x0.b.a(a6, Account.CREATOR);
                            a6.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.f2233g = iBinder;
            account2 = account;
        }
        this.f2236j = account2;
        this.f2234h = scopeArr2;
        this.f2235i = bundle2;
        this.f2237k = cVarArr4;
        this.f2238l = cVarArr3;
        this.f2239m = z5;
        this.f2240n = i8;
        this.f2241o = z6;
        this.p = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        y.a.a(this, parcel, i5);
    }
}
