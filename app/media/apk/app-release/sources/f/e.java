package f;

import a2.i;
import a2.l;
import a2.q;
import a3.d0;
import a3.h0;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.lifecycle.l0;
import b1.z;
import com.example.proyectomovilesii.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.e2;
import com.google.protobuf.f2;
import com.google.protobuf.m;
import d2.x;
import j3.n;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import l0.j;
import l1.p;
import m2.g2;
import m2.h2;
import m2.k0;
import m2.u1;
import m2.z1;
import n0.k;
import org.json.JSONArray;
import org.json.JSONObject;
import p1.r;
import q.c0;
import q.o;
import q.v;
import q.w;
import r1.f;
import r1.g;
import u1.f0;
import u1.n1;
import u1.o0;
import x1.i0;
import z1.a1;
import z1.b1;
import z1.d1;
import z1.h;
import z1.m0;
/* loaded from: classes.dex */
public final class e implements f1.d, m0, z1.a, n, j3.c, j3.d {

    /* renamed from: d  reason: collision with root package name */
    public static h0 f1220d;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1221a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1222b;
    public Object c;

    public e() {
        l0.d dVar = l0.d.f1891d;
        this.f1221a = 10;
        this.f1222b = new SparseIntArray();
        this.c = dVar;
    }

    public final h2 A(JSONObject jSONObject) {
        g2 S = h2.S();
        if (jSONObject.has("nullValue")) {
            S.d();
            h2.C((h2) S.f671d);
        } else if (jSONObject.has("booleanValue")) {
            boolean optBoolean = jSONObject.optBoolean("booleanValue", false);
            S.d();
            h2.D((h2) S.f671d, optBoolean);
        } else if (jSONObject.has("integerValue")) {
            S.h(jSONObject.optLong("integerValue"));
        } else if (jSONObject.has("doubleValue")) {
            S.g(jSONObject.optDouble("doubleValue"));
        } else if (jSONObject.has("timestampValue")) {
            p z5 = z(jSONObject.get("timestampValue"));
            e2 A = f2.A();
            A.f(z5.c);
            A.d();
            f2.w((f2) A.f671d, z5.f1943d);
            S.l(A);
        } else if (jSONObject.has("stringValue")) {
            S.k(jSONObject.optString("stringValue", ""));
        } else if (jSONObject.has("bytesValue")) {
            byte[] decode = Base64.decode(jSONObject.getString("bytesValue"), 0);
            m mVar = com.google.protobuf.n.f712d;
            m k5 = com.google.protobuf.n.k(decode, 0, decode.length);
            S.d();
            h2.x((h2) S.f671d, k5);
        } else if (jSONObject.has("referenceValue")) {
            String string = jSONObject.getString("referenceValue");
            S.d();
            h2.y((h2) S.f671d, string);
        } else if (jSONObject.has("geoPointValue")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("geoPointValue");
            y2.a A2 = y2.b.A();
            double optDouble = jSONObject2.optDouble("latitude");
            A2.d();
            y2.b.v((y2.b) A2.f671d, optDouble);
            double optDouble2 = jSONObject2.optDouble("longitude");
            A2.d();
            y2.b.w((y2.b) A2.f671d, optDouble2);
            S.d();
            h2.z((h2) S.f671d, (y2.b) A2.b());
        } else if (jSONObject.has("arrayValue")) {
            r(S, jSONObject.getJSONObject("arrayValue").optJSONArray("values"));
        } else if (jSONObject.has("mapValue")) {
            u(S, jSONObject.getJSONObject("mapValue").optJSONObject("fields"));
        } else {
            throw new IllegalArgumentException("Unexpected value type: " + jSONObject);
        }
        return (h2) S.b();
    }

    public final String B(String str) {
        int identifier = ((Resources) this.f1222b).getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return ((Resources) this.f1222b).getString(identifier);
    }

