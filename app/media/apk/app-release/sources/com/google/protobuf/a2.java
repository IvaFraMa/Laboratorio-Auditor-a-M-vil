package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public abstract class a2 {

    /* renamed from: a  reason: collision with root package name */
    public static final y1 f652a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final z1 f653b = new Object();

    public static int A(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        int J = J(bArr, i6, fVar);
        while (true) {
            k0Var.h(r.b(fVar.f672a));
            if (J >= i7) {
                break;
            }
            int J2 = J(bArr, J, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            J = J(bArr, J2, fVar);
        }
        return J;
    }

    public static int B(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        int L = L(bArr, i6, fVar);
        while (true) {
            y0Var.h(r.c(fVar.f673b));
            if (L >= i7) {
                break;
            }
            int J = J(bArr, L, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            L = L(bArr, J, fVar);
        }
        return L;
    }

    public static int C(byte[] bArr, int i5, f fVar) {
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a;
        if (i6 >= 0) {
            if (i6 == 0) {
                fVar.c = "";
                return J;
            }
            fVar.c = new String(bArr, J, i6, o0.f724a);
            return J + i6;
        }
        throw q0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002e -> B:6:0x000c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0017 -> B:9:0x001b). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int D(int r4, byte[] r5, int r6, int r7, com.google.protobuf.n0 r8, com.google.protobuf.f r9) {
        /*
            int r6 = J(r5, r6, r9)
            int r0 = r9.f672a
            if (r0 < 0) goto L3f
            java.lang.String r1 = ""
            if (r0 != 0) goto L10
        Lc:
            r8.add(r1)
            goto L1b
        L10:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.o0.f724a
            r2.<init>(r5, r6, r0, r3)
        L17:
            r8.add(r2)
            int r6 = r6 + r0
        L1b:
            if (r6 >= r7) goto L3e
            int r0 = J(r5, r6, r9)
            int r2 = r9.f672a
            if (r4 == r2) goto L26
            goto L3e
        L26:
            int r6 = J(r5, r0, r9)
            int r0 = r9.f672a
            if (r0 < 0) goto L39
            if (r0 != 0) goto L31
            goto Lc
        L31:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.o0.f724a
            r2.<init>(r5, r6, r0, r3)
            goto L17
        L39:
            com.google.protobuf.q0 r4 = com.google.protobuf.q0.f()
            throw r4
        L3e:
            return r6
        L3f:
            com.google.protobuf.q0 r4 = com.google.protobuf.q0.f()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a2.D(int, byte[], int, int, com.google.protobuf.n0, com.google.protobuf.f):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int E(int r6, byte[] r7, int r8, int r9, com.google.protobuf.n0 r10, com.google.protobuf.f r11) {
        /*
            int r8 = J(r7, r8, r11)
            int r0 = r11.f672a
            if (r0 < 0) goto L61
            r1 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L11
            r10.add(r2)
            goto L26
        L11:
            int r3 = r8 + r0
            com.google.protobuf.q2 r4 = com.google.protobuf.s2.f785a
            int r4 = r4.W(r1, r8, r3, r7)
            if (r4 != 0) goto L5c
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.o0.f724a
            r4.<init>(r7, r8, r0, r5)
        L22:
            r10.add(r4)
            r8 = r3
        L26:
            if (r8 >= r9) goto L5b
            int r0 = J(r7, r8, r11)
            int r3 = r11.f672a
            if (r6 == r3) goto L31
            goto L5b
        L31:
            int r8 = J(r7, r0, r11)
            int r0 = r11.f672a
            if (r0 < 0) goto L56
            if (r0 != 0) goto L3f
            r10.add(r2)
            goto L26
        L3f:
            int r3 = r8 + r0
            com.google.protobuf.q2 r4 = com.google.protobuf.s2.f785a
            int r4 = r4.W(r1, r8, r3, r7)
            if (r4 != 0) goto L51
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.o0.f724a
            r4.<init>(r7, r8, r0, r5)
            goto L22
        L51:
            com.google.protobuf.q0 r6 = com.google.protobuf.q0.c()
            throw r6
        L56:
            com.google.protobuf.q0 r6 = com.google.protobuf.q0.f()
            throw r6
        L5b:
            return r8
        L5c:
            com.google.protobuf.q0 r6 = com.google.protobuf.q0.c()
            throw r6
        L61:
            com.google.protobuf.q0 r6 = com.google.protobuf.q0.f()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a2.E(int, byte[], int, int, com.google.protobuf.n0, com.google.protobuf.f):int");
    }

    public static int F(byte[] bArr, int i5, f fVar) {
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a;
        if (i6 >= 0) {
            if (i6 == 0) {
                fVar.c = "";
                return J;
            }
            fVar.c = s2.f785a.T(bArr, J, i6);
            return J + i6;
        }
        throw q0.f();
    }

    public static int G(int i5, byte[] bArr, int i6, int i7, h2 h2Var, f fVar) {
        Object k5;
        if ((i5 >>> 3) != 0) {
            int i8 = i5 & 7;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 5) {
                                h2Var.d(i5, Integer.valueOf(j(i6, bArr)));
                                return i6 + 4;
                            }
                            throw q0.b();
                        }
                        h2 c = h2.c();
                        int i9 = (i5 & (-8)) | 4;
                        int i10 = fVar.f674d + 1;
                        fVar.f674d = i10;
                        if (i10 < 100) {
                            int i11 = 0;
                            while (true) {
                                if (i6 >= i7) {
                                    break;
                                }
                                int J = J(bArr, i6, fVar);
                                int i12 = fVar.f672a;
                                i11 = i12;
                                if (i12 == i9) {
                                    i6 = J;
                                    break;
                                }
                                int G = G(i11, bArr, J, i7, c, fVar);
                                i11 = i12;
                                i6 = G;
                            }
                            fVar.f674d--;
                            if (i6 <= i7 && i11 == i9) {
                                h2Var.d(i5, c);
                                return i6;
                            }
                            throw q0.g();
                        }
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int J2 = J(bArr, i6, fVar);
                    int i13 = fVar.f672a;
                    if (i13 >= 0) {
                        if (i13 <= bArr.length - J2) {
                            if (i13 == 0) {
                                k5 = n.f712d;
                            } else {
                                k5 = n.k(bArr, J2, i13);
                            }
                            h2Var.d(i5, k5);
                            return J2 + i13;
                        }
                        throw q0.h();
                    }
                    throw q0.f();
                }
                h2Var.d(i5, Long.valueOf(l(i6, bArr)));
                return i6 + 8;
            }
            int L = L(bArr, i6, fVar);
            h2Var.d(i5, Long.valueOf(fVar.f673b));
            return L;
        }
        throw q0.b();
    }

    public static String H(int i5, ByteBuffer byteBuffer, int i6) {
        if ((i5 | i6 | ((byteBuffer.limit() - i5) - i6)) >= 0) {
            int i7 = i5 + i6;
            char[] cArr = new char[i6];
            int i8 = 0;
            while (i5 < i7) {
                byte b6 = byteBuffer.get(i5);
                if (!b(b6)) {
                    break;
                }
                i5++;
                cArr[i8] = (char) b6;
                i8++;
            }
            int i9 = i8;
            while (i5 < i7) {
                int i10 = i5 + 1;
                byte b7 = byteBuffer.get(i5);
                if (b(b7)) {
                    int i11 = i9 + 1;
                    cArr[i9] = (char) b7;
                    while (i10 < i7) {
                        byte b8 = byteBuffer.get(i10);
                        if (!b(b8)) {
                            break;
                        }
                        i10++;
                        cArr[i11] = (char) b8;
                        i11++;
                    }
                    i9 = i11;
                    i5 = i10;
                } else if (b7 < -32) {
                    if (i10 < i7) {
                        i5 += 2;
                        c(b7, byteBuffer.get(i10), cArr, i9);
                        i9++;
                    } else {
                        throw q0.c();
                    }
                } else if (b7 < -16) {
                    if (i10 < i7 - 1) {
                        int i12 = i5 + 2;
                        i5 += 3;
                        d(b7, byteBuffer.get(i10), byteBuffer.get(i12), cArr, i9);
                        i9++;
                    } else {
                        throw q0.c();
                    }
                } else if (i10 < i7 - 2) {
                    byte b9 = byteBuffer.get(i10);
                    int i13 = i5 + 3;
                    i5 += 4;
                    a(b7, b9, byteBuffer.get(i5 + 2), byteBuffer.get(i13), cArr, i9);
                    i9 += 2;
                } else {
                    throw q0.c();
                }
            }
            return new String(cArr, 0, i9);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i5), Integer.valueOf(i6)));
    }

    public static int I(int i5, byte[] bArr, int i6, f fVar) {
        int i7;
        int i8 = i5 & 127;
        int i9 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 >= 0) {
            i7 = b6 << 7;
        } else {
            int i10 = i8 | ((b6 & Byte.MAX_VALUE) << 7);
            int i11 = i6 + 2;
            byte b7 = bArr[i9];
            if (b7 >= 0) {
                fVar.f672a = i10 | (b7 << 14);
                return i11;
            }
            i8 = i10 | ((b7 & Byte.MAX_VALUE) << 14);
            i9 = i6 + 3;
            byte b8 = bArr[i11];
            if (b8 >= 0) {
                i7 = b8 << 21;
            } else {
                int i12 = i8 | ((b8 & Byte.MAX_VALUE) << 21);
                int i13 = i6 + 4;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    fVar.f672a = i12 | (b9 << 28);
                    return i13;
                }
                int i14 = i12 | ((b9 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i15 = i13 + 1;
                    if (bArr[i13] >= 0) {
                        fVar.f672a = i14;
                        return i15;
                    }
                    i13 = i15;
                }
            }
        }
        fVar.f672a = i8 | i7;
        return i9;
    }

    public static int J(byte[] bArr, int i5, f fVar) {
        int i6 = i5 + 1;
        byte b6 = bArr[i5];
        if (b6 >= 0) {
            fVar.f672a = b6;
            return i6;
        }
        return I(b6, bArr, i6, fVar);
    }

    public static int K(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        int J = J(bArr, i6, fVar);
        while (true) {
            k0Var.h(fVar.f672a);
            if (J >= i7) {
                break;
            }
            int J2 = J(bArr, J, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            J = J(bArr, J2, fVar);
        }
        return J;
    }

    public static int L(byte[] bArr, int i5, f fVar) {
        byte b6;
        int i6 = i5 + 1;
        long j5 = bArr[i5];
        if (j5 >= 0) {
            fVar.f673b = j5;
            return i6;
        }
        int i7 = i5 + 2;
        byte b7 = bArr[i6];
        long j6 = (j5 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i8 = 7;
        while (b7 < 0) {
            int i9 = i7 + 1;
            i8 += 7;
            j6 |= (b6 & Byte.MAX_VALUE) << i8;
            b7 = bArr[i7];
            i7 = i9;
        }
        fVar.f673b = j6;
        return i7;
    }

    public static int M(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        int L = L(bArr, i6, fVar);
        while (true) {
            y0Var.h(fVar.f673b);
            if (L >= i7) {
                break;
            }
            int J = J(bArr, L, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            L = L(bArr, J, fVar);
        }
        return L;
    }

    public static String N(n nVar) {
        String str;
        StringBuilder sb = new StringBuilder(nVar.size());
        for (int i5 = 0; i5 < nVar.size(); i5++) {
            int h5 = nVar.h(i5);
            if (h5 != 34) {
                if (h5 != 39) {
                    if (h5 != 92) {
                        switch (h5) {
                            case 7:
                                str = "\\a";
                                break;
                            case 8:
                                str = "\\b";
                                break;
                            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                str = "\\t";
                                break;
                            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                str = "\\n";
                                break;
                            case 11:
                                str = "\\v";
                                break;
                            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                str = "\\f";
                                break;
                            case 13:
                                str = "\\r";
                                break;
                            default:
                                if (h5 < 32 || h5 > 126) {
                                    sb.append('\\');
                                    sb.append((char) (((h5 >>> 6) & 3) + 48));
                                    sb.append((char) (((h5 >>> 3) & 7) + 48));
                                    h5 = (h5 & 7) + 48;
                                }
                                sb.append((char) h5);
                                continue;
                                break;
                        }
                    } else {
                        str = "\\\\";
                    }
                } else {
                    str = "\\'";
                }
            } else {
                str = "\\\"";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static boolean O(byte b6) {
        return b6 > -65;
    }

    public static int P(Object obj, v1 v1Var, byte[] bArr, int i5, int i6, int i7, f fVar) {
        j1 j1Var = (j1) v1Var;
        int i8 = fVar.f674d + 1;
        fVar.f674d = i8;
        if (i8 < 100) {
            int H = j1Var.H(obj, bArr, i5, i6, i7, fVar);
            fVar.f674d--;
            fVar.c = obj;
            return H;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int Q(Object obj, v1 v1Var, byte[] bArr, int i5, int i6, f fVar) {
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 < 0) {
            i7 = I(i8, bArr, i7, fVar);
            i8 = fVar.f672a;
        }
        int i9 = i7;
        if (i8 >= 0 && i8 <= i6 - i9) {
            int i10 = fVar.f674d + 1;
            fVar.f674d = i10;
            if (i10 < 100) {
                int i11 = i8 + i9;
                v1Var.f(obj, bArr, i9, i11, fVar);
                fVar.f674d--;
                fVar.c = obj;
                return i11;
            }
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        throw q0.h();
    }

    public static int R(int i5, byte[] bArr, int i6, int i7, f fVar) {
        if ((i5 >>> 3) != 0) {
            int i8 = i5 & 7;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 5) {
                                return i6 + 4;
                            }
                            throw q0.b();
                        }
                        int i9 = (i5 & (-8)) | 4;
                        int i10 = 0;
                        while (i6 < i7) {
                            i6 = J(bArr, i6, fVar);
                            i10 = fVar.f672a;
                            if (i10 == i9) {
                                break;
                            }
                            i6 = R(i10, bArr, i6, i7, fVar);
                        }
                        if (i6 <= i7 && i10 == i9) {
                            return i6;
                        }
                        throw q0.g();
                    }
                    return J(bArr, i6, fVar) + fVar.f672a;
                }
                return i6 + 8;
            }
            return L(bArr, i6, fVar);
        }
        throw q0.b();
    }

    public static void a(byte b6, byte b7, byte b8, byte b9, char[] cArr, int i5) {
        if (!O(b7)) {
            if ((((b7 + 112) + (b6 << 28)) >> 30) == 0 && !O(b8) && !O(b9)) {
                int i6 = ((b6 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
                cArr[i5] = (char) ((i6 >>> 10) + 55232);
                cArr[i5 + 1] = (char) ((i6 & 1023) + 56320);
                return;
            }
        }
        throw q0.c();
    }

    public static boolean b(byte b6) {
        return b6 >= 0;
    }

    public static void c(byte b6, byte b7, char[] cArr, int i5) {
        if (b6 >= -62 && !O(b7)) {
            cArr[i5] = (char) (((b6 & 31) << 6) | (b7 & 63));
            return;
        }
        throw q0.c();
    }

    public static void d(byte b6, byte b7, byte b8, char[] cArr, int i5) {
        if (!O(b7) && ((b6 != -32 || b7 >= -96) && ((b6 != -19 || b7 < -96) && !O(b8)))) {
            cArr[i5] = (char) (((b6 & 15) << 12) | ((b7 & 63) << 6) | (b8 & 63));
            return;
        }
        throw q0.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        r9 = L(r8, r0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
        if (r12.f673b == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r12.f673b != 0) goto L3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
        r11.h(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (r9 >= r10) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        r0 = J(r8, r9, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        if (r7 == r12.f672a) goto L8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:4:0x0010). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:5:0x0012 -> B:6:0x0013). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int e(int r7, byte[] r8, int r9, int r10, com.google.protobuf.n0 r11, com.google.protobuf.f r12) {
        /*
            com.google.protobuf.g r11 = (com.google.protobuf.g) r11
            int r9 = L(r8, r9, r12)
            long r0 = r12.f673b
            r2 = 0
            r3 = 1
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L12
        L10:
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            r11.h(r0)
            if (r9 >= r10) goto L2c
            int r0 = J(r8, r9, r12)
            int r1 = r12.f672a
            if (r7 == r1) goto L21
            goto L2c
        L21:
            int r9 = L(r8, r0, r12)
            long r0 = r12.f673b
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L12
            goto L10
        L2c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a2.e(int, byte[], int, int, com.google.protobuf.n0, com.google.protobuf.f):int");
    }

    public static int f(byte[] bArr, int i5, f fVar) {
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a;
        if (i6 >= 0) {
            if (i6 <= bArr.length - J) {
                if (i6 == 0) {
                    fVar.c = n.f712d;
                    return J;
                }
                fVar.c = n.k(bArr, J, i6);
                return J + i6;
            }
            throw q0.h();
        }
        throw q0.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        r0 = J(r3, r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        if (r2 == r7.f672a) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        r4 = J(r3, r0, r7);
        r0 = r7.f672a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r0 < 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r0 > (r3.length - r4)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        if (r0 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
        throw com.google.protobuf.q0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        throw com.google.protobuf.q0.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (r0 == 0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        r6.add(com.google.protobuf.n.f712d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
        r6.add(com.google.protobuf.n.k(r3, r4, r0));
        r4 = r4 + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r4 >= r5) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0033 -> B:7:0x000e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0014 -> B:9:0x001c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int g(int r2, byte[] r3, int r4, int r5, com.google.protobuf.n0 r6, com.google.protobuf.f r7) {
        /*
            int r4 = J(r3, r4, r7)
            int r0 = r7.f672a
            if (r0 < 0) goto L46
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L41
            if (r0 != 0) goto L14
        Le:
            com.google.protobuf.m r0 = com.google.protobuf.n.f712d
            r6.add(r0)
            goto L1c
        L14:
            com.google.protobuf.m r1 = com.google.protobuf.n.k(r3, r4, r0)
            r6.add(r1)
            int r4 = r4 + r0
        L1c:
            if (r4 >= r5) goto L40
            int r0 = J(r3, r4, r7)
            int r1 = r7.f672a
            if (r2 == r1) goto L27
            goto L40
        L27:
            int r4 = J(r3, r0, r7)
            int r0 = r7.f672a
            if (r0 < 0) goto L3b
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L36
            if (r0 != 0) goto L14
            goto Le
        L36:
            com.google.protobuf.q0 r2 = com.google.protobuf.q0.h()
            throw r2
        L3b:
            com.google.protobuf.q0 r2 = com.google.protobuf.q0.f()
            throw r2
        L40:
            return r4
        L41:
            com.google.protobuf.q0 r2 = com.google.protobuf.q0.h()
            throw r2
        L46:
            com.google.protobuf.q0 r2 = com.google.protobuf.q0.f()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a2.g(int, byte[], int, int, com.google.protobuf.n0, com.google.protobuf.f):int");
    }

    public static double h(int i5, byte[] bArr) {
        return Double.longBitsToDouble(l(i5, bArr));
    }

    public static int i(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        v vVar = (v) n0Var;
        vVar.h(Double.longBitsToDouble(l(i6, bArr)));
        int i8 = i6 + 8;
        while (i8 < i7) {
            int J = J(bArr, i8, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            vVar.h(Double.longBitsToDouble(l(J, bArr)));
            i8 = J + 8;
        }
        return i8;
    }

    public static int j(int i5, byte[] bArr) {
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public static int k(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        k0Var.h(j(i6, bArr));
        int i8 = i6 + 4;
        while (i8 < i7) {
            int J = J(bArr, i8, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            k0Var.h(j(J, bArr));
            i8 = J + 4;
        }
        return i8;
    }

    public static long l(int i5, byte[] bArr) {
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public static int m(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        y0Var.h(l(i6, bArr));
        int i8 = i6 + 8;
        while (i8 < i7) {
            int J = J(bArr, i8, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            y0Var.h(l(J, bArr));
            i8 = J + 8;
        }
        return i8;
    }

    public static float n(int i5, byte[] bArr) {
        return Float.intBitsToFloat(j(i5, bArr));
    }

    public static int o(int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        c0 c0Var = (c0) n0Var;
        c0Var.h(Float.intBitsToFloat(j(i6, bArr)));
        int i8 = i6 + 4;
        while (i8 < i7) {
            int J = J(bArr, i8, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            c0Var.h(Float.intBitsToFloat(j(J, bArr)));
            i8 = J + 4;
        }
        return i8;
    }

    public static int p(v1 v1Var, int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        int i8 = (i5 & (-8)) | 4;
        g0 h5 = v1Var.h();
        int P = P(h5, v1Var, bArr, i6, i7, i8, fVar);
        v1Var.i(h5);
        fVar.c = h5;
        n0Var.add(h5);
        while (P < i7) {
            int J = J(bArr, P, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            g0 h6 = v1Var.h();
            int P2 = P(h6, v1Var, bArr, J, i7, i8, fVar);
            v1Var.i(h6);
            fVar.c = h6;
            n0Var.add(h6);
            P = P2;
        }
        return P;
    }

    public static int q(v1 v1Var, int i5, byte[] bArr, int i6, int i7, n0 n0Var, f fVar) {
        g0 h5 = v1Var.h();
        int Q = Q(h5, v1Var, bArr, i6, i7, fVar);
        v1Var.i(h5);
        fVar.c = h5;
        n0Var.add(h5);
        while (Q < i7) {
            int J = J(bArr, Q, fVar);
            if (i5 != fVar.f672a) {
                break;
            }
            g0 h6 = v1Var.h();
            int Q2 = Q(h6, v1Var, bArr, J, i7, fVar);
            v1Var.i(h6);
            fVar.c = h6;
            n0Var.add(h6);
            Q = Q2;
        }
        return Q;
    }

    public static int r(byte[] bArr, int i5, n0 n0Var, f fVar) {
        g gVar = (g) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            J = L(bArr, J, fVar);
            gVar.h(fVar.f673b != 0);
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int s(byte[] bArr, int i5, n0 n0Var, f fVar) {
        v vVar = (v) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            vVar.h(Double.longBitsToDouble(l(J, bArr)));
            J += 8;
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int t(byte[] bArr, int i5, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            k0Var.h(j(J, bArr));
            J += 4;
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int u(byte[] bArr, int i5, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            y0Var.h(l(J, bArr));
            J += 8;
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int v(byte[] bArr, int i5, n0 n0Var, f fVar) {
        c0 c0Var = (c0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            c0Var.h(Float.intBitsToFloat(j(J, bArr)));
            J += 4;
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int w(byte[] bArr, int i5, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            J = J(bArr, J, fVar);
            k0Var.h(r.b(fVar.f672a));
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int x(byte[] bArr, int i5, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            J = L(bArr, J, fVar);
            y0Var.h(r.c(fVar.f673b));
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int y(byte[] bArr, int i5, n0 n0Var, f fVar) {
        k0 k0Var = (k0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            J = J(bArr, J, fVar);
            k0Var.h(fVar.f672a);
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public static int z(byte[] bArr, int i5, n0 n0Var, f fVar) {
        y0 y0Var = (y0) n0Var;
        int J = J(bArr, i5, fVar);
        int i6 = fVar.f672a + J;
        while (J < i6) {
            J = L(bArr, J, fVar);
            y0Var.h(fVar.f673b);
        }
        if (J == i6) {
            return J;
        }
        throw q0.h();
    }

    public abstract void S(byte[] bArr, int i5, int i6);
}
