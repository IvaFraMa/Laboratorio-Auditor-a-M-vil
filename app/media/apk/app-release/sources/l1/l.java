package l1;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import x4.x;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final String f1935a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1936b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1937d;

    /* renamed from: e  reason: collision with root package name */
    public final String f1938e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1939f;

    /* renamed from: g  reason: collision with root package name */
    public final String f1940g;

    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        boolean z5;
        int i5 = s0.a.f2635a;
        if (str != null && !str.trim().isEmpty()) {
            z5 = false;
        } else {
            z5 = true;
        }
        t0.a.l("ApplicationId must be set.", true ^ z5);
        this.f1936b = str;
        this.f1935a = str2;
        this.c = str3;
        this.f1937d = str4;
        this.f1938e = str5;
        this.f1939f = str6;
        this.f1940g = str7;
    }

    public static l a(Context context) {
        f.e eVar = new f.e(context);
        String B = eVar.B("google_app_id");
        if (TextUtils.isEmpty(B)) {
            return null;
        }
        return new l(B, eVar.B("google_api_key"), eVar.B("firebase_database_url"), eVar.B("ga_trackingId"), eVar.B("gcm_defaultSenderId"), eVar.B("google_storage_bucket"), eVar.B("project_id"));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            return x.m(this.f1936b, lVar.f1936b) && x.m(this.f1935a, lVar.f1935a) && x.m(this.c, lVar.c) && x.m(this.f1937d, lVar.f1937d) && x.m(this.f1938e, lVar.f1938e) && x.m(this.f1939f, lVar.f1939f) && x.m(this.f1940g, lVar.f1940g);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1936b, this.f1935a, this.c, this.f1937d, this.f1938e, this.f1939f, this.f1940g});
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(this.f1936b, "applicationId");
        eVar.l(this.f1935a, "apiKey");
        eVar.l(this.c, "databaseUrl");
        eVar.l(this.f1938e, "gcmSenderId");
        eVar.l(this.f1939f, "storageBucket");
        eVar.l(this.f1940g, "projectId");
        return eVar.toString();
    }
}
