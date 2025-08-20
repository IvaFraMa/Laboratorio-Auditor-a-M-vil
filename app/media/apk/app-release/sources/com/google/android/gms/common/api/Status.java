package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f.e;
import java.util.Arrays;
import m2.a2;
import m2.h2;
import p0.a;
import q.c0;
import x4.x;
/* loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new y.a(3);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final String f583d;

    /* renamed from: e  reason: collision with root package name */
    public final PendingIntent f584e;

    /* renamed from: f  reason: collision with root package name */
    public final l0.a f585f;

    public Status(int i5, String str, PendingIntent pendingIntent, l0.a aVar) {
        this.c = i5;
        this.f583d = str;
        this.f584e = pendingIntent;
        this.f585f = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            return this.c == status.c && x.m(this.f583d, status.f583d) && x.m(this.f584e, status.f584e) && x.m(this.f585f, status.f585f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), this.f583d, this.f584e, this.f585f});
    }

    public final String toString() {
        e eVar = new e(this);
        String str = this.f583d;
        if (str == null) {
            int i5 = this.c;
            switch (i5) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                case 11:
                case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                default:
                    str = c0.c("unknown status code: ", i5);
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    str = "API_NOT_CONNECTED";
                    break;
                case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        eVar.l(str, "statusCode");
        eVar.l(this.f584e, "resolution");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.a0(parcel, 2, this.f583d);
        t0.a.Z(parcel, 3, this.f584e, i5);
        t0.a.Z(parcel, 4, this.f585f, i5);
        t0.a.h0(parcel, f02);
    }
}
