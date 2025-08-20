package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p0.a;
/* loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new y.a(2);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final String f582d;

    public Scope(String str, int i5) {
        t0.a.i("scopeUri must not be null or empty", str);
        this.c = i5;
        this.f582d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f582d.equals(((Scope) obj).f582d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f582d.hashCode();
    }

    public final String toString() {
        return this.f582d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.a0(parcel, 2, this.f582d);
        t0.a.h0(parcel, f02);
    }
}
