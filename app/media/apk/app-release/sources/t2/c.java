package t2;

import android.graphics.Bitmap;
import android.graphics.Color;
import b1.a0;
import b1.x;
import g.e;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class c implements a0 {

    /* renamed from: l  reason: collision with root package name */
    public static final d2.b f2925l = new d2.b(new int[]{Color.rgb(102, 225, 0), Color.rgb(255, 0, 0)}, new float[]{0.2f, 1.0f});

    /* renamed from: b  reason: collision with root package name */
    public v2.b f2926b;
    public Collection c;

    /* renamed from: d  reason: collision with root package name */
    public s2.a f2927d;

    /* renamed from: e  reason: collision with root package name */
    public int f2928e;

    /* renamed from: f  reason: collision with root package name */
    public d2.b f2929f;

    /* renamed from: g  reason: collision with root package name */
    public int[] f2930g;

    /* renamed from: h  reason: collision with root package name */
    public double[] f2931h;

    /* renamed from: i  reason: collision with root package name */
    public double f2932i;

    /* renamed from: j  reason: collision with root package name */
    public double[] f2933j;

    /* renamed from: k  reason: collision with root package name */
    public double f2934k;

    public static double[] b(int i5, double d6) {
        double[] dArr = new double[(i5 * 2) + 1];
        for (int i6 = -i5; i6 <= i5; i6++) {
            dArr[i6 + i5] = Math.exp(((-i6) * i6) / ((2.0d * d6) * d6));
        }
        return dArr;
    }

    @Override // b1.a0
    public final x a(int i5, int i6, int i7) {
        int i8;
        double d6;
        boolean z5;
        int i9;
        int i10;
        double pow = 1.0d / Math.pow(2.0d, i7);
        double d7 = (this.f2928e * pow) / 512.0d;
        double d8 = ((d7 * 2.0d) + pow) / ((i8 * 2) + 512);
        double d9 = (i5 * pow) - d7;
        double d10 = ((i5 + 1) * pow) + d7;
        double d11 = (i6 * pow) - d7;
        double d12 = ((i6 + 1) * pow) + d7;
        ArrayList arrayList = new ArrayList();
        if (d9 < 0.0d) {
            s2.a aVar = new s2.a(d9 + 1.0d, 1.0d, d11, d12);
            v2.b bVar = this.f2926b;
            bVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            bVar.c(aVar, arrayList2);
            d6 = -1.0d;
            arrayList = arrayList2;
        } else if (d10 > 1.0d) {
            s2.a aVar2 = new s2.a(0.0d, d10 - 1.0d, d11, d12);
            v2.b bVar2 = this.f2926b;
            bVar2.getClass();
            ArrayList arrayList3 = new ArrayList();
            bVar2.c(aVar2, arrayList3);
            arrayList = arrayList3;
            d6 = 1.0d;
        } else {
            d6 = 0.0d;
        }
        s2.a aVar3 = new s2.a(d9, d10, d11, d12);
        s2.a aVar4 = this.f2927d;
        ArrayList<d> arrayList4 = arrayList;
        double d13 = aVar4.c + d7;
        double d14 = aVar4.f2637b - d7;
        double d15 = aVar4.f2638d + d7;
        if (aVar4.f2636a - d7 < d10 && d9 < d13 && d14 < d12 && d11 < d15) {
            z5 = true;
        } else {
            z5 = false;
        }
        x xVar = a0.f310a;
        if (!z5) {
            return xVar;
        }
        v2.b bVar3 = this.f2926b;
        bVar3.getClass();
        ArrayList arrayList5 = new ArrayList();
        bVar3.c(aVar3, arrayList5);
        if (arrayList5.isEmpty()) {
            return xVar;
        }
        int i11 = (this.f2928e * 2) + 512;
        double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, i11, i11);
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            u2.a aVar5 = dVar.f2935a;
            int i12 = (int) ((aVar5.f3107b - d11) / d8);
            double[] dArr2 = dArr[(int) ((aVar5.f3106a - d9) / d8)];
            dArr2[i12] = dArr2[i12] + dVar.f2936b;
        }
        for (d dVar2 : arrayList4) {
            u2.a aVar6 = dVar2.f2935a;
            int i13 = (int) ((aVar6.f3107b - d11) / d8);
            double[] dArr3 = dArr[(int) (((aVar6.f3106a + d6) - d9) / d8)];
            dArr3[i13] = dArr3[i13] + dVar2.f2936b;
        }
        double[] dArr4 = this.f2931h;
        int floor = (int) Math.floor(dArr4.length / 2.0d);
        int length = dArr.length;
        int i14 = length - (floor * 2);
        int i15 = floor + i14;
        int i16 = i15 - 1;
        double[][] dArr5 = (double[][]) Array.newInstance(Double.TYPE, length, length);
        for (int i17 = 0; i17 < length; i17++) {
            for (int i18 = 0; i18 < length; i18++) {
                double d16 = dArr[i17][i18];
                if (d16 != 0.0d) {
                    int i19 = i17 + floor;
                    if (i16 < i19) {
                        i19 = i16;
                    }
                    int i20 = i19 + 1;
                    int i21 = i17 - floor;
                    if (floor > i21) {
                        i10 = floor;
                    } else {
                        i10 = i21;
                    }
                    for (int i22 = i10; i22 < i20; i22++) {
                        double[] dArr6 = dArr5[i22];
                        dArr6[i18] = (dArr4[i22 - i21] * d16) + dArr6[i18];
                    }
                }
            }
        }
        double[][] dArr7 = (double[][]) Array.newInstance(Double.TYPE, i14, i14);
        for (int i23 = floor; i23 < i15; i23++) {
            for (int i24 = 0; i24 < length; i24++) {
                double d17 = dArr5[i23][i24];
                if (d17 != 0.0d) {
                    int i25 = i24 + floor;
                    if (i16 < i25) {
                        i25 = i16;
                    }
                    int i26 = i25 + 1;
                    int i27 = i24 - floor;
                    if (floor > i27) {
                        i9 = floor;
                    } else {
                        i9 = i27;
                    }
                    while (i9 < i26) {
                        double[] dArr8 = dArr7[i23 - floor];
                        int i28 = i9 - floor;
                        dArr8[i28] = (dArr4[i9 - i27] * d17) + dArr8[i28];
                        i9++;
                    }
                }
            }
        }
        int[] iArr = this.f2930g;
        double d18 = this.f2933j[i7];
        int i29 = iArr[iArr.length - 1];
        double length2 = (iArr.length - 1) / d18;
        int length3 = dArr7.length;
        int[] iArr2 = new int[length3 * length3];
        for (int i30 = 0; i30 < length3; i30++) {
            for (int i31 = 0; i31 < length3; i31++) {
                double d19 = dArr7[i31][i30];
                int i32 = (i30 * length3) + i31;
                int i33 = (int) (d19 * length2);
                if (d19 != 0.0d) {
                    if (i33 < iArr.length) {
                        iArr2[i32] = iArr[i33];
                    } else {
                        iArr2[i32] = i29;
                    }
                } else {
                    iArr2[i32] = 0;
                }
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(length3, length3, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr2, 0, length3, 0, 0, length3, length3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new x(byteArrayOutputStream.toByteArray(), 512, 512);
    }

    public final double[] c(int i5) {
        int i6;
        Double d6;
        Object obj;
        c cVar = this;
        double[] dArr = new double[22];
        double d7 = 0.0d;
        if (cVar.f2934k != 0.0d) {
            for (int i7 = 0; i7 < 22; i7++) {
                dArr[i7] = cVar.f2934k;
            }
            return dArr;
        }
        int i8 = 5;
        while (true) {
            if (i8 >= 11) {
                break;
            }
            Collection collection = cVar.c;
            s2.a aVar = cVar.f2927d;
            int pow = (int) (Math.pow(2.0d, i8 - 3) * 1280.0d);
            double d8 = aVar.f2636a;
            double d9 = aVar.c - d8;
            double[] dArr2 = dArr;
            double d10 = aVar.f2638d;
            int i9 = i8;
            double d11 = aVar.f2637b;
            double d12 = d10 - d11;
            if (d9 <= d12) {
                d9 = d12;
            }
            double d13 = ((int) ((pow / (i5 * 2)) + 0.5d)) / d9;
            e eVar = new e();
            Iterator it = collection.iterator();
            double d14 = d7;
            while (it.hasNext()) {
                d dVar = (d) it.next();
                u2.a aVar2 = dVar.f2935a;
                Iterator it2 = it;
                int i10 = (int) ((aVar2.f3107b - d11) * d13);
                long j5 = (int) ((aVar2.f3106a - d8) * d13);
                int b6 = g.d.b(eVar.c, eVar.f1295e, j5);
                e eVar2 = (b6 < 0 || (r8 = eVar.f1294d[b6]) == e.f1293f) ? null : null;
                if (eVar2 == null) {
                    eVar2 = new e();
                    eVar.a(j5, eVar2);
                }
                long j6 = i10;
                int b7 = g.d.b(eVar2.c, eVar2.f1295e, j6);
                if (b7 >= 0 && (obj = eVar2.f1294d[b7]) != e.f1293f) {
                    d6 = obj;
                } else {
                    d6 = null;
                }
                Double d15 = d6;
                if (d15 == null) {
                    d15 = Double.valueOf(0.0d);
                }
                double d16 = d13;
                Double valueOf = Double.valueOf(d15.doubleValue() + dVar.f2936b);
                eVar2.a(j6, valueOf);
                if (valueOf.doubleValue() > d14) {
                    d14 = valueOf.doubleValue();
                }
                d7 = 0.0d;
                it = it2;
                d13 = d16;
            }
            double d17 = d7;
            dArr2[i9] = d14;
            if (i9 == 5) {
                for (int i11 = 0; i11 < i9; i11++) {
                    dArr2[i11] = dArr2[i9];
                }
            }
            i8 = i9 + 1;
            cVar = this;
            dArr = dArr2;
            d7 = d17;
        }
        double[] dArr3 = dArr;
        for (i6 = 11; i6 < 22; i6++) {
            dArr3[i6] = dArr3[10];
        }
        return dArr3;
    }

    public final void d(d2.b bVar) {
        this.f2929f = bVar;
        double d6 = this.f2932i;
        bVar.getClass();
        HashMap hashMap = new HashMap();
        if (((float[]) bVar.f868d)[0] != 0.0f) {
            hashMap.put(0, new a(Color.argb(0, Color.red(((int[]) bVar.c)[0]), Color.green(((int[]) bVar.c)[0]), Color.blue(((int[]) bVar.c)[0])), ((int[]) bVar.c)[0], bVar.f867b * ((float[]) bVar.f868d)[0]));
        }
        for (int i5 = 1; i5 < ((int[]) bVar.c).length; i5++) {
            int i6 = i5 - 1;
            Integer valueOf = Integer.valueOf((int) (bVar.f867b * ((float[]) bVar.f868d)[i6]));
            int[] iArr = (int[]) bVar.c;
            int i7 = iArr[i6];
            int i8 = iArr[i5];
            float[] fArr = (float[]) bVar.f868d;
            hashMap.put(valueOf, new a(i7, i8, (fArr[i5] - fArr[i6]) * bVar.f867b));
        }
        float[] fArr2 = (float[]) bVar.f868d;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer valueOf2 = Integer.valueOf((int) (bVar.f867b * fArr2[length]));
            int i9 = ((int[]) bVar.c)[length];
            hashMap.put(valueOf2, new a(i9, i9, (1.0f - ((float[]) bVar.f868d)[length]) * bVar.f867b));
        }
        int[] iArr2 = new int[bVar.f867b];
        a aVar = (a) hashMap.get(0);
        int i10 = 0;
        for (int i11 = 0; i11 < bVar.f867b; i11++) {
            if (hashMap.containsKey(Integer.valueOf(i11))) {
                aVar = (a) hashMap.get(Integer.valueOf(i11));
                i10 = i11;
            }
            float f6 = (i11 - i10) / aVar.c;
            int i12 = aVar.f2920b;
            int alpha = Color.alpha(i12);
            int i13 = aVar.f2919a;
            int alpha2 = (int) (((alpha - Color.alpha(i13)) * f6) + Color.alpha(i13));
            float[] fArr3 = new float[3];
            Color.RGBToHSV(Color.red(i13), Color.green(i13), Color.blue(i13), fArr3);
            float[] fArr4 = new float[3];
            Color.RGBToHSV(Color.red(i12), Color.green(i12), Color.blue(i12), fArr4);
            float f7 = fArr3[0];
            float f8 = fArr4[0];
            if (f7 - f8 > 180.0f) {
                fArr4[0] = f8 + 360.0f;
            } else if (f8 - f7 > 180.0f) {
                fArr3[0] = f7 + 360.0f;
            }
            float[] fArr5 = new float[3];
            for (int i14 = 0; i14 < 3; i14++) {
                float f9 = fArr4[i14];
                float f10 = fArr3[i14];
                fArr5[i14] = ((f9 - f10) * f6) + f10;
            }
            iArr2[i11] = Color.HSVToColor(alpha2, fArr5);
        }
        if (d6 != 1.0d) {
            for (int i15 = 0; i15 < bVar.f867b; i15++) {
                int i16 = iArr2[i15];
                iArr2[i15] = Color.argb((int) (Color.alpha(i16) * d6), Color.red(i16), Color.green(i16), Color.blue(i16));
            }
        }
        this.f2930g = iArr2;
    }

    public final void e(Collection collection) {
        this.c = collection;
        if (!collection.isEmpty()) {
            Iterator it = this.c.iterator();
            u2.a aVar = ((d) it.next()).f2935a;
            double d6 = aVar.f3106a;
            double d7 = d6;
            double d8 = aVar.f3107b;
            double d9 = d8;
            while (it.hasNext()) {
                u2.a aVar2 = ((d) it.next()).f2935a;
                double d10 = aVar2.f3106a;
                if (d10 < d6) {
                    d6 = d10;
                }
                if (d10 > d7) {
                    d7 = d10;
                }
                double d11 = aVar2.f3107b;
                if (d11 < d8) {
                    d8 = d11;
                }
                if (d11 > d9) {
                    d9 = d11;
                }
            }
            s2.a aVar3 = new s2.a(d6, d7, d8, d9);
            this.f2927d = aVar3;
            this.f2926b = new v2.b(aVar3, 0);
            for (d dVar : this.c) {
                v2.b bVar = this.f2926b;
                bVar.getClass();
                u2.a a6 = dVar.a();
                if (bVar.f3142a.a(a6.f3106a, a6.f3107b)) {
                    bVar.a(a6.f3106a, a6.f3107b, dVar);
                }
            }
            this.f2933j = c(this.f2928e);
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }
}
