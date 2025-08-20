package io.flutter.view;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import q.c0;
/* loaded from: classes.dex */
public final class g {
    public int C;
    public int D;
    public int E;
    public int F;
    public float G;
    public String H;
    public String I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float[] N;
    public g O;
    public ArrayList R;
    public e S;
    public e T;
    public float[] V;
    public float[] X;
    public Rect Y;

    /* renamed from: a  reason: collision with root package name */
    public final j f1751a;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f1753d;

    /* renamed from: e  reason: collision with root package name */
    public int f1754e;

    /* renamed from: f  reason: collision with root package name */
    public int f1755f;

    /* renamed from: g  reason: collision with root package name */
    public int f1756g;

    /* renamed from: h  reason: collision with root package name */
    public int f1757h;

    /* renamed from: i  reason: collision with root package name */
    public int f1758i;

    /* renamed from: j  reason: collision with root package name */
    public int f1759j;

    /* renamed from: k  reason: collision with root package name */
    public int f1760k;

    /* renamed from: l  reason: collision with root package name */
    public float f1761l;

    /* renamed from: m  reason: collision with root package name */
    public float f1762m;

    /* renamed from: n  reason: collision with root package name */
    public float f1763n;

    /* renamed from: o  reason: collision with root package name */
    public String f1764o;
    public String p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f1765q;

    /* renamed from: r  reason: collision with root package name */
    public String f1766r;

    /* renamed from: s  reason: collision with root package name */
    public List f1767s;

    /* renamed from: t  reason: collision with root package name */
    public String f1768t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f1769u;

    /* renamed from: v  reason: collision with root package name */
    public String f1770v;

    /* renamed from: w  reason: collision with root package name */
    public ArrayList f1771w;

    /* renamed from: x  reason: collision with root package name */
    public String f1772x;

    /* renamed from: y  reason: collision with root package name */
    public ArrayList f1773y;

    /* renamed from: z  reason: collision with root package name */
    public String f1774z;

    /* renamed from: b  reason: collision with root package name */
    public int f1752b = -1;
    public int A = -1;
    public boolean B = false;
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public boolean U = true;
    public boolean W = true;

    public g(j jVar) {
        this.f1751a = jVar;
    }

    public static boolean a(g gVar, d dVar) {
        if ((gVar.f1753d & dVar.c) != 0) {
            return true;
        }
        return false;
    }

    public static CharSequence b(g gVar) {
        CharSequence[] charSequenceArr = {e(gVar.f1766r, gVar.f1767s), e(gVar.p, gVar.f1765q), e(gVar.f1772x, gVar.f1773y)};
        CharSequence charSequence = null;
        for (int i5 = 0; i5 < 3; i5++) {
            CharSequence charSequence2 = charSequenceArr[i5];
            if (charSequence2 != null && charSequence2.length() > 0) {
                if (charSequence != null && charSequence.length() != 0) {
                    charSequence = TextUtils.concat(charSequence, ", ", charSequence2);
                } else {
                    charSequence = charSequence2;
                }
            }
        }
        return charSequence;
    }

    public static boolean c(g gVar, d dVar) {
        if ((gVar.D & dVar.c) != 0) {
            return true;
        }
        return false;
    }

