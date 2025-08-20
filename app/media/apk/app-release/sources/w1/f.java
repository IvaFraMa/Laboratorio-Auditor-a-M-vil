package w1;

import a2.l;
import a2.m;
import a2.n;
import a2.o;
import a2.p;
import a2.q;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import m2.g2;
import m2.h2;
import org.json.JSONArray;
import org.json.JSONObject;
import x1.g0;
import x1.i0;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f3358f = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final f.e f3359a;

    /* renamed from: b  reason: collision with root package name */
    public final InputStream f3360b;
    public e c;

    /* renamed from: d  reason: collision with root package name */
    public final ByteBuffer f3361d;

    /* renamed from: e  reason: collision with root package name */
    public long f3362e;

    public f(f.e eVar, InputStream inputStream) {
        this.f3359a = eVar;
        this.f3360b = inputStream;
        new InputStreamReader(inputStream);
        ByteBuffer allocate = ByteBuffer.allocate(1024);
        this.f3361d = allocate;
        allocate.flip();
    }

    public final void a(String str) {
        this.f3360b.close();
        throw new IllegalArgumentException(l.m("Invalid bundle: ", str));
    }

    public final boolean b() {
        ByteBuffer byteBuffer = this.f3361d;
        byteBuffer.compact();
        int read = this.f3360b.read(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        boolean z5 = read > 0;
        if (z5) {
            byteBuffer.position(byteBuffer.position() + read);
        }
        byteBuffer.flip();
        return z5;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [w1.b, java.lang.Object] */
    public final c c() {
        ByteBuffer byteBuffer;
        int i5;
        String charBuffer;
        c cVar;
        String str;
        p pVar;
        x1.f fVar;
        x1.f fVar2;
        int optInt;
        int i6;
        int i7;
        do {
            byteBuffer = this.f3361d;
            byteBuffer.mark();
            i5 = 0;
            while (true) {
                try {
                    if (i5 < byteBuffer.remaining()) {
                        if (byteBuffer.get() == 123) {
                            break;
                        }
                        i5++;
                    } else {
                        byteBuffer.reset();
                        i5 = -1;
                        break;
                    }
                } finally {
                    byteBuffer.reset();
                }
            }
            if (i5 != -1) {
                break;
            }
        } while (b());
        int remaining = byteBuffer.remaining();
        Charset charset = f3358f;
        if (remaining == 0) {
            charBuffer = null;
        } else if (i5 != -1) {
            byte[] bArr = new byte[i5];
            byteBuffer.get(bArr);
            charBuffer = charset.decode(ByteBuffer.wrap(bArr)).toString();
        } else {
            a("Reached the end of bundle when a length string is expected.");
            throw null;
        }
        if (charBuffer == null) {
            return null;
        }
        int parseInt = Integer.parseInt(charBuffer);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i8 = parseInt;
        while (i8 > 0) {
            if (byteBuffer.remaining() == 0 && !b()) {
                a("Reached the end of bundle when more data was expected.");
                throw null;
            }
            int min = Math.min(i8, byteBuffer.remaining());
            byteArrayOutputStream.write(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), min);
            byteBuffer.position(byteBuffer.position() + min);
            i8 -= min;
        }
        String byteArrayOutputStream2 = byteArrayOutputStream.toString(charset.name());
        this.f3362e += charBuffer.getBytes(charset).length + parseInt;
        JSONObject jSONObject = new JSONObject(byteArrayOutputStream2);
        boolean has = jSONObject.has("metadata");
        f.e eVar = this.f3359a;
        if (has) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            eVar.getClass();
            e eVar2 = new e(jSONObject2.getString("id"), jSONObject2.getInt("version"), new q(eVar.z(jSONObject2.get("createTime"))), jSONObject2.getInt("totalDocuments"), jSONObject2.getLong("totalBytes"));
            z3.d.p(1, "BundleElement", "BundleMetadata element loaded", new Object[0]);
            return eVar2;
        }
        if (jSONObject.has("namedQuery")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("namedQuery");
            eVar.getClass();
            String string = jSONObject3.getString("name");
            JSONObject jSONObject4 = jSONObject3.getJSONObject("bundledQuery");
            JSONObject jSONObject5 = jSONObject4.getJSONObject("structuredQuery");
            if (!jSONObject5.has("select")) {
                p v5 = eVar.v(jSONObject4.getString("parent"));
                JSONArray jSONArray = jSONObject5.getJSONArray("from");
                if (jSONArray.length() == 1) {
                    JSONObject jSONObject6 = jSONArray.getJSONObject(0);
                    boolean optBoolean = jSONObject6.optBoolean("allDescendants", false);
                    String string2 = jSONObject6.getString("collectionId");
                    if (optBoolean) {
                        pVar = v5;
                        str = string2;
                    } else {
                        str = null;
                        pVar = (p) v5.b(string2);
                    }
                    JSONObject optJSONObject = jSONObject5.optJSONObject("where");
                    ArrayList arrayList = new ArrayList();
                    if (optJSONObject != null) {
                        eVar.t(arrayList, optJSONObject);
                    }
                    JSONArray optJSONArray = jSONObject5.optJSONArray("orderBy");
                    ArrayList arrayList2 = new ArrayList();
                    if (optJSONArray != null) {
                        int i9 = 0;
                        while (i9 < optJSONArray.length()) {
                            JSONObject jSONObject7 = optJSONArray.getJSONObject(i9);
                            JSONArray jSONArray2 = optJSONArray;
                            m l5 = m.l(jSONObject7.getJSONObject("field").getString("fieldPath"));
                            ArrayList arrayList3 = arrayList;
                            if (jSONObject7.optString("direction", "ASCENDING").equals("ASCENDING")) {
                                i7 = 1;
                            } else {
                                i7 = 2;
                            }
                            arrayList2.add(new g0(i7, l5));
                            i9++;
                            optJSONArray = jSONArray2;
                            arrayList = arrayList3;
                        }
                    }
                    ArrayList arrayList4 = arrayList;
                    JSONObject optJSONObject2 = jSONObject5.optJSONObject("startAt");
                    if (optJSONObject2 != null) {
                        fVar = new x1.f(eVar.y(optJSONObject2), optJSONObject2.optBoolean("before", false));
                    } else {
                        fVar = null;
                    }
                    JSONObject optJSONObject3 = jSONObject5.optJSONObject("endAt");
                    if (optJSONObject3 != null) {
                        fVar2 = new x1.f(eVar.y(optJSONObject3), !optJSONObject3.optBoolean("before", false));
                    } else {
                        fVar2 = null;
                    }
                    if (!jSONObject5.has("offset")) {
                        JSONObject optJSONObject4 = jSONObject5.optJSONObject("limit");
                        if (optJSONObject4 != null) {
                            optInt = optJSONObject4.optInt("value", -1);
                        } else {
                            optInt = jSONObject5.optInt("limit", -1);
                        }
                        String optString = jSONObject4.optString("limitType", "FIRST");
                        if (optString.equals("FIRST")) {
                            i6 = 1;
                        } else if (optString.equals("LAST")) {
                            i6 = 2;
                        } else {
                            throw new IllegalArgumentException("Invalid limit type for bundle query: ".concat(optString));
                        }
                        c iVar = new i(string, new h(new i0(pVar, str, arrayList4, arrayList2, optInt, 1, fVar, fVar2).i(), i6), new q(eVar.z(jSONObject3.get("readTime"))));
                        z3.d.p(1, "BundleElement", l.m("Query loaded: ", string), new Object[0]);
                        cVar = iVar;
                    } else {
                        throw new IllegalArgumentException("Queries with offsets are not supported by the Android SDK");
                    }
                } else {
                    throw new IllegalArgumentException("Only queries with a single 'from' clause are supported by the Android SDK");
                }
            } else {
                throw new IllegalArgumentException("Queries with 'select' statements are not supported by the Android SDK");
            }
        } else if (jSONObject.has("documentMetadata")) {
            JSONObject jSONObject8 = jSONObject.getJSONObject("documentMetadata");
            eVar.getClass();
            a2.i iVar2 = new a2.i(eVar.v(jSONObject8.getString("name")));
            q qVar = new q(eVar.z(jSONObject8.get("readTime")));
            boolean optBoolean2 = jSONObject8.optBoolean("exists", false);
            JSONArray optJSONArray2 = jSONObject8.optJSONArray("queries");
            ArrayList arrayList5 = new ArrayList();
            if (optJSONArray2 != null) {
                for (int i10 = 0; i10 < optJSONArray2.length(); i10++) {
                    arrayList5.add(optJSONArray2.getString(i10));
                }
            }
            c gVar = new g(iVar2, qVar, optBoolean2, arrayList5);
            z3.d.p(1, "BundleElement", "Document metadata loaded: " + iVar2, new Object[0]);
            cVar = gVar;
        } else if (jSONObject.has("document")) {
            JSONObject jSONObject9 = jSONObject.getJSONObject("document");
            eVar.getClass();
            a2.i iVar3 = new a2.i(eVar.v(jSONObject9.getString("name")));
            q qVar2 = new q(eVar.z(jSONObject9.get("updateTime")));
            g2 S = h2.S();
            eVar.u(S, jSONObject9.getJSONObject("fields"));
            o e6 = o.e(((h2) S.f671d).N().y());
            n nVar = new n(iVar3);
            nVar.a(qVar2, e6);
            ?? obj = new Object();
            obj.f3347a = nVar;
            z3.d.p(1, "BundleElement", "Document loaded: " + iVar3, new Object[0]);
            cVar = obj;
        } else {
            a("Cannot decode unknown Bundle element: " + byteArrayOutputStream2);
            throw null;
        }
        return cVar;
    }
}
