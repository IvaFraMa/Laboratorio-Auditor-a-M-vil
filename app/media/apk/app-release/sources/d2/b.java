package d2;

import java.net.ProtocolException;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f866a;

    /* renamed from: b  reason: collision with root package name */
    public int f867b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f868d;

    public b() {
        this.f866a = 3;
        this.f867b = -1;
    }

    public static b a(String str) {
        int i5;
        String str2;
        boolean startsWith = str.startsWith("HTTP/1.");
        z3.l lVar = z3.l.f4641d;
        if (startsWith) {
            i5 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                lVar = z3.l.f4642e;
            }
        } else if (!str.startsWith("ICY ")) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        } else {
            i5 = 4;
        }
        int i6 = i5 + 3;
        if (str.length() >= i6) {
            try {
                int parseInt = Integer.parseInt(str.substring(i5, i6));
                if (str.length() <= i6) {
                    str2 = "";
                } else if (str.charAt(i6) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                } else {
                    str2 = str.substring(i5 + 4);
                }
                return new b(lVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        }
        throw new ProtocolException("Unexpected status line: ".concat(str));
    }

    public final String toString() {
        String str;
        switch (this.f866a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                if (((z3.l) this.c) == z3.l.f4641d) {
                    str = "HTTP/1.0";
                } else {
                    str = "HTTP/1.1";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(this.f867b);
                if (((String) this.f868d) != null) {
                    sb.append(' ');
                    sb.append((String) this.f868d);
                }
                return sb.toString();
            case 3:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) this.c);
                sb2.append("://");
                int i5 = -1;
                if (((String) this.f868d).indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append((String) this.f868d);
                    sb2.append(']');
                } else {
                    sb2.append((String) this.f868d);
                }
                int i6 = this.f867b;
                if (i6 == -1) {
                    String str2 = (String) this.c;
                    if (str2.equals("http")) {
                        i6 = 80;
                    } else if (str2.equals("https")) {
                        i6 = 443;
                    } else {
                        i6 = -1;
                    }
                }
                String str3 = (String) this.c;
                if (str3.equals("http")) {
                    i5 = 80;
                } else if (str3.equals("https")) {
                    i5 = 443;
                }
                if (i6 != i5) {
                    sb2.append(':');
                    sb2.append(i6);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public b(c cVar, f4.c cVar2) {
        this.f866a = 0;
        this.f868d = cVar;
        this.f867b = 0;
        this.c = cVar2;
    }

    public b(z3.l lVar, int i5, String str) {
        this.f866a = 2;
        this.c = lVar;
        this.f867b = i5;
        this.f868d = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
        this.f866a = 1;
    }

    public b(int[] iArr, float[] fArr, int i5) {
        this.f866a = 1;
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("colors and startPoints should be same length");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No colors have been defined");
        }
        for (int i6 = 1; i6 < fArr.length; i6++) {
            if (fArr[i6] <= fArr[i6 - 1]) {
                throw new IllegalArgumentException("startPoints should be in increasing order");
            }
        }
        this.f867b = i5;
        int[] iArr2 = new int[iArr.length];
        this.c = iArr2;
        this.f868d = new float[fArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        System.arraycopy(fArr, 0, (float[]) this.f868d, 0, fArr.length);
    }
}
