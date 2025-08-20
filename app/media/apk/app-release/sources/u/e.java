package u;

import android.content.pm.PackageInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import o3.e0;
import q.c0;
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final a.a f2974a = new a.a(12);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f2975b = {112, 114, 111, 0};
    public static final byte[] c = {112, 114, 109, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f2976d = {48, 49, 53, 0};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f2977e = {48, 49, 48, 0};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f2978f = {48, 48, 57, 0};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f2979g = {48, 48, 53, 0};

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f2980h = {48, 48, 49, 0};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f2981i = {48, 48, 49, 0};

    /* renamed from: j  reason: collision with root package name */
    public static final byte[] f2982j = {48, 48, 50, 0};

    public static byte[] a(c[] cVarArr, byte[] bArr) {
        int i5 = 0;
        int i6 = 0;
        for (c cVar : cVarArr) {
            i6 += ((((cVar.f2971g * 2) + 7) & (-8)) / 8) + (cVar.f2969e * 2) + b(cVar.f2966a, cVar.f2967b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + cVar.f2970f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i6);
        if (Arrays.equals(bArr, f2978f)) {
            int length = cVarArr.length;
            while (i5 < length) {
                c cVar2 = cVarArr[i5];
                m(byteArrayOutputStream, cVar2, b(cVar2.f2966a, cVar2.f2967b, bArr));
                o(byteArrayOutputStream, cVar2);
                l(byteArrayOutputStream, cVar2);
                n(byteArrayOutputStream, cVar2);
                i5++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                m(byteArrayOutputStream, cVar3, b(cVar3.f2966a, cVar3.f2967b, bArr));
            }
            int length2 = cVarArr.length;
            while (i5 < length2) {
                c cVar4 = cVarArr[i5];
                o(byteArrayOutputStream, cVar4);
                l(byteArrayOutputStream, cVar4);
                n(byteArrayOutputStream, cVar4);
                i5++;
            }
        }
        if (byteArrayOutputStream.size() == i6) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i6);
    }

    public static String b(String str, String str2, byte[] bArr) {
        Object obj;
        byte[] bArr2 = f2980h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f2979g;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
            return str2;
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (!str2.contains("!") && !str2.contains(":")) {
                if (str2.endsWith(".apk")) {
                    return str2;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                    str3 = ":";
                }
                return a2.l.o(sb, str3, str2);
            } else if ("!".equals(obj)) {
                return str2.replace(":", "!");
            } else {
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
                return str2;
            }
        }
    }

    public static int c(int i5, int i6, int i7) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 4) {
                    return i6 + i7;
                }
                throw new IllegalStateException(c0.c("Unexpected flag: ", i5));
            }
            return i6;
        }
        throw new IllegalStateException("HOT methods are not stored in the bitmap");
    }

    public static void d(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
        } catch (IOException unused) {
        }
    }

    public static int[] e(ByteArrayInputStream byteArrayInputStream, int i5) {
        int[] iArr = new int[i5];
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += (int) t0.a.M(byteArrayInputStream, 2);
            iArr[i7] = i6;
        }
        return iArr;
    }

    public static c[] f(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) {
        byte[] bArr3 = f2981i;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(f2976d, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int M = (int) t0.a.M(fileInputStream, 1);
                    byte[] L = t0.a.L(fileInputStream, (int) t0.a.M(fileInputStream, 4), (int) t0.a.M(fileInputStream, 4));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(L);
                        try {
                            c[] g5 = g(byteArrayInputStream, M, cVarArr);
                            byteArrayInputStream.close();
                            return g5;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        } else if (Arrays.equals(bArr, f2982j)) {
            int M2 = (int) t0.a.M(fileInputStream, 2);
            byte[] L2 = t0.a.L(fileInputStream, (int) t0.a.M(fileInputStream, 4), (int) t0.a.M(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(L2);
                try {
                    c[] h5 = h(byteArrayInputStream2, bArr2, M2, cVarArr);
                    byteArrayInputStream2.close();
                    return h5;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
    }

    public static c[] g(ByteArrayInputStream byteArrayInputStream, int i5, c[] cVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i5 == cVarArr.length) {
            String[] strArr = new String[i5];
            int[] iArr = new int[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                int M = (int) t0.a.M(byteArrayInputStream, 2);
                iArr[i6] = (int) t0.a.M(byteArrayInputStream, 2);
                strArr[i6] = new String(t0.a.K(byteArrayInputStream, M), StandardCharsets.UTF_8);
            }
            for (int i7 = 0; i7 < i5; i7++) {
                c cVar = cVarArr[i7];
                if (cVar.f2967b.equals(strArr[i7])) {
                    int i8 = iArr[i7];
                    cVar.f2969e = i8;
                    cVar.f2972h = e(byteArrayInputStream, i8);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] h(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i5, c[] cVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i5 == cVarArr.length) {
            for (int i6 = 0; i6 < i5; i6++) {
                t0.a.M(byteArrayInputStream, 2);
                String str2 = new String(t0.a.K(byteArrayInputStream, (int) t0.a.M(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long M = t0.a.M(byteArrayInputStream, 4);
                int M2 = (int) t0.a.M(byteArrayInputStream, 2);
                c cVar = null;
                if (cVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= cVarArr.length) {
                            break;
                        } else if (cVarArr[i7].f2967b.equals(str)) {
                            cVar = cVarArr[i7];
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
                if (cVar != null) {
                    cVar.f2968d = M;
                    int[] e6 = e(byteArrayInputStream, M2);
                    if (Arrays.equals(bArr, f2980h)) {
                        cVar.f2969e = M2;
                        cVar.f2972h = e6;
                    }
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return cVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static c[] i(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f2977e)) {
            int M = (int) t0.a.M(fileInputStream, 1);
            byte[] L = t0.a.L(fileInputStream, (int) t0.a.M(fileInputStream, 4), (int) t0.a.M(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(L);
                try {
                    c[] j5 = j(byteArrayInputStream, str, M);
                    byteArrayInputStream.close();
                    return j5;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    public static c[] j(ByteArrayInputStream byteArrayInputStream, String str, int i5) {
        TreeMap treeMap;
        int i6;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            int M = (int) t0.a.M(byteArrayInputStream, 2);
            cVarArr[i7] = new c(str, new String(t0.a.K(byteArrayInputStream, (int) t0.a.M(byteArrayInputStream, 2)), StandardCharsets.UTF_8), t0.a.M(byteArrayInputStream, 4), M, (int) t0.a.M(byteArrayInputStream, 4), (int) t0.a.M(byteArrayInputStream, 4), new int[M], new TreeMap());
        }
        for (int i8 = 0; i8 < i5; i8++) {
            c cVar = cVarArr[i8];
            int available = byteArrayInputStream.available() - cVar.f2970f;
            int i9 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = cVar.f2973i;
                if (available2 <= available) {
                    break;
                }
                i9 += (int) t0.a.M(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i9), 1);
                for (int M2 = (int) t0.a.M(byteArrayInputStream, 2); M2 > 0; M2--) {
                    t0.a.M(byteArrayInputStream, 2);
                    int M3 = (int) t0.a.M(byteArrayInputStream, 1);
                    if (M3 != 6 && M3 != 7) {
                        while (M3 > 0) {
                            t0.a.M(byteArrayInputStream, 1);
                            for (int M4 = (int) t0.a.M(byteArrayInputStream, 1); M4 > 0; M4--) {
                                t0.a.M(byteArrayInputStream, 2);
                            }
                            M3--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                cVar.f2972h = e(byteArrayInputStream, cVar.f2969e);
                int i10 = cVar.f2971g;
                BitSet valueOf = BitSet.valueOf(t0.a.K(byteArrayInputStream, (((i10 * 2) + 7) & (-8)) / 8));
                for (int i11 = 0; i11 < i10; i11++) {
                    if (valueOf.get(c(2, i11, i10))) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    if (valueOf.get(c(4, i11, i10))) {
                        i6 |= 4;
                    }
                    if (i6 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i11));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i11), Integer.valueOf(i6 | num.intValue()));
                    }
                }
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return cVarArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean k(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, c[] cVarArr) {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f2976d;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                t0.a.e0(byteArrayOutputStream2, cVarArr.length);
                int i5 = 2;
                int i6 = 2;
                for (c cVar : cVarArr) {
                    t0.a.d0(byteArrayOutputStream2, cVar.c, 4);
                    t0.a.d0(byteArrayOutputStream2, cVar.f2968d, 4);
                    t0.a.d0(byteArrayOutputStream2, cVar.f2971g, 4);
                    String b6 = b(cVar.f2966a, cVar.f2967b, bArr2);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = b6.getBytes(charset).length;
                    t0.a.e0(byteArrayOutputStream2, length2);
                    i6 = i6 + 14 + length2;
                    byteArrayOutputStream2.write(b6.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i6 == byteArray.length) {
                    m mVar = new m(1, byteArray, false);
                    byteArrayOutputStream2.close();
                    arrayList2.add(mVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i7 = 0;
                    for (int i8 = 0; i8 < cVarArr.length; i8++) {
                        try {
                            c cVar2 = cVarArr[i8];
                            t0.a.e0(byteArrayOutputStream3, i8);
                            t0.a.e0(byteArrayOutputStream3, cVar2.f2969e);
                            i7 = i7 + 4 + (cVar2.f2969e * 2);
                            l(byteArrayOutputStream3, cVar2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i7 == byteArray2.length) {
                        m mVar2 = new m(3, byteArray2, true);
                        byteArrayOutputStream3.close();
                        arrayList2.add(mVar2);
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < cVarArr.length) {
                            try {
                                c cVar3 = cVarArr[i9];
                                int i11 = 0;
                                for (Map.Entry entry : cVar3.f2973i.entrySet()) {
                                    i11 |= ((Integer) entry.getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                n(byteArrayOutputStream4, cVar3);
                                byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                                o(byteArrayOutputStream5, cVar3);
                                byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                                byteArrayOutputStream5.close();
                                t0.a.e0(byteArrayOutputStream3, i9);
                                int length3 = byteArray3.length + i5 + byteArray4.length;
                                int i12 = i10 + 6;
                                ArrayList arrayList4 = arrayList3;
                                t0.a.d0(byteArrayOutputStream3, length3, 4);
                                t0.a.e0(byteArrayOutputStream3, i11);
                                byteArrayOutputStream3.write(byteArray3);
                                byteArrayOutputStream3.write(byteArray4);
                                i10 = i12 + length3;
                                i9++;
                                arrayList3 = arrayList4;
                                i5 = 2;
                            } finally {
                                try {
                                    byteArrayOutputStream3.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i10 == byteArray5.length) {
                            m mVar3 = new m(4, byteArray5, true);
                            byteArrayOutputStream3.close();
                            arrayList2.add(mVar3);
                            long j5 = 4;
                            long size = j5 + j5 + 4 + (arrayList2.size() * 16);
                            t0.a.d0(byteArrayOutputStream, arrayList2.size(), 4);
                            int i13 = 0;
                            while (i13 < arrayList2.size()) {
                                m mVar4 = (m) arrayList2.get(i13);
                                t0.a.d0(byteArrayOutputStream, e0.b(mVar4.f2990a), 4);
                                t0.a.d0(byteArrayOutputStream, size, 4);
                                boolean z5 = mVar4.c;
                                byte[] bArr3 = mVar4.f2991b;
                                if (z5) {
                                    byte[] n5 = t0.a.n(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(n5);
                                    t0.a.d0(byteArrayOutputStream, n5.length, 4);
                                    t0.a.d0(byteArrayOutputStream, bArr3.length, 4);
                                    length = n5.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    t0.a.d0(byteArrayOutputStream, bArr3.length, 4);
                                    t0.a.d0(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i13++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i14 = 0; i14 < arrayList6.size(); i14++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i14));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        byte[] bArr4 = f2977e;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] a6 = a(cVarArr, bArr4);
            t0.a.d0(byteArrayOutputStream, cVarArr.length, 1);
            t0.a.d0(byteArrayOutputStream, a6.length, 4);
            byte[] n6 = t0.a.n(a6);
            t0.a.d0(byteArrayOutputStream, n6.length, 4);
            byteArrayOutputStream.write(n6);
            return true;
        }
        byte[] bArr5 = f2979g;
        if (Arrays.equals(bArr, bArr5)) {
            t0.a.d0(byteArrayOutputStream, cVarArr.length, 1);
            for (c cVar4 : cVarArr) {
                String b7 = b(cVar4.f2966a, cVar4.f2967b, bArr5);
                Charset charset2 = StandardCharsets.UTF_8;
                t0.a.e0(byteArrayOutputStream, b7.getBytes(charset2).length);
                t0.a.e0(byteArrayOutputStream, cVar4.f2972h.length);
                t0.a.d0(byteArrayOutputStream, cVar4.f2973i.size() * 4, 4);
                t0.a.d0(byteArrayOutputStream, cVar4.c, 4);
                byteArrayOutputStream.write(b7.getBytes(charset2));
                for (Integer num : cVar4.f2973i.keySet()) {
                    t0.a.e0(byteArrayOutputStream, num.intValue());
                    t0.a.e0(byteArrayOutputStream, 0);
                }
                for (int i15 : cVar4.f2972h) {
                    t0.a.e0(byteArrayOutputStream, i15);
                }
            }
            return true;
        }
        byte[] bArr6 = f2978f;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] a7 = a(cVarArr, bArr6);
            t0.a.d0(byteArrayOutputStream, cVarArr.length, 1);
            t0.a.d0(byteArrayOutputStream, a7.length, 4);
            byte[] n7 = t0.a.n(a7);
            t0.a.d0(byteArrayOutputStream, n7.length, 4);
            byteArrayOutputStream.write(n7);
            return true;
        }
        byte[] bArr7 = f2980h;
        if (Arrays.equals(bArr, bArr7)) {
            t0.a.e0(byteArrayOutputStream, cVarArr.length);
            for (c cVar5 : cVarArr) {
                String b8 = b(cVar5.f2966a, cVar5.f2967b, bArr7);
                Charset charset3 = StandardCharsets.UTF_8;
                t0.a.e0(byteArrayOutputStream, b8.getBytes(charset3).length);
                TreeMap treeMap = cVar5.f2973i;
                t0.a.e0(byteArrayOutputStream, treeMap.size());
                t0.a.e0(byteArrayOutputStream, cVar5.f2972h.length);
                t0.a.d0(byteArrayOutputStream, cVar5.c, 4);
                byteArrayOutputStream.write(b8.getBytes(charset3));
                for (Integer num2 : treeMap.keySet()) {
                    t0.a.e0(byteArrayOutputStream, num2.intValue());
                }
                for (int i16 : cVar5.f2972h) {
                    t0.a.e0(byteArrayOutputStream, i16);
                }
            }
            return true;
        }
        return false;
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        int i5 = 0;
        for (int i6 : cVar.f2972h) {
            Integer valueOf = Integer.valueOf(i6);
            t0.a.e0(byteArrayOutputStream, valueOf.intValue() - i5);
            i5 = valueOf.intValue();
        }
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, c cVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        t0.a.e0(byteArrayOutputStream, str.getBytes(charset).length);
        t0.a.e0(byteArrayOutputStream, cVar.f2969e);
        t0.a.d0(byteArrayOutputStream, cVar.f2970f, 4);
        t0.a.d0(byteArrayOutputStream, cVar.c, 4);
        t0.a.d0(byteArrayOutputStream, cVar.f2971g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        byte[] bArr = new byte[(((cVar.f2971g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : cVar.f2973i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i5 = intValue2 & 2;
            int i6 = cVar.f2971g;
            if (i5 != 0) {
                int c6 = c(2, intValue, i6);
                int i7 = c6 / 8;
                bArr[i7] = (byte) ((1 << (c6 % 8)) | bArr[i7]);
            }
            if ((intValue2 & 4) != 0) {
                int c7 = c(4, intValue, i6);
                int i8 = c7 / 8;
                bArr[i8] = (byte) ((1 << (c7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream, c cVar) {
        int i5 = 0;
        for (Map.Entry entry : cVar.f2973i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                t0.a.e0(byteArrayOutputStream, intValue - i5);
                t0.a.e0(byteArrayOutputStream, 0);
                i5 = intValue;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x01c4, code lost:
        if (r5 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
        if (r7.canWrite() == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void p(android.content.Context r19, d.a r20, u.d r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.e.p(android.content.Context, d.a, u.d, boolean):void");
    }
}
