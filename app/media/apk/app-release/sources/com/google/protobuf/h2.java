package com.google.protobuf;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class h2 {

    /* renamed from: f  reason: collision with root package name */
    public static final h2 f680f = new h2(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f681a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f682b;
    public Object[] c;

    /* renamed from: d  reason: collision with root package name */
    public int f683d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f684e;

    public h2(int i5, int[] iArr, Object[] objArr, boolean z5) {
        this.f681a = i5;
        this.f682b = iArr;
        this.c = objArr;
        this.f684e = z5;
    }

    public static h2 c() {
        return new h2(0, new int[8], new Object[8], true);
    }

    public final void a(int i5) {
        int[] iArr = this.f682b;
        if (i5 > iArr.length) {
            int i6 = this.f681a;
            int i7 = (i6 / 2) + i6;
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f682b = Arrays.copyOf(iArr, i5);
            this.c = Arrays.copyOf(this.c, i5);
        }
    }

    public final int b() {
        int n02;
        int i5 = this.f683d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f681a; i7++) {
            int i8 = this.f682b[i7];
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 5) {
                                ((Integer) this.c[i7]).intValue();
                                n02 = u.X(i9);
                            } else {
                                throw new IllegalStateException(q0.d());
                            }
                        } else {
                            i6 = ((h2) this.c[i7]).b() + (u.k0(i9) * 2) + i6;
                        }
                    } else {
                        n02 = u.U(i9, (n) this.c[i7]);
                    }
                } else {
                    ((Long) this.c[i7]).longValue();
                    n02 = u.Y(i9);
                }
            } else {
                n02 = u.n0(((Long) this.c[i7]).longValue(), i9);
            }
            i6 = n02 + i6;
        }
        this.f683d = i6;
        return i6;
    }

    public final void d(int i5, Object obj) {
        if (this.f684e) {
            a(this.f681a + 1);
            int[] iArr = this.f682b;
            int i6 = this.f681a;
            iArr[i6] = i5;
            this.c[i6] = obj;
            this.f681a = i6 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(l0.j jVar) {
        if (this.f681a == 0) {
            return;
        }
        jVar.getClass();
        for (int i5 = 0; i5 < this.f681a; i5++) {
            int i6 = this.f682b[i5];
            Object obj = this.c[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 5) {
                                jVar.P(i7, ((Integer) obj).intValue());
                            } else {
                                throw new RuntimeException(q0.d());
                            }
                        } else {
                            ((u) jVar.f1897b).F0(i7, 3);
                            ((h2) obj).e(jVar);
                            ((u) jVar.f1897b).F0(i7, 4);
                        }
                    } else {
                        jVar.M(i7, (n) obj);
                    }
                } else {
                    jVar.Q(((Long) obj).longValue(), i7);
                }
            } else {
                jVar.U(((Long) obj).longValue(), i7);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        int i5 = this.f681a;
        if (i5 == h2Var.f681a) {
            int[] iArr = this.f682b;
            int[] iArr2 = h2Var.f682b;
            int i6 = 0;
            while (true) {
                if (i6 < i5) {
                    if (iArr[i6] != iArr2[i6]) {
                        break;
                    }
                    i6++;
                } else {
                    Object[] objArr = this.c;
                    Object[] objArr2 = h2Var.c;
                    int i7 = this.f681a;
                    for (int i8 = 0; i8 < i7; i8++) {
                        if (objArr[i8].equals(objArr2[i8])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i5 = this.f681a;
        int i6 = (527 + i5) * 31;
        int[] iArr = this.f682b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = (i6 + i8) * 31;
        Object[] objArr = this.c;
        int i11 = this.f681a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }
}
