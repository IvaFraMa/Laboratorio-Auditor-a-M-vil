package a4;

import java.util.Locale;
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f192a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f193b = new String[64];
    public static final String[] c = new String[256];

    static {
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String[] strArr = c;
            if (i6 >= strArr.length) {
                break;
            }
            strArr[i6] = String.format("%8s", Integer.toBinaryString(i6)).replace(' ', '0');
            i6++;
        }
        String[] strArr2 = f193b;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i7 = iArr[0];
        strArr2[i7 | 8] = a2.l.o(new StringBuilder(), strArr2[i7], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = iArr2[i8];
            int i10 = iArr[0];
            String[] strArr3 = f193b;
            int i11 = i10 | i9;
            strArr3[i11] = strArr3[i10] + '|' + strArr3[i9];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i10]);
            sb.append('|');
            strArr3[i11 | 8] = a2.l.o(sb, strArr3[i9], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f193b;
            if (i5 < strArr4.length) {
                if (strArr4[i5] == null) {
                    strArr4[i5] = c[i5];
                }
                i5++;
            } else {
                return;
            }
        }
    }

    public static String a(boolean z5, int i5, int i6, byte b6, byte b7) {
        String format;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (b6 < 10) {
            format = f192a[b6];
        } else {
            format = String.format("0x%02x", Byte.valueOf(b6));
        }
        if (b7 == 0) {
            str = "";
        } else {
            String[] strArr = c;
            if (b6 != 2 && b6 != 3) {
                if (b6 != 4 && b6 != 6) {
                    if (b6 != 7 && b6 != 8) {
                        if (b7 < 64) {
                            str2 = f193b[b7];
                        } else {
                            str2 = strArr[b7];
                        }
                        if (b6 == 5 && (b7 & 4) != 0) {
                            str3 = "HEADERS";
                            str4 = "PUSH_PROMISE";
                        } else if (b6 == 0 && (b7 & 32) != 0) {
                            str3 = "PRIORITY";
                            str4 = "COMPRESSED";
                        } else {
                            str = str2;
                        }
                        str = str2.replace(str3, str4);
                    }
                } else if (b7 == 1) {
                    str = "ACK";
                } else {
                    str = strArr[b7];
                }
            }
            str = strArr[b7];
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[5];
        if (z5) {
            str5 = "<<";
        } else {
            str5 = ">>";
        }
        objArr[0] = str5;
        objArr[1] = Integer.valueOf(i5);
        objArr[2] = Integer.valueOf(i6);
        objArr[3] = format;
        objArr[4] = str;
        return String.format(locale, "%s 0x%08x %5d %-13s %s", objArr);
    }
}