    public final void C(String[] strArr, d1 d1Var) {
        StringBuilder sb;
        String str;
        String o5 = l.o(new StringBuilder("["), TextUtils.join(", ", strArr), "]");
        boolean z5 = false;
        for (int i5 = 0; i5 < strArr.length; i5++) {
            String str2 = strArr[i5];
            boolean H = H(str2);
            if (i5 == 0) {
                z5 = H;
            } else if (H != z5) {
                String n5 = l.n("Expected all of ", o5, " to either exist or not, but ");
                if (z5) {
                    sb = new StringBuilder();
                    sb.append(n5);
                    sb.append(strArr[0]);
                    sb.append(" exists and ");
                    sb.append(str2);
                    str = " does not";
                } else {
                    sb = new StringBuilder();
                    sb.append(n5);
                    sb.append(strArr[0]);
                    sb.append(" does not exist and ");
                    sb.append(str2);
                    str = " does";
                }
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
        }
        if (!z5) {
            d1Var.run();
        } else {
            z3.d.p(1, "SQLiteSchema", l.n("Skipping migration because all of ", o5, " already exist"), new Object[0]);
        }
    }

    public final g D(int i5) {
        f g5 = ((g) this.c).g(new z1.d(i5, i.b()));
        g gVar = i.f39e;
        while (g5.hasNext()) {
            z1.d dVar = (z1.d) g5.next();
            if (dVar.f4450b != i5) {
                break;
            }
            gVar = gVar.f(dVar.f4449a);
        }
        return gVar;
    }

    public final g E(int i5) {
        f g5 = ((g) this.c).g(new z1.d(i5, i.b()));
        g gVar = i.f39e;
        while (g5.hasNext()) {
            z1.d dVar = (z1.d) g5.next();
            if (dVar.f4450b != i5) {
                break;
            }
            gVar = gVar.f(dVar.f4449a);
            this.f1222b = ((g) this.f1222b).h(dVar);
            this.c = ((g) this.c).h(dVar);
        }
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(int r19) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.e.F(int):void");
    }

    public final boolean G(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((SQLiteDatabase) this.f1222b).rawQuery("PRAGMA table_info(" + str + ")", null);
            int columnIndex = cursor.getColumnIndex("name");
            while (cursor.moveToNext()) {
                arrayList.add(cursor.getString(columnIndex));
            }
            cursor.close();
            if (arrayList.indexOf(str2) != -1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean H(String str) {
        Cursor rawQueryWithFactory = ((SQLiteDatabase) this.f1222b).rawQueryWithFactory(new a1(new Object[]{str}), "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?", null, null);
        try {
            boolean z5 = !rawQueryWithFactory.moveToFirst();
            rawQueryWithFactory.close();
            return !z5;
        } catch (Throwable th) {
            if (rawQueryWithFactory != null) {
                try {
                    rawQueryWithFactory.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void I() {
        ((n0.l) ((o) this.c).f2480e).getClass();
        throw null;
    }

    public final int J(Context context, com.google.android.gms.common.internal.a aVar) {
        t0.a.k(context);
        t0.a.k(aVar);
        int h5 = aVar.h();
        int i5 = ((SparseIntArray) this.f1222b).get(h5, -1);
        if (i5 == -1) {
            i5 = 0;
            int i6 = 0;
            while (true) {
                if (i6 < ((SparseIntArray) this.f1222b).size()) {
                    int keyAt = ((SparseIntArray) this.f1222b).keyAt(i6);
                    if (keyAt > h5 && ((SparseIntArray) this.f1222b).get(keyAt) == 0) {
                        break;
                    }
                    i6++;
                } else {
                    i5 = -1;
                    break;
                }
            }
            if (i5 == -1) {
                i5 = ((l0.e) this.c).b(context, h5);
            }
            ((SparseIntArray) this.f1222b).put(h5, i5);
        }
        return i5;
    }

    @Override // z1.a
    public final void a(w1.e eVar) {
        q qVar = eVar.c;
        ((b1) this.f1222b).w("INSERT OR REPLACE INTO bundles (bundle_id, schema_version, create_time_seconds, create_time_nanos, total_documents, total_bytes) VALUES (?, ?, ?, ?, ?, ?)", eVar.f3354a, Integer.valueOf(eVar.f3355b), Long.valueOf(qVar.c.c), Integer.valueOf(qVar.c.f1943d), Integer.valueOf(eVar.f3356d), Long.valueOf(eVar.f3357e));
    }

    @Override // z1.m0
    public final void b(ArrayList arrayList) {
        boolean z5;
        if (((h) this.c) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("setIndexManager() not called", z5, new Object[0]);
        r1.d dVar = a2.h.f37a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            this.f1222b = ((r1.d) this.f1222b).n(iVar);
            dVar = dVar.l(iVar, a2.n.h(iVar, q.f52d));
        }
        ((h) this.c).o(dVar);
    }

    @Override // f1.d
    public final void c(f1.h hVar) {
        ((k) this.c).f2077b.remove((f1.i) this.f1222b);
    }

    @Override // z1.m0
    public final void d(h hVar) {
        this.c = hVar;
    }

    @Override // z1.m0
    public final Map e(String str, a2.b bVar, int i5) {
        throw new UnsupportedOperationException("getAll(String, IndexOffset, int) is not supported.");
    }

    @Override // z1.a
    public final void f(w1.i iVar) {
        l2.b bVar;
        w1.h hVar = iVar.f3369b;
        z1 j5 = ((x) ((j) this.c).f1897b).j(hVar.f3366a);
        l2.a B = l2.c.B();
        if (c0.b(hVar.f3367b, 1)) {
            bVar = l2.b.f1944d;
        } else {
            bVar = l2.b.f1945e;
        }
        B.d();
        l2.c.x((l2.c) B.f671d, bVar);
        String y5 = j5.y();
        B.d();
        l2.c.v((l2.c) B.f671d, y5);
        u1 z5 = j5.z();
        B.d();
        l2.c.w((l2.c) B.f671d, z5);
        q qVar = iVar.c;
        ((b1) this.f1222b).w("INSERT OR REPLACE INTO named_queries (name, read_time_seconds, read_time_nanos, bundled_query_proto) VALUES (?, ?, ?, ?)", iVar.f3368a, Long.valueOf(qVar.c.c), Integer.valueOf(qVar.c.f1943d), ((l2.c) B.b()).d());
    }

    @Override // z1.a
    public final w1.e g(String str) {
        l0 x5 = ((b1) this.f1222b).x("SELECT schema_version, create_time_seconds, create_time_nanos, total_documents,  total_bytes FROM bundles WHERE bundle_id = ?");
        x5.E(str);
        return (w1.e) x5.K(new f0(str, 1));
    }

    @Override // z1.a
    public final w1.i h(String str) {
        l0 x5 = ((b1) this.f1222b).x("SELECT read_time_seconds, read_time_nanos, bundled_query_proto FROM named_queries WHERE name = ?");
        x5.E(str);
        return (w1.i) x5.K(new r(this, 2, str));
    }

    @Override // j3.d
    public final void i(ByteBuffer byteBuffer, c3.f fVar) {
        try {
            ((j3.b) this.f1222b).m(((j3.l) ((w) this.c).c).a(byteBuffer), new e(this, fVar, 24));
        } catch (RuntimeException e6) {
            Log.e("BasicMessageChannel#" + ((String) ((w) this.c).f2502b), "Failed to handle message", e6);
            fVar.a(null);
        }
    }

    @Override // z1.m0
    public final HashMap j(i0 i0Var, a2.b bVar, Set set, com.google.protobuf.j jVar) {
        HashMap hashMap = new HashMap();
        Iterator m5 = ((r1.d) this.f1222b).m(new i((a2.p) i0Var.f3442f.b("")));
        while (m5.hasNext()) {
            Map.Entry entry = (Map.Entry) m5.next();
            a2.g gVar = (a2.g) entry.getValue();
            i iVar = (i) entry.getKey();
            a2.p pVar = iVar.c;
            a2.p pVar2 = i0Var.f3442f;
            if (!pVar2.i(pVar)) {
                break;
            } else if (iVar.c.c.size() <= pVar2.c.size() + 1 && a2.b.b(gVar).compareTo(bVar) > 0) {
                a2.n nVar = (a2.n) gVar;
                i iVar2 = nVar.f45b;
                if (set.contains(iVar2) || i0Var.g(gVar)) {
                    hashMap.put(iVar2, nVar.f());
                }
            }
        }
        return hashMap;
    }

    @Override // j3.c
    public final void k(Object obj) {
        switch (this.f1221a) {
            case 23:
                ((ConcurrentLinkedQueue) ((l0) this.c).f280a).remove((i3.l) this.f1222b);
                if (!((ConcurrentLinkedQueue) ((l0) this.c).f280a).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(((i3.l) this.f1222b).f1510a));
                    return;
                }
                return;
            default:
                ((j3.e) this.f1222b).a(((j3.l) ((w) ((e) this.c).c).c).c(obj));
                return;
        }
    }

    public final void l(Object obj, String str) {
        String valueOf = String.valueOf(obj);
        ((List) this.f1222b).add(str + "=" + valueOf);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [b1.a0, t2.c, java.lang.Object] */
    public final void m(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = ((s3.d1) it.next()).f2675a;
            if (map != null) {
                o.k kVar = new o.k(22);
                String B = z3.d.B(map, kVar);
                t2.b bVar = (t2.b) kVar.f2173b;
                if (bVar.f2921a != null) {
                    ?? obj = new Object();
                    obj.c = bVar.f2921a;
                    int i5 = bVar.f2922b;
                    obj.f2928e = i5;
                    obj.f2929f = bVar.c;
                    obj.f2932i = bVar.f2923d;
                    obj.f2934k = bVar.f2924e;
                    obj.f2931h = t2.c.b(i5, i5 / 3.0d);
                    obj.d(obj.f2929f);
                    obj.e(obj.c);
                    z zVar = new z();
                    zVar.c = new b1.c0(obj);
                    ((Map) this.f1222b).put(B, new s3.q(obj, ((z0.m) this.c).a(zVar)));
                } else {
                    throw new IllegalStateException("No input data: you must use either .data or .weightedData before building");
                }
            }
        }
    }

    @Override // j3.n
    public final void n(j3.m mVar, i3.j jVar) {
        if (((l0) ((l0) this.c).f281b) != null) {
            String str = mVar.f1844b;
            str.getClass();
            if (!str.equals("getKeyboardState")) {
                jVar.b();
                return;
            }
            try {
                this.f1222b = Collections.unmodifiableMap(((d0) ((a3.f0[]) ((l0) ((l0) this.c).f281b).f280a)[0]).f84b);
            } catch (IllegalStateException e6) {
                jVar.a("error", e6.getMessage(), null);
            }
        }
        jVar.c((Map) this.f1222b);
    }

    public final boolean o(i iVar) {
        f g5 = ((g) this.f1222b).g(new z1.d(0, iVar));
        if (!g5.hasNext()) {
            return false;
        }
        return ((z1.d) g5.next()).f4449a.equals(iVar);
    }

    public final HashMap p(Map map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            hashMap.put((String) entry.getKey(), q((h2) entry.getValue()));
        }
        return hashMap;
    }

    public final Object q(h2 h2Var) {
        h2 A;
        boolean z5;
        switch (a2.r.l(h2Var)) {
            case 0:
                return null;
            case 1:
                return Boolean.valueOf(h2Var.H());
            case 2:
                if (c0.b(h2Var.R(), 3)) {
                    return Long.valueOf(h2Var.M());
                }
                return Double.valueOf(h2Var.K());
            case 3:
                f2 Q = h2Var.Q();
                return new p(Q.z(), Q.y());
            case 4:
                int ordinal = ((u1.p) this.c).ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2 || (A = t0.a.A(h2Var)) == null) {
                        return null;
                    }
                    return q(A);
                }
                f2 z6 = t0.a.z(h2Var);
                return new p(z6.z(), z6.y());
            case 5:
                return h2Var.P();
            case 6:
                com.google.protobuf.n I = h2Var.I();
                z3.d.j(I, "Provided ByteString must not be null.");
                return new u1.g(I);
            case 7:
                a2.p l5 = a2.p.l(h2Var.O());
                if (l5.c.size() > 3 && l5.g(0).equals("projects") && l5.g(2).equals("databases")) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Tried to parse an invalid resource name: %s", z5, l5);
                String g5 = l5.g(1);
                String g6 = l5.g(3);
                a2.f fVar = new a2.f(g5, g6);
                i c = i.c(h2Var.O());
                a2.f fVar2 = ((FirebaseFirestore) this.f1222b).c;
                if (!fVar.equals(fVar2)) {
                    z3.d.p(2, "DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", c.c, g5, g6, fVar2.c, fVar2.f35d);
                }
                return new u1.o(c, (FirebaseFirestore) this.f1222b);
            case 8:
                return new o0(h2Var.L().y(), h2Var.L().z());
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                m2.e G = h2Var.G();
                ArrayList arrayList = new ArrayList(G.A());
                for (h2 h2Var2 : G.a()) {
                    arrayList.add(q(h2Var2));
                }
                return arrayList;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                List a6 = ((h2) h2Var.N().y().get("value")).G().a();
                double[] dArr = new double[a6.size()];
                for (int i5 = 0; i5 < a6.size(); i5++) {
                    dArr[i5] = ((h2) a6.get(i5)).K();
                }
                return new n1(dArr);
            case 11:
                return p(h2Var.N().y());
            default:
                z3.d.q("Unknown value type: ".concat(l.B(h2Var.R())), new Object[0]);
                throw null;
        }
    }

    public final void r(g2 g2Var, JSONArray jSONArray) {
        m2.d B = m2.e.B();
        if (jSONArray != null) {
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                h2 A = A(jSONArray.getJSONObject(i5));
                B.d();
                m2.e.v((m2.e) B.f671d, A);
            }
        }
        g2Var.f(B);
    }

    @Override // z1.m0
    public final void s(a2.n nVar, q qVar) {
        boolean z5;
        if (((h) this.c) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("setIndexManager() not called", z5, new Object[0]);
        z3.d.x("Cannot add document to the RemoteDocumentCache with a read time of zero", !qVar.equals(q.f52d), new Object[0]);
        a2.n f6 = nVar.f();
        f6.f47e = qVar;
        i iVar = nVar.f45b;
        this.f1222b = ((r1.d) this.f1222b).l(iVar, f6);
        ((h) this.c).f(iVar.d());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
        if (r9.equals("IS_NAN") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(java.util.ArrayList r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.e.t(java.util.ArrayList, org.json.JSONObject):void");
    }

    public final String toString() {
        switch (this.f1221a) {
            case 8:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                int size = ((List) this.f1222b).size();
                for (int i5 = 0; i5 < size; i5++) {
                    sb.append((String) ((List) this.f1222b).get(i5));
                    if (i5 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(g2 g2Var, JSONObject jSONObject) {
        m2.i0 B = k0.B();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                B.f(A(jSONObject.getJSONObject(next)), next);
            }
        }
        g2Var.i(B);
    }

    public final a2.p v(String str) {
        a2.p l5 = a2.p.l(str);
        x xVar = (x) this.c;
        xVar.getClass();
        if (x.n(l5)) {
            String g5 = l5.g(1);
            a2.f fVar = xVar.f996a;
            if (g5.equals(fVar.c) && l5.g(3).equals(fVar.f35d)) {
                return (a2.p) l5.j();
            }
        }
        throw new IllegalArgumentException("Resource name is not valid for current instance: ".concat(str));
    }

    @Override // z1.m0
    public final HashMap w(Iterable iterable) {
        HashMap hashMap = new HashMap();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            hashMap.put(iVar, x(iVar));
        }
        return hashMap;
    }

    @Override // z1.m0
    public final a2.n x(i iVar) {
        a2.g gVar = (a2.g) ((r1.d) this.f1222b).g(iVar);
        return gVar != null ? ((a2.n) gVar).f() : a2.n.g(iVar);
    }

    public final ArrayList y(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray != null) {
            for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                arrayList.add(A(optJSONArray.getJSONObject(i5)));
            }
        }
        return arrayList;
    }

    public final p z(Object obj) {
        int i5;
        if (obj instanceof String) {
            String str = (String) obj;
            try {
                int indexOf = str.indexOf(84);
                if (indexOf != -1) {
                    int indexOf2 = str.indexOf(90, indexOf);
                    if (indexOf2 == -1) {
                        indexOf2 = str.indexOf(43, indexOf);
                    }
                    if (indexOf2 == -1) {
                        indexOf2 = str.indexOf(45, indexOf);
                    }
                    if (indexOf2 != -1) {
                        String substring = str.substring(0, indexOf2);
                        String str2 = "";
                        int indexOf3 = substring.indexOf(46);
                        if (indexOf3 != -1) {
                            String substring2 = substring.substring(0, indexOf3);
                            str2 = substring.substring(indexOf3 + 1);
                            substring = substring2;
                        }
                        long time = ((SimpleDateFormat) this.f1222b).parse(substring).getTime() / 1000;
                        if (str2.isEmpty()) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i6 = 0; i6 < 9; i6++) {
                                i5 *= 10;
                                if (i6 < str2.length()) {
                                    if (str2.charAt(i6) >= '0' && str2.charAt(i6) <= '9') {
                                        i5 = (str2.charAt(i6) - '0') + i5;
                                    } else {
                                        throw new IllegalArgumentException("Invalid nanoseconds: ".concat(str2));
                                    }
                                }
                            }
                        }
                        if (str.charAt(indexOf2) == 'Z') {
                            if (str.length() != indexOf2 + 1) {
                                throw new IllegalArgumentException("Invalid timestamp: Invalid trailing data \"" + str.substring(indexOf2) + "\"");
                            }
                        } else {
                            String substring3 = str.substring(indexOf2 + 1);
                            int indexOf4 = substring3.indexOf(58);
                            if (indexOf4 != -1) {
                                String substring4 = substring3.substring(0, indexOf4);
                                long parseLong = (Long.parseLong(substring3.substring(indexOf4 + 1)) + (Long.parseLong(substring4) * 60)) * 60;
                                if (str.charAt(indexOf2) == '+') {
                                    time -= parseLong;
                                } else {
                                    time += parseLong;
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid offset value: ".concat(substring3));
                            }
                        }
                        return new p(time, i5);
                    }
                    throw new IllegalArgumentException("Invalid timestamp: Missing valid timezone offset: ".concat(str));
                }
                throw new IllegalArgumentException("Invalid timestamp: ".concat(str));
            } catch (ParseException e6) {
                throw new IllegalArgumentException("Failed to parse timestamp", e6);
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            return new p(jSONObject.optLong("seconds"), jSONObject.optInt("nanos"));
        } else {
            throw new IllegalArgumentException("Timestamps must be either ISO 8601-formatted strings or JSON objects");
        }
    }

    public e(int i5) {
        this.f1221a = i5;
        if (i5 == 15) {
            this.f1222b = a2.h.f37a;
        } else if (i5 == 17) {
            this.f1222b = new g(Collections.emptyList(), z1.d.c);
            this.c = new g(Collections.emptyList(), z1.d.f4448d);
        } else if (i5 == 28) {
            this.f1222b = new HashMap();
        } else {
            this.f1222b = new ReentrantLock();
            this.c = new LinkedHashMap();
        }
    }

    public e(a3.w wVar, l0 l0Var) {
        this.f1221a = 26;
        this.f1222b = wVar;
        this.c = l0Var;
        l0Var.f281b = new j(23, this);
    }

    public e(Context context) {
        this.f1221a = 9;
        t0.a.k(context);
        Resources resources = context.getResources();
        this.f1222b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public e(l0 l0Var) {
        this.f1221a = 22;
        this.c = l0Var;
        this.f1222b = new HashMap();
    }

    public e(x xVar) {
        this.f1221a = 12;
        this.c = xVar;
        this.f1222b = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        ((SimpleDateFormat) this.f1222b).setCalendar(gregorianCalendar);
    }

    public e(j3.f fVar, String str) {
        this.f1221a = 29;
        this.f1222b = fVar;
        this.c = str.isEmpty() ? "" : ".".concat(str);
    }

    public /* synthetic */ e(Object obj) {
        this.f1221a = 8;
        t0.a.k(obj);
        this.c = obj;
        this.f1222b = new ArrayList();
    }

    public /* synthetic */ e(Object obj, int i5, Object obj2) {
        this.f1221a = i5;
        this.f1222b = obj;
        this.c = obj2;
    }

    public /* synthetic */ e(Object obj, Object obj2, int i5) {
        this.f1221a = i5;
        this.c = obj;
        this.f1222b = obj2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(HashMap hashMap, HashSet hashSet) {
        this(hashMap, 14, hashSet);
        this.f1221a = 14;
    }

    public e(o oVar, AlertDialog alertDialog) {
        this.f1221a = 7;
        this.c = oVar;
        this.f1222b = alertDialog;
    }

    public e(v vVar) {
        this.f1221a = 2;
        h4.i.g(vVar, "fragmentManager");
        this.f1222b = vVar;
        this.c = new CopyOnWriteArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(w wVar, j3.b bVar) {
        this(wVar, bVar, 25);
        this.f1221a = 25;
    }
}
