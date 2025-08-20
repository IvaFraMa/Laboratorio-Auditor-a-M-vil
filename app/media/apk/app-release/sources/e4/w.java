package e4;

import java.util.List;
import java.util.Map;
import m2.d0;
import v3.g0;
import v3.o1;
import v3.w0;
import v3.y0;
import v3.y1;
import v3.z0;
import x3.o2;
import x3.z5;
/* loaded from: classes.dex */
public final class w extends y0 {
    public static o1 J(Map map) {
        Long l5;
        Long l6;
        Long l7;
        Integer num;
        f.a aVar;
        f.a aVar2;
        List list;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Integer num2;
        Integer num3;
        boolean z9;
        boolean z10;
        boolean z11;
        Long i5 = o2.i("interval", map);
        Long i6 = o2.i("baseEjectionTime", map);
        Long i7 = o2.i("maxEjectionTime", map);
        Integer f6 = o2.f("maxEjectionPercentage", map);
        if (i5 != null) {
            l5 = i5;
        } else {
            l5 = 10000000000L;
        }
        if (i6 != null) {
            l6 = i6;
        } else {
            l6 = 30000000000L;
        }
        if (i7 != null) {
            l7 = i7;
        } else {
            l7 = 300000000000L;
        }
        if (f6 != null) {
            num = f6;
        } else {
            num = 10;
        }
        Map g5 = o2.g("successRateEjection", map);
        if (g5 != null) {
            Integer num4 = 1900;
            Integer num5 = 100;
            Integer f7 = o2.f("stdevFactor", g5);
            Integer f8 = o2.f("enforcementPercentage", g5);
            Integer f9 = o2.f("minimumHosts", g5);
            Integer f10 = o2.f("requestVolume", g5);
            if (f7 != null) {
                num4 = f7;
            }
            if (f8 != null) {
                if (f8.intValue() >= 0 && f8.intValue() <= 100) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                d0.e(z11);
                num2 = f8;
            } else {
                num2 = num5;
            }
            if (f9 != null) {
                if (f9.intValue() >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                d0.e(z10);
                num3 = f9;
            } else {
                num3 = 5;
            }
            if (f10 != null) {
                if (f10.intValue() >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                d0.e(z9);
                num5 = f10;
            }
            aVar = new f.a(num4, num2, num3, num5);
        } else {
            aVar = null;
        }
        Map g6 = o2.g("failurePercentageEjection", map);
        if (g6 != null) {
            Integer num6 = 85;
            Integer num7 = 100;
            Integer num8 = 5;
            Integer num9 = 50;
            Integer f11 = o2.f("threshold", g6);
            Integer f12 = o2.f("enforcementPercentage", g6);
            Integer f13 = o2.f("minimumHosts", g6);
            Integer f14 = o2.f("requestVolume", g6);
            if (f11 != null) {
                if (f11.intValue() >= 0 && f11.intValue() <= 100) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                d0.e(z8);
                num6 = f11;
            }
            if (f12 != null) {
                if (f12.intValue() >= 0 && f12.intValue() <= 100) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                d0.e(z7);
                num7 = f12;
            }
            if (f13 != null) {
                if (f13.intValue() >= 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                d0.e(z6);
                num8 = f13;
            }
            if (f14 != null) {
                if (f14.intValue() >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                d0.e(z5);
                num9 = f14;
            }
            aVar2 = new f.a(num6, num7, num8, num9);
        } else {
            aVar2 = null;
        }
        List c = o2.c("childPolicy", map);
        if (c == null) {
            list = null;
        } else {
            o2.a(c);
            list = c;
        }
        List x5 = x3.n.x(list);
        if (x5 != null && !x5.isEmpty()) {
            o1 v5 = x3.n.v(x5, z0.b());
            if (v5.f3243a != null) {
                return v5;
            }
            z5 z5Var = (z5) v5.f3244b;
            if (z5Var != null) {
                if (z5Var != null) {
                    return new o1(new o(l5, l6, l7, num, aVar, aVar2, z5Var));
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
        return new o1(y1.f3323m.g("No child policy in outlier_detection_experimental LB policy: " + map));
    }

    @Override // v3.y0
    public String F() {
        return "outlier_detection_experimental";
    }

    @Override // v3.y0
    public int G() {
        return 5;
    }

    @Override // v3.y0
    public boolean H() {
        return true;
    }

    @Override // v3.y0
    public o1 I(Map map) {
        try {
            return J(map);
        } catch (RuntimeException e6) {
            y1 f6 = y1.f3324n.f(e6);
            return new o1(f6.g("Failed parsing configuration for " + F()));
        }
    }

    @Override // m2.d0
    public final w0 v(g0 g0Var) {
        return new v(g0Var);
    }
}
