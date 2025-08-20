package e1;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import n0.a0;
import o0.r;
import org.json.JSONException;
import q.o;
/* loaded from: classes.dex */
public final class a extends com.google.android.gms.common.internal.a implements d1.c {
    public final o0.e A;
    public final Bundle B;
    public final Integer C;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f1050z;

    public a(Context context, Looper looper, o0.e eVar, Bundle bundle, m0.f fVar, m0.g gVar) {
        super(context, looper, 44, eVar, fVar, gVar);
        this.f1050z = true;
        this.A = eVar;
        this.B = bundle;
        this.C = eVar.f2215g;
    }

    @Override // d1.c
    public final void a() {
        this.f594i = new o0.c(this);
        t(2, null);
    }

    @Override // com.google.android.gms.common.internal.a, m0.b
    public final boolean e() {
        return this.f1050z;
    }

    @Override // d1.c
    public final void f(e eVar) {
        GoogleSignInAccount googleSignInAccount;
        if (eVar != null) {
            try {
                Account account = this.A.f2210a;
                if (account == null) {
                    account = new Account("<<default account>>", "com.google");
                }
                if ("<<default account>>".equals(account.name)) {
                    k0.a a6 = k0.a.a(this.c);
                    String b6 = a6.b("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(b6)) {
                        String b7 = a6.b("googleSignInAccount:" + b6);
                        if (b7 != null) {
                            try {
                                googleSignInAccount = GoogleSignInAccount.a(b7);
                            } catch (JSONException unused) {
                            }
                            Integer num = this.C;
                            t0.a.k(num);
                            r rVar = new r(2, account, num.intValue(), googleSignInAccount);
                            f fVar = (f) l();
                            Parcel obtain = Parcel.obtain();
                            obtain.writeInterfaceToken(fVar.c);
                            int i5 = w0.b.f3343a;
                            obtain.writeInt(1);
                            int f02 = t0.a.f0(obtain, 20293);
                            t0.a.i0(obtain, 1, 4);
                            obtain.writeInt(1);
                            t0.a.Z(obtain, 2, rVar, 0);
                            t0.a.h0(obtain, f02);
                            obtain.writeStrongBinder((d) eVar);
                            Parcel obtain2 = Parcel.obtain();
                            fVar.f3342b.transact(12, obtain, obtain2, 0);
                            obtain2.readException();
                            obtain.recycle();
                            obtain2.recycle();
                            return;
                        }
                    }
                }
                googleSignInAccount = null;
                Integer num2 = this.C;
                t0.a.k(num2);
                r rVar2 = new r(2, account, num2.intValue(), googleSignInAccount);
                f fVar2 = (f) l();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(fVar2.c);
                int i52 = w0.b.f3343a;
                obtain3.writeInt(1);
                int f022 = t0.a.f0(obtain3, 20293);
                t0.a.i0(obtain3, 1, 4);
                obtain3.writeInt(1);
                t0.a.Z(obtain3, 2, rVar2, 0);
                t0.a.h0(obtain3, f022);
                obtain3.writeStrongBinder((d) eVar);
                Parcel obtain22 = Parcel.obtain();
                fVar2.f3342b.transact(12, obtain3, obtain22, 0);
                obtain22.readException();
                obtain3.recycle();
                obtain22.recycle();
                return;
            } catch (RemoteException e6) {
                Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
                try {
                    a0 a0Var = (a0) eVar;
                    a0Var.f2037b.post(new o(a0Var, 2, new i(1, new l0.a(8, null), null)));
                    return;
                } catch (RemoteException unused2) {
                    Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e6);
                    return;
                }
            }
        }
        throw new NullPointerException("Expecting a valid ISignInCallbacks");
    }

    @Override // m0.b
    public final int h() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface i(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof f) {
            return (f) queryLocalInterface;
        }
        return new w0.a(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle k() {
        o0.e eVar = this.A;
        boolean equals = this.c.getPackageName().equals(eVar.f2212d);
        Bundle bundle = this.B;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", eVar.f2212d);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String m() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }
}
