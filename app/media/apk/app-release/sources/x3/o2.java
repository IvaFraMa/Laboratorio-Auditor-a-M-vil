package x3;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class o2 {

    /* renamed from: a  reason: collision with root package name */
    public static final long f3937a = TimeUnit.SECONDS.toNanos(1);

    public static void a(List list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!(list.get(i5) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i5), Integer.valueOf(i5), list));
            }
        }
    }

    public static Boolean b(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
        }
        return null;
    }

    public static List c(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                return (List) obj;
            }
            throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
        }
        return null;
    }

    public static List d(String str, Map map) {
        List c = c(str, map);
        if (c == null) {
            return null;
        }
        for (int i5 = 0; i5 < c.size(); i5++) {
            if (!(c.get(i5) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", c.get(i5), Integer.valueOf(i5), c));
            }
        }
        return c;
    }

    public static Double e(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Double) {
                return (Double) obj;
            }
            if (obj instanceof String) {
                try {
                    return Double.valueOf(Double.parseDouble((String) obj));
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
                }
            }
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        return null;
    }

    public static Integer f(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (!(obj instanceof Double)) {
                if (obj instanceof String) {
                    try {
                        return Integer.valueOf(Integer.parseInt((String) obj));
                    } catch (NumberFormatException unused) {
                        throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
                    }
                }
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            Double d6 = (Double) obj;
            int intValue = d6.intValue();
            if (intValue == d6.doubleValue()) {
                return Integer.valueOf(intValue);
            }
            throw new ClassCastException("Number expected to be integer: " + d6);
        }
        return null;
    }

    public static Map g(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Map) {
                return (Map) obj;
            }
            throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
        }
        return null;
    }

    public static String h(String str, Map map) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
            throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
        }
        return null;
    }

    public static Long i(String str, Map map) {
        String h5 = h(str, map);
        if (h5 == null) {
            return null;
        }
        try {
            return Long.valueOf(k(h5));
        } catch (ParseException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static long j(long j5, int i5) {
        long j6;
        boolean z5;
        boolean z6;
        int i6;
        int i7;
        boolean z7;
        long j7 = i5;
        long j8 = f3937a;
        boolean z8 = true;
        if (j7 > (-j8) && j7 < j8) {
            j6 = j5;
            i6 = i5;
        } else {
            long j9 = j7 / j8;
            j6 = j5 + j9;
            if ((j5 ^ j9) < 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((j5 ^ j6) >= 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5 | z6) {
                i6 = (int) (j7 % j8);
            } else {
                throw new ArithmeticException("overflow: checkedAdd(" + j5 + ", " + j9 + ")");
            }
        }
        if (j6 > 0 && i6 < 0) {
            i6 = (int) (i6 + j8);
            j6--;
        }
        if (j6 < 0 && i6 > 0) {
            i6 = (int) (i6 - j8);
            j6++;
        }
        if (j6 >= -315576000000L && j6 <= 315576000000L) {
            long j10 = i6;
            if (j10 >= -999999999 && j10 < j8 && ((j6 >= 0 && i6 >= 0) || (i7 <= 0 && i6 <= 0))) {
                long nanos = TimeUnit.SECONDS.toNanos(j6);
                long j11 = i6;
                long j12 = nanos + j11;
                if ((j11 ^ nanos) < 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((nanos ^ j12) < 0) {
                    z8 = false;
                }
                if (!(z7 | z8)) {
                    return ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
                }
                return j12;
            }
        }
        throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j6), Integer.valueOf(i6)));
    }

    public static long k(String str) {
        boolean z5;
        String str2;
        int i5;
        if (!str.isEmpty() && str.charAt(str.length() - 1) == 's') {
            if (str.charAt(0) == '-') {
                str = str.substring(1);
                z5 = true;
            } else {
                z5 = false;
            }
            String substring = str.substring(0, str.length() - 1);
            int indexOf = substring.indexOf(46);
            if (indexOf != -1) {
                str2 = substring.substring(indexOf + 1);
                substring = substring.substring(0, indexOf);
            } else {
                str2 = "";
            }
            long parseLong = Long.parseLong(substring);
            if (str2.isEmpty()) {
                i5 = 0;
            } else {
                i5 = 0;
                for (int i6 = 0; i6 < 9; i6++) {
                    i5 *= 10;
                    if (i6 < str2.length()) {
                        if (str2.charAt(i6) >= '0' && str2.charAt(i6) <= '9') {
                            i5 = (str2.charAt(i6) - '0') + i5;
                        } else {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                    }
                }
            }
            if (parseLong >= 0) {
                if (z5) {
                    parseLong = -parseLong;
                    i5 = -i5;
                }
                try {
                    return j(parseLong, i5);
                } catch (IllegalArgumentException unused) {
                    throw new ParseException("Duration value is out of range.", 0);
                }
            }
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        throw new ParseException("Invalid duration string: ".concat(str), 0);
    }
}
