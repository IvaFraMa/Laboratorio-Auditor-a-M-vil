package androidx.lifecycle;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.protobuf.q0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m2.h2;
import m2.k2;
import org.json.JSONArray;
import org.json.JSONObject;
import s3.f2;
import s3.i2;
import s3.w1;
import x1.r0;
import x1.t0;
import z1.a1;
import z1.b1;
import z1.h1;
import z1.j1;
import z1.w0;
/* loaded from: classes.dex */
public class l0 implements h1, z1.l0, z1.b, z1.m0, j3.d {

    /* renamed from: a  reason: collision with root package name */
    public Object f280a;

    /* renamed from: b  reason: collision with root package name */
    public Object f281b;
    public Object c;

    public l0(int i5) {
        if (i5 == 28) {
            this.f281b = v3.c.f3155b;
        } else if (i5 != 29) {
            this.f280a = new ConcurrentLinkedQueue();
        } else {
            this.f280a = Collections.emptyList();
            this.f281b = v3.c.f3155b;
        }
    }

    public static ArrayList A(l0 l0Var, JSONArray jSONArray) {
        i3.f[] values;
        i3.f fVar;
        l0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            String string = jSONArray.getString(i5);
            for (i3.f fVar2 : i3.f.values()) {
                if (fVar2.c.equals(string)) {
                    int ordinal = fVar2.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            fVar = i3.f.f1477e;
                        }
                    } else {
                        fVar = i3.f.f1476d;
                    }
                    arrayList.add(fVar);
                }
            }
            throw new NoSuchFieldException(a2.l.m("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    public static int B(l0 l0Var, String str) {
        int[] e6;
        l0Var.getClass();
        for (int i5 : q.c0.e(4)) {
            if (a2.l.f(i5).equals(str)) {
                int d6 = q.c0.d(i5);
                if (d6 != 0) {
                    if (d6 != 1) {
                        if (d6 != 2) {
                            return 4;
                        }
                        return 3;
                    }
                    return 2;
                }
                return 1;
            }
        }
        throw new NoSuchFieldException(a2.l.m("No such SystemUiMode: ", str));
    }

    public static l1.k C(l0 l0Var, JSONObject jSONObject) {
        Integer num;
        i3.d dVar;
        Boolean bool;
        Integer num2;
        i3.d dVar2;
        Integer num3;
        l0Var.getClass();
        Boolean bool2 = null;
        if (!jSONObject.isNull("statusBarColor")) {
            num = Integer.valueOf(jSONObject.getInt("statusBarColor"));
        } else {
            num = null;
        }
        if (!jSONObject.isNull("statusBarIconBrightness")) {
            dVar = i3.d.a(jSONObject.getString("statusBarIconBrightness"));
        } else {
            dVar = null;
        }
        if (!jSONObject.isNull("systemStatusBarContrastEnforced")) {
            bool = Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced"));
        } else {
            bool = null;
        }
        if (!jSONObject.isNull("systemNavigationBarColor")) {
            num2 = Integer.valueOf(jSONObject.getInt("systemNavigationBarColor"));
        } else {
            num2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarIconBrightness")) {
            dVar2 = i3.d.a(jSONObject.getString("systemNavigationBarIconBrightness"));
        } else {
            dVar2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarDividerColor")) {
            num3 = Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor"));
        } else {
            num3 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarContrastEnforced")) {
            bool2 = Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced"));
        }
        return new l1.k(num, dVar, bool, num2, dVar2, num3, bool2);
    }

    public static HashMap G(String str, int i5, int i6, int i7, int i8) {
        HashMap hashMap = new HashMap();
        hashMap.put("text", str);
        hashMap.put("selectionBase", Integer.valueOf(i5));
        hashMap.put("selectionExtent", Integer.valueOf(i6));
        hashMap.put("composingBase", Integer.valueOf(i7));
        hashMap.put("composingExtent", Integer.valueOf(i8));
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int z(androidx.lifecycle.l0 r11, org.json.JSONArray r12) {
        /*
            r11.getClass()
            r11 = 0
            r0 = 0
            r1 = 0
            r2 = 0
        L7:
            int r3 = r12.length()
            r4 = 2
            r5 = 4
            r6 = 1
            if (r0 >= r3) goto L56
            java.lang.String r3 = r12.getString(r0)
            int[] r5 = q.c0.e(r5)
            int r7 = r5.length
            r8 = 0
        L1a:
            if (r8 >= r7) goto L4a
            r9 = r5[r8]
            java.lang.String r10 = a2.l.c(r9)
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L47
            int r3 = q.c0.d(r9)
            if (r3 == 0) goto L3f
            if (r3 == r6) goto L3c
            if (r3 == r4) goto L39
            r4 = 3
            if (r3 == r4) goto L36
            goto L41
        L36:
            r1 = r1 | 8
            goto L41
        L39:
            r1 = r1 | 2
            goto L41
        L3c:
            r1 = r1 | 4
            goto L41
        L3f:
            r1 = r1 | 1
        L41:
            if (r2 != 0) goto L44
            r2 = r1
        L44:
            int r0 = r0 + 1
            goto L7
        L47:
            int r8 = r8 + 1
            goto L1a
        L4a:
            java.lang.NoSuchFieldException r11 = new java.lang.NoSuchFieldException
            java.lang.String r12 = "No such DeviceOrientation: "
            java.lang.String r12 = a2.l.m(r12, r3)
            r11.<init>(r12)
            throw r11
        L56:
            if (r1 == 0) goto L79
            r12 = 8
            r0 = 9
            switch(r1) {
                case 2: goto L7a;
                case 3: goto L71;
                case 4: goto L6e;
                case 5: goto L6b;
                case 6: goto L71;
                case 7: goto L71;
                case 8: goto L68;
                case 9: goto L71;
                case 10: goto L65;
                case 11: goto L63;
                case 12: goto L71;
                case 13: goto L71;
                case 14: goto L71;
                case 15: goto L60;
                default: goto L5f;
            }
        L5f:
            goto L77
        L60:
            r11 = 13
            goto L7a
        L63:
            r11 = 2
            goto L7a
        L65:
            r11 = 11
            goto L7a
        L68:
            r11 = 8
            goto L7a
        L6b:
            r11 = 12
            goto L7a
        L6e:
            r11 = 9
            goto L7a
        L71:
            if (r2 == r4) goto L7a
            if (r2 == r5) goto L6e
            if (r2 == r12) goto L68
        L77:
            r11 = 1
            goto L7a
        L79:
            r11 = -1
        L7a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.l0.z(androidx.lifecycle.l0, org.json.JSONArray):int");
    }

    public final void D(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l0.j jVar = new l0.j(26);
            String G = z3.d.G((w1) it.next(), jVar);
            i2 i2Var = new i2((f.e) this.f281b, G);
            b1.z zVar = (b1.z) jVar.f1897b;
            zVar.getClass();
            zVar.c = new b1.c0(i2Var);
            ((Map) this.f280a).put(G, new f2(((z0.m) this.c).a((b1.z) jVar.f1897b)));
        }
    }

    public final void E(Object... objArr) {
        this.c = new a1(objArr);
    }

    public final synchronized Object F(e2.o oVar) {
        I();
        return oVar.apply((x1.a0) this.f281b);
    }

    public final b2.d H(int i5, byte[] bArr) {
        try {
            return new b2.d(i5, ((d2.x) ((l0.j) this.f281b).f1897b).c(k2.P(bArr)));
        } catch (q0 e6) {
            z3.d.q("Overlay failed to parse: %s", e6);
            throw null;
        }
    }

    public final synchronized void I() {
        if (((x1.a0) this.f281b) == null) {
            this.f281b = (x1.a0) ((e2.o) this.f280a).apply((e2.g) this.c);
        }
    }

    public final int J(e2.i iVar) {
        Cursor X = X();
        try {
            if (!X.moveToFirst()) {
                X.close();
                return 0;
            }
            iVar.accept(X);
            X.close();
            return 1;
        } catch (Throwable th) {
            if (X != null) {
                try {
                    X.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final Object K(e2.o oVar) {
        Cursor X = X();
        try {
            if (!X.moveToFirst()) {
                X.close();
                return null;
            }
            Object apply = oVar.apply(X);
            X.close();
            return apply;
        } catch (Throwable th) {
            if (X != null) {
                try {
                    X.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final int L(e2.i iVar) {
        Cursor X = X();
        int i5 = 0;
        while (X.moveToNext()) {
            try {
                i5++;
                iVar.accept(X);
            } catch (Throwable th) {
                if (X != null) {
                    try {
                        X.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        X.close();
        return i5;
    }

    public final i0 M(Class cls, String str) {
        h4.i.g(str, "key");
        m2.d0 d0Var = (m2.d0) this.f280a;
        d0Var.getClass();
        d0Var.getClass();
        throw null;
    }

    public final HashMap N(List list, a2.b bVar, int i5, p1.r rVar, com.google.protobuf.j jVar) {
        l1.p pVar = bVar.c.c;
        StringBuilder i6 = e2.s.i("SELECT contents, read_time_seconds, read_time_nanos, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) ", list.size(), " UNION ");
        i6.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        boolean z5 = true;
        Object[] objArr = new Object[(list.size() * 9) + 1];
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            a2.p pVar2 = (a2.p) it.next();
            String k5 = h4.i.k(pVar2);
            int i8 = i7 + 1;
            objArr[i7] = k5;
            int i9 = i7 + 2;
            StringBuilder sb = new StringBuilder(k5);
            int length = sb.length() - (z5 ? 1 : 0);
            char charAt = sb.charAt(length);
            Iterator it2 = it;
            if (charAt != z5) {
                z5 = false;
            }
            z3.d.x("successor may only operate on paths generated by encode", z5, new Object[0]);
            sb.setCharAt(length, (char) (charAt + 1));
            objArr[i8] = sb.toString();
            objArr[i9] = Integer.valueOf(pVar2.c.size() + 1);
            objArr[i7 + 3] = Long.valueOf(pVar.c);
            long j5 = pVar.c;
            objArr[i7 + 4] = Long.valueOf(j5);
            int i10 = pVar.f1943d;
            objArr[i7 + 5] = Integer.valueOf(i10);
            objArr[i7 + 6] = Long.valueOf(j5);
            int i11 = i7 + 8;
            objArr[i7 + 7] = Integer.valueOf(i10);
            i7 += 9;
            objArr[i11] = h4.i.k(bVar.f30d.c);
            it = it2;
            z5 = true;
        }
        objArr[i7] = Integer.valueOf(i5);
        e2.h hVar = new e2.h();
        HashMap hashMap = new HashMap();
        l0 x5 = ((b1) this.f280a).x(i6.toString());
        x5.E(objArr);
        Cursor X = x5.X();
        while (X.moveToNext()) {
            try {
                U(hVar, hashMap, X, rVar);
                if (jVar != null) {
                    jVar.f686a++;
                }
            } catch (Throwable th) {
                if (X != null) {
                    try {
                        X.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        X.close();
        hVar.a();
        return hashMap;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, n0.j] */
    public final boolean O(KeyEvent keyEvent) {
        if (((HashSet) this.f281b).remove(keyEvent)) {
            return false;
        }
        a3.f0[] f0VarArr = (a3.f0[]) this.f280a;
        if (f0VarArr.length > 0) {
            ?? obj = new Object();
            obj.f2073a = this;
            obj.c = f0VarArr.length;
            obj.f2074b = false;
            obj.f2075d = keyEvent;
            for (a3.f0 f0Var : f0VarArr) {
                f0Var.a(keyEvent, new a3.e0(obj));
            }
            return true;
        }
        R(keyEvent);
        return true;
    }

    public final void P(int i5) {
        q.w wVar = (q.w) this.f280a;
        if (wVar == null) {
            return;
        }
        wVar.d("viewFocused", Integer.valueOf(i5), null);
    }

    public final boolean Q(a2.i iVar) {
        if (((z1.d0) this.f281b).f4455h.f4466b.o(iVar)) {
            return true;
        }
        for (z1.c0 c0Var : ((z1.d0) this.f281b).f4452e.values()) {
            if (c0Var.m(iVar)) {
                return true;
            }
        }
        f.e eVar = (f.e) this.f280a;
        if (eVar != null && eVar.o(iVar)) {
            return true;
        }
        return false;
    }

    public final void R(KeyEvent keyEvent) {
        InputConnection inputConnection;
        boolean sendKeyEvent;
        Object obj = this.c;
        if (((a3.g0) obj) != null) {
            io.flutter.plugin.editing.j jVar = ((a3.w) ((a3.g0) obj)).f140k;
            if (jVar.f1625b.isAcceptingText() && (inputConnection = jVar.f1632j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.c) {
                    io.flutter.plugin.editing.c cVar = (io.flutter.plugin.editing.c) inputConnection;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            sendKeyEvent = cVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            sendKeyEvent = cVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            sendKeyEvent = cVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            sendKeyEvent = cVar.e(false, keyEvent.isShiftPressed());
                        } else {
                            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                                EditorInfo editorInfo = cVar.f1588e;
                                if ((editorInfo.inputType & 131072) == 0) {
                                    cVar.performEditorAction(editorInfo.imeOptions & 255);
                                    return;
                                }
                            }
                            io.flutter.plugin.editing.f fVar = cVar.f1587d;
                            int selectionStart = Selection.getSelectionStart(fVar);
                            int selectionEnd = Selection.getSelectionEnd(fVar);
                            int unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                int min = Math.min(selectionStart, selectionEnd);
                                int max = Math.max(selectionStart, selectionEnd);
                                cVar.beginBatchEdit();
                                if (min != max) {
                                    fVar.delete(min, max);
                                }
                                fVar.insert(min, (CharSequence) String.valueOf((char) unicodeChar));
                                int i5 = min + 1;
                                cVar.setSelection(i5, i5);
                                cVar.endBatchEdit();
                                return;
                            }
                        }
                    }
                } else {
                    sendKeyEvent = inputConnection.sendKeyEvent(keyEvent);
                }
                if (sendKeyEvent) {
                    return;
                }
            }
            ((HashSet) this.f281b).add(keyEvent);
            ((a3.w) ((a3.g0) this.c)).getRootView().dispatchKeyEvent(keyEvent);
            if (((HashSet) this.f281b).remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    public final synchronized void S(g0.i iVar) {
        I();
        iVar.accept((x1.a0) this.f281b);
    }

    public final void T(e2.h hVar, final Map map, Cursor cursor) {
        final byte[] blob = cursor.getBlob(0);
        final int i5 = cursor.getInt(1);
        Executor executor = hVar;
        if (cursor.isLast()) {
            executor = e2.m.f1089b;
        }
        executor.execute(new Runnable() { // from class: z1.n0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.lifecycle.l0 l0Var = androidx.lifecycle.l0.this;
                byte[] bArr = blob;
                int i6 = i5;
                Map map2 = map;
                b2.d H = l0Var.H(i6, bArr);
                synchronized (map2) {
                    map2.put(H.f404b.f409a, H);
                }
            }
        });
    }

    public final void U(e2.h hVar, final Map map, Cursor cursor, final e2.o oVar) {
        final byte[] blob = cursor.getBlob(0);
        final int i5 = cursor.getInt(1);
        final int i6 = cursor.getInt(2);
        Executor executor = hVar;
        if (cursor.isLast()) {
            executor = e2.m.f1089b;
        }
        executor.execute(new Runnable() { // from class: z1.c1
            @Override // java.lang.Runnable
            public final void run() {
                androidx.lifecycle.l0 l0Var = androidx.lifecycle.l0.this;
                byte[] bArr = blob;
                int i7 = i5;
                int i8 = i6;
                e2.o oVar2 = oVar;
                Map map2 = map;
                l0Var.getClass();
                try {
                    a2.n u5 = ((l0.j) l0Var.f281b).u(c2.b.F(bArr));
                    u5.f47e = new a2.q(new l1.p(i7, i8));
                    if (oVar2 == null || ((Boolean) oVar2.apply(u5)).booleanValue()) {
                        synchronized (map2) {
                            map2.put(u5.f45b, u5);
                        }
                    }
                } catch (com.google.protobuf.q0 e6) {
                    z3.d.q("MaybeDocument failed to parse: %s", e6);
                    throw null;
                }
            }
        });
    }

    public final void V(HashMap hashMap, e2.h hVar, a2.p pVar, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        r0 r0Var = new r0((b1) this.f280a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList((String) this.c, h4.i.k(pVar)), arrayList, ")");
        while (((Iterator) r0Var.f3521f).hasNext()) {
            Cursor X = r0Var.o().X();
            while (X.moveToNext()) {
                try {
                    T(hVar, hashMap, X);
                } catch (Throwable th) {
                    if (X != null) {
                        try {
                            X.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            X.close();
        }
    }

    public final o0.h0 W() {
        return new o0.h0(this, a2.m.f44e, false);
    }

    public final Cursor X() {
        Object obj = this.c;
        return ((SQLiteDatabase.CursorFactory) obj) != null ? ((SQLiteDatabase) this.f280a).rawQueryWithFactory((SQLiteDatabase.CursorFactory) obj, (String) this.f281b, null, null) : ((SQLiteDatabase) this.f280a).rawQuery((String) this.f281b, null);
    }

    public final synchronized f1.p Y() {
        f1.p c;
        I();
        c = ((x1.a0) this.f281b).c();
        ((e2.g) this.c).f1075a.c.setCorePoolSize(0);
        return c;
    }

    @Override // z1.h1
    public final void a() {
        this.f280a = ((e2.g) this.f281b).b(e2.f.f1073l, z1.g.f4472f, new b.a(7, this));
    }

    @Override // z1.m0
    public final void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        r1.d dVar = a2.h.f37a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            arrayList2.add(h4.i.k(iVar.c));
            dVar = dVar.l(iVar, a2.n.h(iVar, a2.q.f52d));
        }
        b1 b1Var = (b1) this.f280a;
        List emptyList = Collections.emptyList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList arrayList3 = new ArrayList(emptyList);
            for (int i5 = 0; it2.hasNext() && i5 < 900 - emptyList.size(); i5++) {
                arrayList3.add(it2.next());
            }
            Object[] array = arrayList3.toArray();
            b1Var.w("DELETE FROM remote_documents WHERE path IN (" + ((Object) e2.s.i("?", array.length, ", ")) + ")", array);
        }
        ((z1.h) this.c).o(dVar);
    }

    @Override // z1.b
    public final void c(int i5, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            a2.i iVar = (a2.i) entry.getKey();
            b2.h hVar = (b2.h) entry.getValue();
            Object[] objArr = {iVar};
            if (hVar != null) {
                a2.p pVar = iVar.c;
                String g5 = pVar.g(pVar.c.size() - 2);
                a2.p pVar2 = iVar.c;
                ((b1) this.f280a).w("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", (String) this.c, g5, h4.i.k((a2.p) pVar2.k()), pVar2.f(), Integer.valueOf(i5), ((d2.x) ((l0.j) this.f281b).f1897b).i(hVar).d());
            } else {
                throw new NullPointerException(String.format(Locale.US, "null value for key: %s", objArr));
            }
        }
    }

    @Override // z1.m0
    public final void d(z1.h hVar) {
        this.c = hVar;
    }

    @Override // z1.m0
    public final Map e(String str, a2.b bVar, int i5) {
        List<a2.p> c = ((z1.h) this.c).c(str);
        ArrayList arrayList = new ArrayList(c.size());
        for (a2.p pVar : c) {
            arrayList.add((a2.p) pVar.b(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.emptyMap();
        }
        if (arrayList.size() * 9 < 900) {
            return N(arrayList, bVar, i5, null, null);
        }
        HashMap hashMap = new HashMap();
        int i6 = 0;
        while (i6 < arrayList.size()) {
            int i7 = i6 + 100;
            hashMap.putAll(N(arrayList.subList(i6, Math.min(arrayList.size(), i7)), bVar, i5, null, null));
            i6 = i7;
        }
        z1.c cVar = a2.b.f29g;
        o.c cVar2 = e2.s.f1098a;
        if (hashMap.size() > i5) {
            ArrayList arrayList2 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList2, new a2.j(1, cVar));
            hashMap = new HashMap();
            for (int i8 = 0; i8 < i5; i8++) {
                hashMap.put(((Map.Entry) arrayList2.get(i8)).getKey(), ((Map.Entry) arrayList2.get(i8)).getValue());
            }
        }
        return hashMap;
    }

    @Override // z1.h1
    public final void f() {
        Object obj = this.f280a;
        if (((w0) obj) != null) {
            ((w0) obj).g();
        }
    }

    @Override // z1.b
    public final void g(int i5) {
        ((b1) this.f280a).w("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", (String) this.c, Integer.valueOf(i5));
    }

    @Override // z1.b
    public final b2.d h(a2.i iVar) {
        String k5 = h4.i.k((a2.p) iVar.c.k());
        String f6 = iVar.c.f();
        l0 x5 = ((b1) this.f280a).x("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?");
        x5.E((String) this.c, k5, f6);
        return (b2.d) x5.K(new p1.a(4, this));
    }

    @Override // j3.d
    public final void i(ByteBuffer byteBuffer, c3.f fVar) {
        ByteBuffer h5;
        j3.m e6 = ((j3.i) this.c).c.e(byteBuffer);
        if (e6.f1844b.equals("listen")) {
            j3.g gVar = new j3.g(this);
            if (((j3.g) ((AtomicReference) this.f281b).getAndSet(gVar)) != null) {
                try {
                    ((j3.h) this.f280a).b();
                } catch (RuntimeException e7) {
                    Log.e("EventChannel#" + ((j3.i) this.c).f1839b, "Failed to close existing event stream", e7);
                }
            }
            try {
                ((j3.h) this.f280a).a(gVar);
                fVar.a(((j3.i) this.c).c.d(null));
            } catch (RuntimeException e8) {
                ((AtomicReference) this.f281b).set(null);
                Log.e("EventChannel#" + ((j3.i) this.c).f1839b, "Failed to open event stream", e8);
                fVar.a(((j3.i) this.c).c.h("error", e8.getMessage(), null));
            }
        } else if (e6.f1844b.equals("cancel")) {
            if (((j3.g) ((AtomicReference) this.f281b).getAndSet(null)) != null) {
                try {
                    ((j3.h) this.f280a).b();
                    fVar.a(((j3.i) this.c).c.d(null));
                    return;
                } catch (RuntimeException e9) {
                    Log.e("EventChannel#" + ((j3.i) this.c).f1839b, "Failed to close event stream", e9);
                    h5 = ((j3.i) this.c).c.h("error", e9.getMessage(), null);
                }
            } else {
                h5 = ((j3.i) this.c).c.h("error", "No active stream to cancel", null);
            }
            fVar.a(h5);
        } else {
            fVar.a(null);
        }
    }

    @Override // z1.m0
    public final HashMap j(x1.i0 i0Var, a2.b bVar, Set set, com.google.protobuf.j jVar) {
        return N(Collections.singletonList(i0Var.f3442f), bVar, Integer.MAX_VALUE, new p1.r(i0Var, 3, set), jVar);
    }

    @Override // z1.l0
    public final void k(j1 j1Var) {
        z1.f0 f0Var = ((z1.d0) this.f281b).f4455h;
        Iterator it = f0Var.f4466b.D(j1Var.f4494b).iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                ((Set) this.c).add((a2.i) fVar.next());
            } else {
                f0Var.f4465a.remove(j1Var.f4493a);
                f0Var.f4466b.E(j1Var.f4494b);
                return;
            }
        }
    }

    @Override // z1.l0
    public final void l(a2.i iVar) {
        ((Set) this.c).add(iVar);
    }

    @Override // z1.b
    public final HashMap m(TreeSet treeSet) {
        boolean z5;
        if (treeSet.comparator() == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("getOverlays() requires natural order", z5, new Object[0]);
        HashMap hashMap = new HashMap();
        e2.h hVar = new e2.h();
        a2.p pVar = a2.p.f51d;
        ArrayList arrayList = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            if (!pVar.equals(iVar.d())) {
                V(hashMap, hVar, pVar, arrayList);
                pVar = iVar.d();
                arrayList.clear();
            }
            arrayList.add(iVar.c.f());
        }
        V(hashMap, hVar, pVar, arrayList);
        hVar.a();
        return hashMap;
    }

    @Override // z1.l0
    public final long n() {
        return -1L;
    }

    @Override // z1.l0
    public final void o(a2.i iVar) {
        ((Set) this.c).add(iVar);
    }

    @Override // z1.b
    public final HashMap p(a2.p pVar, int i5) {
        HashMap hashMap = new HashMap();
        e2.h hVar = new e2.h();
        l0 x5 = ((b1) this.f280a).x("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?");
        x5.E((String) this.c, h4.i.k(pVar), Integer.valueOf(i5));
        Cursor X = x5.X();
        while (X.moveToNext()) {
            try {
                T(hVar, hashMap, X);
            } catch (Throwable th) {
                if (X != null) {
                    try {
                        X.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        X.close();
        hVar.a();
        return hashMap;
    }

    @Override // z1.b
    public final HashMap q(int i5, int i6, String str) {
        final HashMap hashMap = new HashMap();
        final String[] strArr = new String[1];
        final String[] strArr2 = new String[1];
        final int[] iArr = new int[1];
        final e2.h hVar = new e2.h();
        l0 x5 = ((b1) this.f280a).x("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?");
        x5.E((String) this.c, str, Integer.valueOf(i5), Integer.valueOf(i6));
        x5.L(new e2.i() { // from class: z1.o0
            @Override // e2.i
            public final void accept(Object obj) {
                Cursor cursor = (Cursor) obj;
                androidx.lifecycle.l0 l0Var = androidx.lifecycle.l0.this;
                l0Var.getClass();
                iArr[0] = cursor.getInt(1);
                strArr[0] = cursor.getString(2);
                strArr2[0] = cursor.getString(3);
                l0Var.T(hVar, hashMap, cursor);
            }
        });
        if (strArr[0] == null) {
            return hashMap;
        }
        l0 x6 = ((b1) this.f280a).x("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String str2 = strArr[0];
        x6.E((String) this.c, str, str2, str2, strArr2[0], Integer.valueOf(iArr[0]));
        Cursor X = x6.X();
        while (X.moveToNext()) {
            try {
                T(hVar, hashMap, X);
            } catch (Throwable th) {
                if (X != null) {
                    try {
                        X.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        X.close();
        hVar.a();
        return hashMap;
    }

    @Override // z1.l0
    public final void r() {
        f.e eVar = ((z1.d0) this.f281b).f4457j;
        ArrayList arrayList = new ArrayList();
        for (a2.i iVar : (Set) this.c) {
            if (!Q(iVar)) {
                arrayList.add(iVar);
            }
        }
        eVar.b(arrayList);
        this.c = null;
    }

    @Override // z1.m0
    public final void s(a2.n nVar, a2.q qVar) {
        z3.d.x("Cannot add document to the RemoteDocumentCache with a read time of zero", !qVar.equals(a2.q.f52d), new Object[0]);
        c2.b y5 = ((l0.j) this.f281b).y(nVar);
        a2.i iVar = nVar.f45b;
        l1.p pVar = qVar.c;
        ((b1) this.f280a).w("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, contents) VALUES (?, ?, ?, ?, ?)", h4.i.k(iVar.c), Integer.valueOf(iVar.c.c.size()), Long.valueOf(pVar.c), Integer.valueOf(pVar.f1943d), y5.d());
        ((z1.h) this.c).f(iVar.d());
    }

    @Override // z1.l0
    public final void t(a2.i iVar) {
        if (Q(iVar)) {
            ((Set) this.c).remove(iVar);
        } else {
            ((Set) this.c).add(iVar);
        }
    }

    @Override // z1.l0
    public final void u() {
        this.c = new HashSet();
    }

    @Override // z1.l0
    public final void v(a2.i iVar) {
        ((Set) this.c).remove(iVar);
    }

    @Override // z1.m0
    public final HashMap w(Iterable iterable) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            arrayList.add(h4.i.k(iVar.c));
            hashMap.put(iVar, a2.n.g(iVar));
        }
        r0 r0Var = new r0((b1) this.f280a, arrayList);
        e2.h hVar = new e2.h();
        while (((Iterator) r0Var.f3521f).hasNext()) {
            r0Var.o().L(new z1.r0(this, hVar, hashMap, 2));
        }
        hVar.a();
        return hashMap;
    }

    @Override // z1.m0
    public final a2.n x(a2.i iVar) {
        return (a2.n) w(Collections.singletonList(iVar)).get(iVar);
    }

    @Override // z1.l0
    public final void y(f.e eVar) {
        this.f280a = eVar;
    }

    public l0(c3.b bVar, int i5) {
        j3.k kVar = j3.k.f1842b;
        switch (i5) {
            case 13:
                o.a0 a0Var = new o.a0(13, this);
                this.c = a0Var;
                q.w wVar = new q.w(bVar, "flutter/mousecursor", j3.s.f1847b, null);
                this.f280a = wVar;
                wVar.j(a0Var);
                return;
            case 14:
                o.k kVar2 = new o.k(16, this);
                this.c = kVar2;
                q.w wVar2 = new q.w(bVar, "flutter/platform", kVar, null);
                this.f280a = wVar2;
                wVar2.j(kVar2);
                return;
            case 15:
                o.a0 a0Var2 = new o.a0(14, this);
                this.c = a0Var2;
                q.w wVar3 = new q.w(bVar, "flutter/platform_views", j3.s.f1847b, null);
                this.f280a = wVar3;
                wVar3.j(a0Var2);
                return;
            case 16:
                o.a0 a0Var3 = new o.a0(15, this);
                this.c = a0Var3;
                q.w wVar4 = new q.w(bVar, "flutter/scribe", kVar, null);
                this.f280a = wVar4;
                wVar4.j(a0Var3);
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
            default:
                o.k kVar3 = new o.k(15, this);
                this.c = kVar3;
                q.w wVar5 = new q.w(bVar, "flutter/localization", kVar, null);
                this.f280a = wVar5;
                wVar5.j(kVar3);
                return;
            case 19:
                l0.j jVar = new l0.j(21, this);
                this.c = jVar;
                q.w wVar6 = new q.w(bVar, "flutter/spellcheck", j3.s.f1847b, null);
                this.f280a = wVar6;
                wVar6.j(jVar);
                return;
            case 20:
                o.a0 a0Var4 = new o.a0(16, this);
                this.c = a0Var4;
                q.w wVar7 = new q.w(bVar, "flutter/textinput", kVar, null);
                this.f280a = wVar7;
                wVar7.j(a0Var4);
                return;
        }
    }

    public l0(j3.i iVar, j3.h hVar) {
        this.c = iVar;
        this.f281b = new AtomicReference(null);
        this.f280a = hVar;
    }

    public /* synthetic */ l0(Object obj, Object obj2) {
        this.f280a = obj;
        this.f281b = obj2;
    }

    public l0(m2.d0 d0Var, j0 j0Var, s.b bVar) {
        h4.i.g(d0Var, "store");
        h4.i.g(bVar, "defaultCreationExtras");
        this.f280a = d0Var;
        this.f281b = j0Var;
        this.c = bVar;
    }

    public l0(q0.b bVar, a.a aVar) {
        this.c = "ClientTelemetry.API";
        this.f280a = bVar;
        this.f281b = aVar;
    }

    public l0(t0 t0Var) {
        this.f280a = t0Var;
        this.f281b = new HashSet();
        this.c = new ArrayList();
    }
}
