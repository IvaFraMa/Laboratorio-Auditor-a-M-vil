package o;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import androidx.lifecycle.l0;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.protobuf.u1;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import m2.h2;
import o3.e0;
import q.c0;
import x3.o3;
import z1.b1;
import z1.h0;
/* loaded from: classes.dex */
public final class k implements u.d, f1.f, f1.e, f1.c, z1.e, h0, z0.i, j3.n, io.flutter.plugin.platform.h, s3.r, b3.k, o3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2172a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2173b;

    public /* synthetic */ k() {
        this.f2172a = 4;
        this.f2173b = new CountDownLatch(1);
    }

    public final void A(int i5) {
        int i6;
        io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) this.f2173b;
        fVar.getClass();
        if (i5 == 1) {
            i6 = 1798;
        } else if (i5 == 2) {
            i6 = 3846;
        } else if (i5 == 3) {
            i6 = 5894;
        } else if (i5 == 4 && Build.VERSION.SDK_INT >= 29) {
            i6 = 1792;
        } else {
            return;
        }
        fVar.f1653e = i6;
        fVar.b();
    }

    public final void B(int i5) {
        int i6;
        View decorView = ((io.flutter.plugin.platform.f) this.f2173b).f1650a.getWindow().getDecorView();
        if (i5 != 0) {
            int i7 = 1;
            int i8 = i5 - 1;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            i7 = 4;
                            if (i8 != 4) {
                                return;
                            }
                        } else if (Build.VERSION.SDK_INT >= 23) {
                            i6 = 6;
                        } else {
                            return;
                        }
                    } else {
                        decorView.performHapticFeedback(3);
                        return;
                    }
                }
                decorView.performHapticFeedback(i7);
                return;
            }
            i6 = 0;
            decorView.performHapticFeedback(i6);
            return;
        }
        throw null;
    }

    @Override // s3.r
    public final void a(d2.b bVar) {
        ((t2.b) this.f2173b).c = bVar;
    }

    @Override // io.flutter.plugin.platform.h
    public final long b() {
        return ((TextureRegistry$SurfaceProducer) this.f2173b).id();
    }

    @Override // s3.r
    public final void c(ArrayList arrayList) {
        ((t2.b) this.f2173b).f2921a = arrayList;
        if (!arrayList.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }

    @Override // u.d
    public final void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // x3.o3
    public final int e() {
        y3.i iVar = (y3.i) this.f2173b;
        int d6 = c0.d(iVar.f4314g);
        if (d6 != 0) {
            if (d6 == 1) {
                return 80;
            }
            throw new AssertionError(e0.s(iVar.f4314g).concat(" not handled"));
        }
        return 443;
    }

    @Override // u.d
    public final void f(int i5, Object obj) {
        String str;
        switch (i5) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                str = "";
                break;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i5 != 6 && i5 != 7 && i5 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
        ((ProfileInstallReceiver) this.f2173b).setResultCode(i5);
    }

    @Override // s3.r
    public final void g(int i5) {
        ((t2.b) this.f2173b).f2922b = i5;
        if (i5 >= 10 && i5 <= 50) {
            return;
        }
        throw new IllegalArgumentException("Radius not within bounds.");
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f2173b).getHeight();
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f2173b).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f2173b).getWidth();
    }

    @Override // io.flutter.plugin.platform.h
    public final void h(int i5, int i6) {
        ((TextureRegistry$SurfaceProducer) this.f2173b).setSize(i5, i6);
    }

    @Override // s3.r
    public final void i(double d6) {
        ((t2.b) this.f2173b).f2924e = d6;
    }

    @Override // f1.c
    public final void j() {
        ((CountDownLatch) this.f2173b).countDown();
    }

    @Override // s3.r
    public final void k(double d6) {
        ((t2.b) this.f2173b).f2923d = d6;
        if (d6 >= 0.0d && d6 <= 1.0d) {
            return;
        }
        throw new IllegalArgumentException("Opacity must be in range [0, 1]");
    }

    @Override // f1.e
    public final void l(Exception exc) {
        ((CountDownLatch) this.f2173b).countDown();
    }

    @Override // f1.f
    public final void m(Object obj) {
        ((CountDownLatch) this.f2173b).countDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x01c6 A[Catch: JSONException -> 0x0071, TryCatch #6 {JSONException -> 0x0071, blocks: (B:22:0x005c, B:23:0x0061, B:75:0x0114, B:76:0x0119, B:77:0x0147, B:78:0x014c, B:85:0x0174, B:81:0x0167, B:84:0x016e, B:86:0x0183, B:87:0x01a7, B:89:0x01ab, B:93:0x01b8, B:95:0x01c6, B:91:0x01b0, B:96:0x01d3, B:98:0x01e7, B:99:0x01ec, B:101:0x01f4, B:103:0x020a, B:112:0x023b, B:113:0x024c, B:148:0x0324, B:153:0x0340, B:110:0x0232, B:111:0x0236, B:120:0x0289, B:127:0x02ab, B:139:0x02f6, B:146:0x031e, B:151:0x033a, B:156:0x0356, B:25:0x0066, B:30:0x0074, B:33:0x007f, B:36:0x008b, B:39:0x0097, B:42:0x00a2, B:45:0x00ad, B:48:0x00b7, B:51:0x00c1, B:54:0x00ca, B:57:0x00d4, B:60:0x00de, B:63:0x00e9, B:66:0x00f4, B:69:0x00ff, B:129:0x02b0, B:131:0x02c1, B:132:0x02c4, B:134:0x02de, B:136:0x02f0, B:135:0x02e7), top: B:181:0x005c, inners: #7, #8, #11, #13 }] */
    @Override // j3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(j3.m r8, i3.j r9) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.k.n(j3.m, i3.j):void");
    }

    public final void o(x1.k kVar) {
        a2.g gVar = kVar.f3458b;
        a2.i iVar = ((a2.n) gVar).f45b;
        x1.k kVar2 = (x1.k) ((TreeMap) this.f2173b).get(iVar);
        if (kVar2 == null) {
            ((TreeMap) this.f2173b).put(iVar, kVar);
            return;
        }
        x1.j jVar = x1.j.f3448d;
        x1.j jVar2 = x1.j.f3450f;
        x1.j jVar3 = kVar2.f3457a;
        x1.j jVar4 = kVar.f3457a;
        if (jVar4 == jVar || jVar3 != jVar2) {
            x1.j jVar5 = x1.j.c;
            if (jVar4 == jVar2 && jVar3 != jVar5) {
                kVar = new x1.k(jVar3, gVar);
            } else {
                x1.j jVar6 = x1.j.f3449e;
                if (jVar4 == jVar6 && jVar3 == jVar6) {
                    kVar = new x1.k(jVar6, gVar);
                } else if (jVar4 == jVar6 && jVar3 == jVar) {
                    kVar = new x1.k(jVar, gVar);
                } else if (jVar4 == jVar5 && jVar3 == jVar) {
                    ((TreeMap) this.f2173b).remove(iVar);
                    return;
                } else if (jVar4 == jVar5 && jVar3 == jVar6) {
                    ((TreeMap) this.f2173b).put(iVar, new x1.k(jVar5, kVar2.f3458b));
                    return;
                } else if (jVar4 == jVar && jVar3 == jVar5) {
                    kVar = new x1.k(jVar6, gVar);
                } else {
                    z3.d.q("Unsupported combination of changes %s after %s", jVar4, jVar3);
                    throw null;
                }
            }
        }
        ((TreeMap) this.f2173b).put(iVar, kVar);
    }

    public final void p() {
        l0 l0Var = (l0) this.f2173b;
        synchronized (l0Var) {
            l0Var.I();
            ((x1.a0) l0Var.f281b).b(false);
        }
    }

    public final void q(com.google.protobuf.n nVar) {
        if (nVar.o()) {
            int binarySearch = Arrays.binarySearch(u1.f794k, nVar.size());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            int x5 = u1.x(binarySearch + 1);
            if (!((ArrayDeque) this.f2173b).isEmpty() && ((com.google.protobuf.n) ((ArrayDeque) this.f2173b).peek()).size() < x5) {
                int x6 = u1.x(binarySearch);
                com.google.protobuf.n nVar2 = (com.google.protobuf.n) ((ArrayDeque) this.f2173b).pop();
                while (!((ArrayDeque) this.f2173b).isEmpty() && ((com.google.protobuf.n) ((ArrayDeque) this.f2173b).peek()).size() < x6) {
                    nVar2 = new u1((com.google.protobuf.n) ((ArrayDeque) this.f2173b).pop(), nVar2);
                }
                u1 u1Var = new u1(nVar2, nVar);
                while (!((ArrayDeque) this.f2173b).isEmpty()) {
                    int binarySearch2 = Arrays.binarySearch(u1.f794k, u1Var.f795f);
                    if (binarySearch2 < 0) {
                        binarySearch2 = (-(binarySearch2 + 1)) - 1;
                    }
                    if (((com.google.protobuf.n) ((ArrayDeque) this.f2173b).peek()).size() >= u1.x(binarySearch2 + 1)) {
                        break;
                    }
                    u1Var = new u1((com.google.protobuf.n) ((ArrayDeque) this.f2173b).pop(), u1Var);
                }
                ((ArrayDeque) this.f2173b).push(u1Var);
                return;
            }
            ((ArrayDeque) this.f2173b).push(nVar);
        } else if (nVar instanceof u1) {
            u1 u1Var2 = (u1) nVar;
            q(u1Var2.f796g);
            q(u1Var2.f797h);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + nVar.getClass());
        }
    }

    public final void r() {
        l0 l0Var = (l0) this.f2173b;
        synchronized (l0Var) {
            l0Var.I();
            ((x1.a0) l0Var.f281b).b(true);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        ((TextureRegistry$SurfaceProducer) this.f2173b).release();
        this.f2173b = null;
    }

    @Override // z1.h0
    public final void run() {
        ((b1) this.f2173b).o("build overlays", new b.a(9, this));
    }

    @Override // z0.i
    public final boolean s(b1.n nVar) {
        q2.i iVar = (q2.i) this.f2173b;
        s3.i iVar2 = iVar.f2584q;
        if (iVar2 != null) {
            iVar2.getClass();
            if (iVar2.f2744s.b(((s3.s) ((o2.b) iVar.f2578j.f2077b.get(nVar))).c)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.flutter.plugin.platform.h
    public final void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f2173b).scheduleFrame();
    }

    public final CharSequence t(i3.e eVar) {
        String str;
        Activity activity = ((io.flutter.plugin.platform.f) this.f2173b).f1650a;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null) {
                    return null;
                }
                if (eVar != null && eVar != i3.e.f1474d) {
                    return null;
                }
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt.getText();
                if (text == null) {
                    try {
                        Uri uri = itemAt.getUri();
                        if (uri == null) {
                            Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                        } else {
                            String scheme = uri.getScheme();
                            if (!scheme.equals("content")) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                            } else {
                                AssetFileDescriptor openTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                                CharSequence coerceToText = itemAt.coerceToText(activity);
                                if (openTypedAssetFileDescriptor != null) {
                                    try {
                                        openTypedAssetFileDescriptor.close();
                                    } catch (IOException e6) {
                                        charSequence = coerceToText;
                                        e = e6;
                                        str = "Failed to close AssetFileDescriptor while trying to read text from URI.";
                                        Log.w("PlatformPlugin", str, e);
                                        return charSequence;
                                    }
                                }
                                charSequence = coerceToText;
                            }
                        }
                        return charSequence;
                    } catch (IOException e7) {
                        e = e7;
                        charSequence = text;
                    }
                } else {
                    return text;
                }
            } catch (IOException e8) {
                e = e8;
            }
        } catch (FileNotFoundException unused) {
            Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
            return null;
        } catch (SecurityException e9) {
            e = e9;
            str = "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview";
            Log.w("PlatformPlugin", str, e);
            return charSequence;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r7 = this;
            int r0 = r7.f2172a
            switch(r0) {
                case 25: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r7.f2173b
            java.lang.String[] r1 = (java.lang.String[]) r1
            int r1 = r1.length
            int r1 = r1 / 2
            r2 = 0
        L17:
            if (r2 >= r1) goto L4b
            int r3 = r2 * 2
            r4 = 0
            if (r3 < 0) goto L29
            java.lang.Object r5 = r7.f2173b
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r6 = r5.length
            if (r3 < r6) goto L26
            goto L29
        L26:
            r5 = r5[r3]
            goto L2a
        L29:
            r5 = r4
        L2a:
            r0.append(r5)
            java.lang.String r5 = ": "
            r0.append(r5)
            int r3 = r3 + 1
            if (r3 < 0) goto L40
            java.lang.Object r5 = r7.f2173b
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r6 = r5.length
            if (r3 < r6) goto L3e
            goto L40
        L3e:
            r4 = r5[r3]
        L40:
            r0.append(r4)
            java.lang.String r3 = "\n"
            r0.append(r3)
            int r2 = r2 + 1
            goto L17
        L4b:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.k.toString():java.lang.String");
    }

    public final void u(int i5) {
        io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) this.f2173b;
        if (i5 == 1) {
            fVar.f1650a.getWindow().getDecorView().playSoundEffect(0);
        } else {
            fVar.getClass();
        }
    }

    public final void v(int i5, i3.n nVar) {
        i3.p pVar;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2173b;
        jVar.d();
        jVar.f1628f = nVar;
        jVar.f1627e = new z1.q(io.flutter.plugin.editing.i.f1620d, i5);
        jVar.f1630h.e(jVar);
        q.w wVar = nVar.f1522j;
        if (wVar != null) {
            pVar = (i3.p) wVar.c;
        } else {
            pVar = null;
        }
        jVar.f1630h = new io.flutter.plugin.editing.f(jVar.f1624a, pVar);
        jVar.e(nVar);
        jVar.f1631i = true;
        if (((io.flutter.plugin.editing.i) jVar.f1627e.c) == io.flutter.plugin.editing.i.f1621e) {
            jVar.f1637o = false;
        }
        jVar.f1634l = null;
        jVar.f1630h.a(jVar);
    }

    public final void w(double d6, double d7, double[] dArr) {
        boolean z5;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2173b;
        jVar.getClass();
        double[] dArr2 = new double[4];
        if (dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d) {
            z5 = true;
        } else {
            z5 = false;
        }
        double d8 = dArr[12];
        double d9 = dArr[15];
        double d10 = d8 / d9;
        dArr2[1] = d10;
        dArr2[0] = d10;
        double d11 = dArr[13] / d9;
        dArr2[3] = d11;
        dArr2[2] = d11;
        x1.i iVar = new x1.i(jVar, z5, dArr, dArr2);
        iVar.a(d6, 0.0d);
        iVar.a(d6, d7);
        iVar.a(0.0d, d7);
        Float valueOf = Float.valueOf(jVar.f1624a.getContext().getResources().getDisplayMetrics().density);
        jVar.f1634l = new Rect((int) (dArr2[0] * valueOf.floatValue()), (int) (dArr2[2] * valueOf.floatValue()), (int) Math.ceil(dArr2[1] * valueOf.floatValue()), (int) Math.ceil(dArr2[3] * valueOf.floatValue()));
    }

    public final void x(i3.p pVar) {
        i3.p pVar2;
        int i5;
        int i6;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2173b;
        View view = jVar.f1624a;
        if (!jVar.f1631i && (pVar2 = jVar.f1636n) != null && (i5 = pVar2.f1529d) >= 0 && (i6 = pVar2.f1530e) > i5) {
            int i7 = i6 - i5;
            int i8 = pVar.f1530e;
            int i9 = pVar.f1529d;
            boolean z5 = true;
            if (i7 == i8 - i9) {
                int i10 = 0;
                while (true) {
                    if (i10 < i7) {
                        if (pVar2.f1527a.charAt(i10 + i5) != pVar.f1527a.charAt(i10 + i9)) {
                            break;
                        }
                        i10++;
                    } else {
                        z5 = false;
                        break;
                    }
                }
            }
            jVar.f1631i = z5;
        }
        jVar.f1636n = pVar;
        jVar.f1630h.f(pVar);
        if (jVar.f1631i) {
            jVar.f1625b.restartInput(view);
            jVar.f1631i = false;
        }
    }

    public final void y(int i5, boolean z5) {
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2173b;
        if (z5) {
            View view = jVar.f1624a;
            view.requestFocus();
            jVar.f1627e = new z1.q(io.flutter.plugin.editing.i.f1621e, i5);
            jVar.f1625b.restartInput(view);
            jVar.f1631i = false;
            return;
        }
        jVar.getClass();
        jVar.f1627e = new z1.q(io.flutter.plugin.editing.i.f1622f, i5);
        jVar.f1632j = null;
    }

    public final void z(ArrayList arrayList) {
        int i5;
        io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) this.f2173b;
        fVar.getClass();
        if (arrayList.size() == 0) {
            i5 = 5894;
        } else {
            i5 = 1798;
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            int ordinal = ((i3.f) arrayList.get(i6)).ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    i5 &= -515;
                }
            } else {
                i5 &= -5;
            }
        }
        fVar.f1653e = i5;
        fVar.b();
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [t2.b, java.lang.Object] */
    public k(int i5) {
        this.f2172a = i5;
        if (i5 == 7) {
            this.f2173b = new TreeMap();
        } else if (i5 == 8) {
            this.f2173b = com.google.protobuf.n.f712d;
        } else if (i5 == 11) {
            this.f2173b = new ArrayDeque();
        } else if (i5 == 13) {
            this.f2173b = z2.b.a().c;
        } else if (i5 != 22) {
            int i6 = Build.VERSION.SDK_INT;
            this.f2173b = i6 >= 30 ? new n() : i6 >= 29 ? new m() : new l();
        } else {
            ?? obj = new Object();
            obj.f2922b = 20;
            obj.c = t2.c.f2925l;
            obj.f2923d = 0.7d;
            obj.f2924e = 0.0d;
            this.f2173b = obj;
        }
    }

    public /* synthetic */ k(int i5, Object obj) {
        this.f2172a = i5;
        this.f2173b = obj;
    }

    public k(c3.b bVar) {
        this.f2172a = 18;
        this.f2173b = new q.w(bVar, "flutter/system", j3.k.f1841a, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj) {
        this(11);
        this.f2172a = 11;
    }

    public k(u0.a aVar) {
        this.f2172a = 3;
        if (aVar == null) {
            throw new NullPointerException("null reference");
        }
        this.f2173b = aVar;
    }

    public k(x1.b bVar) {
        this.f2172a = 25;
        ArrayList arrayList = bVar.f3397a;
        this.f2173b = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(x1.b bVar, int i5) {
        this(bVar);
        this.f2172a = 25;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(y3.i iVar) {
        this(24, iVar);
        this.f2172a = 24;
    }
}
