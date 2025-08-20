package x3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class n2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3886a = Logger.getLogger(n2.class.getName());

    public static Object a(n2.a aVar) {
        boolean z5;
        boolean z6;
        String Q;
        String Q2;
        String str;
        char c;
        String Q3;
        double d6;
        m2.d0.n("unexpected end of JSON", aVar.q());
        int d7 = q.c0.d(aVar.S());
        boolean z7 = true;
        if (d7 != 0) {
            if (d7 != 2) {
                char[] cArr = aVar.f2113d;
                if (d7 != 5) {
                    if (d7 != 6) {
                        if (d7 != 7) {
                            if (d7 == 8) {
                                int i5 = aVar.f2118i;
                                if (i5 == 0) {
                                    i5 = aVar.b();
                                }
                                if (i5 == 7) {
                                    aVar.f2118i = 0;
                                    int[] iArr = aVar.p;
                                    int i6 = aVar.f2123n - 1;
                                    iArr[i6] = iArr[i6] + 1;
                                    return null;
                                }
                                throw new IllegalStateException("Expected null but was " + a2.l.C(aVar.S()) + aVar.O());
                            }
                            throw new IllegalStateException("Bad token: " + aVar.p());
                        }
                        int i7 = aVar.f2118i;
                        if (i7 == 0) {
                            i7 = aVar.b();
                        }
                        if (i7 == 5) {
                            aVar.f2118i = 0;
                            int[] iArr2 = aVar.p;
                            int i8 = aVar.f2123n - 1;
                            iArr2[i8] = iArr2[i8] + 1;
                        } else if (i7 == 6) {
                            aVar.f2118i = 0;
                            int[] iArr3 = aVar.p;
                            int i9 = aVar.f2123n - 1;
                            iArr3[i9] = iArr3[i9] + 1;
                            z7 = false;
                        } else {
                            throw new IllegalStateException("Expected a boolean but was " + a2.l.C(aVar.S()) + aVar.O());
                        }
                        return Boolean.valueOf(z7);
                    }
                    int i10 = aVar.f2118i;
                    if (i10 == 0) {
                        i10 = aVar.b();
                    }
                    if (i10 == 15) {
                        aVar.f2118i = 0;
                        int[] iArr4 = aVar.p;
                        int i11 = aVar.f2123n - 1;
                        iArr4[i11] = iArr4[i11] + 1;
                        d6 = aVar.f2119j;
                    } else {
                        if (i10 == 16) {
                            aVar.f2121l = new String(cArr, aVar.f2114e, aVar.f2120k);
                            aVar.f2114e += aVar.f2120k;
                        } else {
                            if (i10 != 8 && i10 != 9) {
                                if (i10 == 10) {
                                    Q3 = aVar.R();
                                } else if (i10 != 11) {
                                    throw new IllegalStateException("Expected a double but was " + a2.l.C(aVar.S()) + aVar.O());
                                }
                            } else {
                                if (i10 == 8) {
                                    c = '\'';
                                } else {
                                    c = '\"';
                                }
                                Q3 = aVar.Q(c);
                            }
                            aVar.f2121l = Q3;
                        }
                        aVar.f2118i = 11;
                        double parseDouble = Double.parseDouble(aVar.f2121l);
                        if (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble)) {
                            aVar.f2121l = null;
                            aVar.f2118i = 0;
                            int[] iArr5 = aVar.p;
                            int i12 = aVar.f2123n - 1;
                            iArr5[i12] = iArr5[i12] + 1;
                            d6 = parseDouble;
                        } else {
                            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + aVar.O());
                        }
                    }
                    return Double.valueOf(d6);
                }
                int i13 = aVar.f2118i;
                if (i13 == 0) {
                    i13 = aVar.b();
                }
                if (i13 == 10) {
                    str = aVar.R();
                } else if (i13 == 8) {
                    str = aVar.Q('\'');
                } else if (i13 == 9) {
                    str = aVar.Q('\"');
                } else if (i13 == 11) {
                    str = aVar.f2121l;
                    aVar.f2121l = null;
                } else if (i13 == 15) {
                    str = Long.toString(aVar.f2119j);
                } else if (i13 == 16) {
                    str = new String(cArr, aVar.f2114e, aVar.f2120k);
                    aVar.f2114e += aVar.f2120k;
                } else {
                    throw new IllegalStateException("Expected a string but was " + a2.l.C(aVar.S()) + aVar.O());
                }
                aVar.f2118i = 0;
                int[] iArr6 = aVar.p;
                int i14 = aVar.f2123n - 1;
                iArr6[i14] = iArr6[i14] + 1;
                return str;
            }
            int i15 = aVar.f2118i;
            if (i15 == 0) {
                i15 = aVar.b();
            }
            if (i15 == 1) {
                aVar.T(3);
                aVar.f2118i = 0;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (aVar.q()) {
                    int i16 = aVar.f2118i;
                    if (i16 == 0) {
                        i16 = aVar.b();
                    }
                    if (i16 == 14) {
                        Q2 = aVar.R();
                    } else if (i16 == 12) {
                        Q2 = aVar.Q('\'');
                    } else if (i16 == 13) {
                        Q = aVar.Q('\"');
                        aVar.f2118i = 0;
                        aVar.f2124o[aVar.f2123n - 1] = Q;
                        linkedHashMap.put(Q, a(aVar));
                    } else {
                        throw new IllegalStateException("Expected a name but was " + a2.l.C(aVar.S()) + aVar.O());
                    }
                    Q = Q2;
                    aVar.f2118i = 0;
                    aVar.f2124o[aVar.f2123n - 1] = Q;
                    linkedHashMap.put(Q, a(aVar));
                }
                if (aVar.S() == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                m2.d0.n("Bad token: " + aVar.p(), z6);
                int i17 = aVar.f2118i;
                if (i17 == 0) {
                    i17 = aVar.b();
                }
                if (i17 == 2) {
                    int i18 = aVar.f2123n;
                    int i19 = i18 - 1;
                    aVar.f2123n = i19;
                    aVar.f2124o[i19] = null;
                    int[] iArr7 = aVar.p;
                    int i20 = i18 - 2;
                    iArr7[i20] = iArr7[i20] + 1;
                    aVar.f2118i = 0;
                    return Collections.unmodifiableMap(linkedHashMap);
                }
                throw new IllegalStateException("Expected END_OBJECT but was " + a2.l.C(aVar.S()) + aVar.O());
            }
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + a2.l.C(aVar.S()) + aVar.O());
        }
        int i21 = aVar.f2118i;
        if (i21 == 0) {
            i21 = aVar.b();
        }
        if (i21 == 3) {
            aVar.T(1);
            aVar.p[aVar.f2123n - 1] = 0;
            aVar.f2118i = 0;
            ArrayList arrayList = new ArrayList();
            while (aVar.q()) {
                arrayList.add(a(aVar));
            }
            if (aVar.S() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            m2.d0.n("Bad token: " + aVar.p(), z5);
            int i22 = aVar.f2118i;
            if (i22 == 0) {
                i22 = aVar.b();
            }
            if (i22 == 4) {
                int i23 = aVar.f2123n;
                aVar.f2123n = i23 - 1;
                int[] iArr8 = aVar.p;
                int i24 = i23 - 2;
                iArr8[i24] = iArr8[i24] + 1;
                aVar.f2118i = 0;
                return Collections.unmodifiableList(arrayList);
            }
            throw new IllegalStateException("Expected END_ARRAY but was " + a2.l.C(aVar.S()) + aVar.O());
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + a2.l.C(aVar.S()) + aVar.O());
    }
}
