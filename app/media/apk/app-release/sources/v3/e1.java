package v3;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class e1 extends g1 {

    /* renamed from: e  reason: collision with root package name */
    public final f1 f3186e;

    public e1(String str, a.a aVar) {
        super(str, false, aVar);
        m2.d0.g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        m2.d0.j(aVar, "marshaller");
        this.f3186e = aVar;
    }

    @Override // v3.g1
    public final Object a(byte[] bArr) {
        boolean z5;
        boolean z6;
        TimeUnit timeUnit;
        Long valueOf;
        String str = new String(bArr, g1.c.f1340a);
        switch (((a.a) this.f3186e).f0a) {
            case 0:
                return str;
            default:
                if (str.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m2.d0.d("empty timeout", z5);
                if (str.length() <= 9) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                m2.d0.d("bad timeout format", z6);
                long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
                char charAt = str.charAt(str.length() - 1);
                if (charAt != 'H') {
                    if (charAt != 'M') {
                        if (charAt != 'S') {
                            if (charAt != 'u') {
                                if (charAt != 'm') {
                                    if (charAt == 'n') {
                                        valueOf = Long.valueOf(parseLong);
                                        return valueOf;
                                    }
                                    throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(charAt)));
                                }
                                timeUnit = TimeUnit.MILLISECONDS;
                            } else {
                                timeUnit = TimeUnit.MICROSECONDS;
                            }
                        } else {
                            timeUnit = TimeUnit.SECONDS;
                        }
                    } else {
                        timeUnit = TimeUnit.MINUTES;
                    }
                } else {
                    timeUnit = TimeUnit.HOURS;
                }
                valueOf = Long.valueOf(timeUnit.toNanos(parseLong));
                return valueOf;
        }
    }

    @Override // v3.g1
    public final byte[] b(Serializable serializable) {
        String str;
        StringBuilder sb;
        String str2;
        switch (((a.a) this.f3186e).f0a) {
            case 0:
                str = (String) serializable;
                break;
            default:
                Long l5 = (Long) serializable;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (l5.longValue() >= 0) {
                    if (l5.longValue() < 100000000) {
                        str = l5 + "n";
                        break;
                    } else {
                        if (l5.longValue() < 100000000000L) {
                            sb = new StringBuilder();
                            sb.append(timeUnit.toMicros(l5.longValue()));
                            str2 = "u";
                        } else if (l5.longValue() < 100000000000000L) {
                            sb = new StringBuilder();
                            sb.append(timeUnit.toMillis(l5.longValue()));
                            str2 = "m";
                        } else if (l5.longValue() < 100000000000000000L) {
                            sb = new StringBuilder();
                            sb.append(timeUnit.toSeconds(l5.longValue()));
                            str2 = "S";
                        } else if (l5.longValue() < 6000000000000000000L) {
                            sb = new StringBuilder();
                            sb.append(timeUnit.toMinutes(l5.longValue()));
                            str2 = "M";
                        } else {
                            sb = new StringBuilder();
                            sb.append(timeUnit.toHours(l5.longValue()));
                            str2 = "H";
                        }
                        sb.append(str2);
                        str = sb.toString();
                        break;
                    }
                } else {
                    throw new IllegalArgumentException("Timeout too small");
                }
        }
        m2.d0.j(str, "null marshaller.toAsciiString()");
        return str.getBytes(g1.c.f1340a);
    }
}
