package o0;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
/* loaded from: classes.dex */
public final class r extends p0.a {
    public static final Parcelable.Creator<r> CREATOR = new y.a(6);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final Account f2275d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2276e;

    /* renamed from: f  reason: collision with root package name */
    public final GoogleSignInAccount f2277f;

    public r(int i5, Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this.c = i5;
        this.f2275d = account;
        this.f2276e = i6;
        this.f2277f = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.Z(parcel, 2, this.f2275d, i5);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f2276e);
        t0.a.Z(parcel, 4, this.f2277f, i5);
        t0.a.h0(parcel, f02);
    }
}
