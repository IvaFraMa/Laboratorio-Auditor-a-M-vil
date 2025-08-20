package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p0.a;
/* loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new y.a(1);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final String f568d;

    /* renamed from: e  reason: collision with root package name */
    public final String f569e;

    /* renamed from: f  reason: collision with root package name */
    public final String f570f;

    /* renamed from: g  reason: collision with root package name */
    public final String f571g;

    /* renamed from: h  reason: collision with root package name */
    public final Uri f572h;

    /* renamed from: i  reason: collision with root package name */
    public String f573i;

    /* renamed from: j  reason: collision with root package name */
    public final long f574j;

    /* renamed from: k  reason: collision with root package name */
    public final String f575k;

    /* renamed from: l  reason: collision with root package name */
    public final List f576l;

    /* renamed from: m  reason: collision with root package name */
    public final String f577m;

    /* renamed from: n  reason: collision with root package name */
    public final String f578n;

    /* renamed from: o  reason: collision with root package name */
    public final HashSet f579o = new HashSet();

    public GoogleSignInAccount(int i5, String str, String str2, String str3, String str4, Uri uri, String str5, long j5, String str6, ArrayList arrayList, String str7, String str8) {
        this.c = i5;
        this.f568d = str;
        this.f569e = str2;
        this.f570f = str3;
        this.f571g = str4;
        this.f572h = uri;
        this.f573i = str5;
        this.f574j = j5;
        this.f575k = str6;
        this.f576l = arrayList;
        this.f577m = str7;
        this.f578n = str8;
    }

    public static GoogleSignInAccount a(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            hashSet.add(new Scope(jSONArray.getString(i5), 1));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        Long valueOf = Long.valueOf(parseLong);
        String string = jSONObject.getString("obfuscatedIdentifier");
        long longValue = valueOf.longValue();
        t0.a.h(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, null, longValue, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        } else {
            str7 = null;
        }
        googleSignInAccount.f573i = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (googleSignInAccount.f575k.equals(this.f575k)) {
            HashSet hashSet = new HashSet(googleSignInAccount.f576l);
            hashSet.addAll(googleSignInAccount.f579o);
            HashSet hashSet2 = new HashSet(this.f576l);
            hashSet2.addAll(this.f579o);
            if (hashSet.equals(hashSet2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        HashSet hashSet = new HashSet(this.f576l);
        hashSet.addAll(this.f579o);
        return hashSet.hashCode() + ((this.f575k.hashCode() + 527) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.a0(parcel, 2, this.f568d);
        t0.a.a0(parcel, 3, this.f569e);
        t0.a.a0(parcel, 4, this.f570f);
        t0.a.a0(parcel, 5, this.f571g);
        t0.a.Z(parcel, 6, this.f572h, i5);
        t0.a.a0(parcel, 7, this.f573i);
        t0.a.i0(parcel, 8, 8);
        parcel.writeLong(this.f574j);
        t0.a.a0(parcel, 9, this.f575k);
        t0.a.c0(parcel, 10, this.f576l);
        t0.a.a0(parcel, 11, this.f577m);
        t0.a.a0(parcel, 12, this.f578n);
        t0.a.h0(parcel, f02);
    }
}
