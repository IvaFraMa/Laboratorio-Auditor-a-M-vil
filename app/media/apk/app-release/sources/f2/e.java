package f2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f1259a;

    public e(Context context, String str) {
        this.f1259a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public final synchronized void a() {
        try {
            long j5 = this.f1259a.getLong("fire-count", 0L);
            String str = "";
            String str2 = null;
            for (Map.Entry<String, ?> entry : this.f1259a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str3 : (Set) entry.getValue()) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = entry.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f1259a.getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            this.f1259a.edit().putStringSet(str, hashSet).putLong("fire-count", j5 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String b(long j5) {
        Instant instant;
        ZoneOffset zoneOffset;
        OffsetDateTime atOffset;
        LocalDateTime localDateTime;
        DateTimeFormatter dateTimeFormatter;
        String format;
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j5));
        }
        instant = new Date(j5).toInstant();
        zoneOffset = ZoneOffset.UTC;
        atOffset = instant.atOffset(zoneOffset);
        localDateTime = atOffset.toLocalDateTime();
        dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
        format = localDateTime.format(dateTimeFormatter);
        return format;
    }

    public final synchronized String c(String str) {
        for (Map.Entry<String, ?> entry : this.f1259a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        return entry.getKey();
                    }
                }
                continue;
            }
        }
        return null;
    }

    public final synchronized boolean d(long j5, long j6) {
        return b(j5).equals(b(j6));
    }

    public final synchronized void e() {
        String b6 = b(System.currentTimeMillis());
        this.f1259a.edit().putString("last-used-date", b6).commit();
        f(b6);
    }

    public final synchronized void f(String str) {
        try {
            String c = c(str);
            if (c == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f1259a.getStringSet(c, new HashSet()));
            hashSet.remove(str);
            (hashSet.isEmpty() ? this.f1259a.edit().remove(c) : this.f1259a.edit().putStringSet(c, hashSet)).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g(long j5) {
        return h(j5);
    }

    public final synchronized boolean h(long j5) {
        if (this.f1259a.contains("fire-global")) {
            if (d(this.f1259a.getLong("fire-global", -1L), j5)) {
                return false;
            }
            this.f1259a.edit().putLong("fire-global", j5).commit();
            return true;
        }
        this.f1259a.edit().putLong("fire-global", j5).commit();
        return true;
    }

    public final synchronized void i(long j5, String str) {
        String b6 = b(j5);
        if (this.f1259a.getString("last-used-date", "").equals(b6)) {
            String c = c(b6);
            if (c == null) {
                return;
            }
            if (c.equals(str)) {
                return;
            }
            j(str, b6);
            return;
        }
        long j6 = this.f1259a.getLong("fire-count", 0L);
        if (j6 + 1 == 30) {
            a();
            j6 = this.f1259a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f1259a.getStringSet(str, new HashSet()));
        hashSet.add(b6);
        this.f1259a.edit().putStringSet(str, hashSet).putLong("fire-count", j6 + 1).putString("last-used-date", b6).commit();
    }

    public final synchronized void j(String str, String str2) {
        f(str2);
        HashSet hashSet = new HashSet(this.f1259a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f1259a.edit().putStringSet(str, hashSet).commit();
    }
}