    public static SpannableString e(String str, List list) {
        if (str == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(str);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                int d6 = c0.d(iVar.c);
                if (d6 == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), iVar.f1775a, iVar.f1776b, 0);
                } else if (d6 == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((f) iVar).f1750d)), iVar.f1775a, iVar.f1776b, 0);
                }
            }
        }
        return spannableString;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [io.flutter.view.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.flutter.view.i, java.lang.Object, io.flutter.view.f] */
    public static ArrayList g(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i5 = byteBuffer.getInt();
        if (i5 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = byteBuffer.getInt();
            int i8 = byteBuffer.getInt();
            int i9 = c0.e(2)[byteBuffer.getInt()];
            int d6 = c0.d(i9);
            if (d6 != 0) {
                if (d6 == 1) {
                    ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                    ?? obj = new Object();
                    obj.f1775a = i7;
                    obj.f1776b = i8;
                    obj.c = i9;
                    obj.f1750d = Charset.forName("UTF-8").decode(byteBuffer2).toString();
                    arrayList.add(obj);
                }
            } else {
                byteBuffer.getInt();
                ?? obj2 = new Object();
                obj2.f1775a = i7;
                obj2.f1776b = i8;
                obj2.c = i9;
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f6 = fArr[3];
        fArr[0] = fArr[0] / f6;
        fArr[1] = fArr[1] / f6;
        fArr[2] = fArr[2] / f6;
        fArr[3] = 0.0f;
    }

    public final void d(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((g) it.next()).d(arrayList);
        }
    }

    public final String f() {
        String str;
        if (!h(13) || (str = this.p) == null || str.isEmpty()) {
            Iterator it = this.P.iterator();
            while (it.hasNext()) {
                String f6 = ((g) it.next()).f();
                if (f6 != null && !f6.isEmpty()) {
                    return f6;
                }
            }
            return null;
        }
        return this.p;
    }

    public final boolean h(int i5) {
        return (a2.l.j(i5) & this.c) != 0;
    }

    public final g i(float[] fArr, boolean z5) {
        float f6 = fArr[3];
        boolean z6 = false;
        float f7 = fArr[0] / f6;
        float f8 = fArr[1] / f6;
        if (f7 < this.J || f7 >= this.L || f8 < this.K || f8 >= this.M) {
            return null;
        }
        float[] fArr2 = new float[4];
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!gVar.h(14)) {
                if (gVar.U) {
                    gVar.U = false;
                    if (gVar.V == null) {
                        gVar.V = new float[16];
                    }
                    if (!Matrix.invertM(gVar.V, 0, gVar.N, 0)) {
                        Arrays.fill(gVar.V, 0.0f);
                    }
                }
                Matrix.multiplyMV(fArr2, 0, gVar.V, 0, fArr, 0);
                g i5 = gVar.i(fArr2, z5);
                if (i5 != null) {
                    return i5;
                }
            }
        }
        if (z5 && this.f1758i != -1) {
            z6 = true;
        }
        if (!j() && !z6) {
            return null;
        }
        return this;
    }

    public final boolean j() {
        String str;
        String str2;
        String str3;
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        int i5 = this.f1753d;
        int i6 = j.f1777z;
        return ((i5 & (-61)) == 0 && (this.c & 10682871) == 0 && ((str = this.p) == null || str.isEmpty()) && (((str2 = this.f1766r) == null || str2.isEmpty()) && ((str3 = this.f1772x) == null || str3.isEmpty()))) ? false : true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z5) {
        hashSet.add(this);
        if (this.W) {
            z5 = true;
        }
        if (z5) {
            if (this.X == null) {
                this.X = new float[16];
            }
            if (this.N == null) {
                this.N = new float[16];
            }
            Matrix.multiplyMM(this.X, 0, fArr, 0, this.N, 0);
            float[] fArr2 = {this.J, this.K, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            k(fArr3, this.X, fArr2);
            fArr2[0] = this.L;
            fArr2[1] = this.K;
            k(fArr4, this.X, fArr2);
            fArr2[0] = this.L;
            fArr2[1] = this.M;
            k(fArr5, this.X, fArr2);
            fArr2[0] = this.J;
            fArr2[1] = this.M;
            k(fArr6, this.X, fArr2);
            if (this.Y == null) {
                this.Y = new Rect();
            }
            this.Y.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.W = false;
        }
        Iterator it = this.P.iterator();
        int i5 = -1;
        while (it.hasNext()) {
            g gVar = (g) it.next();
            gVar.A = i5;
            i5 = gVar.f1752b;
            gVar.l(this.X, hashSet, z5);
        }
    }
}
