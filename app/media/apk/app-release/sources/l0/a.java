package l0;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import m2.h2;
import x4.x;
/* loaded from: classes.dex */
public final class a extends p0.a {
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1884d;

    /* renamed from: e  reason: collision with root package name */
    public final PendingIntent f1885e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1886f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f1883g = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new y.a(12);

    public a(int i5) {
        this(1, i5, null, null);
    }

    public static String a(int i5) {
        if (i5 != 99) {
            if (i5 != 1500) {
                switch (i5) {
                    case -1:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        return "SERVICE_INVALID";
                    case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i5) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case 16:
                                return "API_UNAVAILABLE";
                            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                return "SIGN_IN_FAILED";
                            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            default:
                                return "UNKNOWN_ERROR_CODE(" + i5 + ")";
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f1884d == aVar.f1884d && x.m(this.f1885e, aVar.f1885e) && x.m(this.f1886f, aVar.f1886f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1884d), this.f1885e, this.f1886f});
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(a(this.f1884d), "statusCode");
        eVar.l(this.f1885e, "resolution");
        eVar.l(this.f1886f, "message");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f1884d);
        t0.a.Z(parcel, 3, this.f1885e, i5);
        t0.a.a0(parcel, 4, this.f1886f);
        t0.a.h0(parcel, f02);
    }

    public a(int i5, int i6, PendingIntent pendingIntent, String str) {
        this.c = i5;
        this.f1884d = i6;
        this.f1885e = pendingIntent;
        this.f1886f = str;
    }

    public a(int i5, PendingIntent pendingIntent) {
        this(1, i5, pendingIntent, null);
    }
}
