package com.google.firebase.firestore;

import a2.a;
import a2.f;
import a2.m;
import a2.p;
import android.content.Context;
import d2.r;
import d2.v;
import e2.g;
import e2.o;
import h4.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import l1.h;
import o.a0;
import o.c;
import o.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u1.a1;
import u1.d0;
import u1.d1;
import u1.k0;
import u1.l0;
import u1.n0;
import u1.v0;
import v1.b;
import v1.e;
import x1.i0;
import z3.d;
/* loaded from: classes.dex */
public class FirebaseFirestore {

    /* renamed from: a  reason: collision with root package name */
    public final o f634a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f635b;
    public final f c;

    /* renamed from: d  reason: collision with root package name */
    public final String f636d;

    /* renamed from: e  reason: collision with root package name */
    public final i f637e;

    /* renamed from: f  reason: collision with root package name */
    public final i f638f;

    /* renamed from: g  reason: collision with root package name */
    public final h f639g;

    /* renamed from: h  reason: collision with root package name */
    public final a0 f640h;

    /* renamed from: i  reason: collision with root package name */
    public final n0 f641i;

    /* renamed from: j  reason: collision with root package name */
    public l0 f642j;

    /* renamed from: k  reason: collision with root package name */
    public final androidx.lifecycle.l0 f643k;

    /* renamed from: l  reason: collision with root package name */
    public final v f644l;

    /* renamed from: m  reason: collision with root package name */
    public k f645m;

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.lifecycle.l0, java.lang.Object] */
    public FirebaseFirestore(Context context, f fVar, String str, e eVar, b bVar, c cVar, h hVar, n0 n0Var, v vVar) {
        context.getClass();
        this.f635b = context;
        this.c = fVar;
        this.f640h = new a0(5, fVar);
        str.getClass();
        this.f636d = str;
        this.f637e = eVar;
        this.f638f = bVar;
        this.f634a = cVar;
        d0 d0Var = new d0(this, 0);
        ?? obj = new Object();
        obj.f280a = d0Var;
        obj.c = new g();
        this.f643k = obj;
        this.f639g = hVar;
        this.f641i = n0Var;
        this.f644l = vVar;
        this.f642j = new k0().a();
    }

    public static FirebaseFirestore e(h hVar, String str) {
        FirebaseFirestore firebaseFirestore;
        if (str != null) {
            hVar.a();
            n0 n0Var = (n0) hVar.f1918d.a(n0.class);
            d.j(n0Var, "Firestore component is not present.");
            synchronized (n0Var) {
                firebaseFirestore = (FirebaseFirestore) n0Var.f3069a.get(str);
                if (firebaseFirestore == null) {
                    firebaseFirestore = f(n0Var.c, n0Var.f3070b, n0Var.f3071d, n0Var.f3072e, str, n0Var, n0Var.f3073f);
                    n0Var.f3069a.put(str, firebaseFirestore);
                }
            }
            return firebaseFirestore;
        }
        throw new NullPointerException("Provided database name must not be null.");
    }

    public static FirebaseFirestore f(Context context, h hVar, g2.b bVar, g2.b bVar2, String str, n0 n0Var, v vVar) {
        hVar.a();
        String str2 = hVar.c.f1940g;
        if (str2 != null) {
            f fVar = new f(str2, str);
            e eVar = new e(bVar);
            b bVar3 = new b(bVar2);
            hVar.a();
            return new FirebaseFirestore(context, fVar, hVar.f1917b, eVar, bVar3, new c(0), hVar, n0Var, vVar);
        }
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    public static void setClientLanguage(String str) {
        r.f975j = str;
    }

    public final f1.h a() {
        Object apply;
        final androidx.lifecycle.l0 l0Var = this.f643k;
        d0 d0Var = new d0(this, 1);
        c cVar = new c(4);
        synchronized (l0Var) {
            Executor executor = new Executor() { // from class: u1.m0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    e2.e eVar = ((e2.g) androidx.lifecycle.l0.this.c).f1075a;
                    eVar.getClass();
                    try {
                        eVar.c.execute(runnable);
                    } catch (RejectedExecutionException unused) {
                        z3.d.p(2, e2.g.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
                    }
                }
            };
            Object obj = l0Var.f281b;
            if (((x1.a0) obj) != null && !((x1.a0) obj).f3388d.f1075a.b()) {
                apply = cVar.apply(executor);
            }
            apply = d0Var.apply(executor);
        }
        return (f1.h) apply;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [u1.h, u1.d1] */
    public final u1.h b(String str) {
        if (str != null) {
            this.f643k.I();
            p l5 = p.l(str);
            ?? d1Var = new d1(new i0(l5, null), this);
            List list = l5.c;
            if (list.size() % 2 == 1) {
                return d1Var;
            }
            throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + l5.c() + " has " + list.size());
        }
        throw new NullPointerException("Provided collection path must not be null.");
    }

    public final d1 c(String str) {
        if (str != null) {
            if (!str.contains("/")) {
                this.f643k.I();
                return new d1(new i0(p.f51d, str), this);
            }
            throw new IllegalArgumentException(String.format("Invalid collectionId '%s'. Collection IDs must not contain '/'.", str));
        }
        throw new NullPointerException("Provided collection ID must not be null.");
    }

    public final u1.o d(String str) {
        if (str != null) {
            this.f643k.I();
            p l5 = p.l(str);
            List list = l5.c;
            if (list.size() % 2 == 0) {
                return new u1.o(new a2.i(l5), this);
            }
            throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + l5.c() + " has " + list.size());
        }
        throw new NullPointerException("Provided document path must not be null.");
    }

    public final void g(l0 l0Var) {
        if (l0Var != null) {
            synchronized (this.c) {
                try {
                    if (((x1.a0) this.f643k.f281b) != null && !this.f642j.equals(l0Var)) {
                        throw new IllegalStateException("FirebaseFirestore has already been started and its settings can no longer be changed. You can only call setFirestoreSettings() before calling any other methods on a FirebaseFirestore object.");
                    }
                    this.f642j = l0Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new NullPointerException("Provided settings must not be null.");
    }

    public final f1.p h(String str) {
        boolean z5;
        f1.p a6;
        a2.d dVar;
        this.f643k.I();
        l0 l0Var = this.f642j;
        v0 v0Var = l0Var.f3059e;
        if (v0Var != null) {
            z5 = v0Var instanceof a1;
        } else {
            z5 = l0Var.c;
        }
        if (z5) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("indexes")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("indexes");
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                        String string = jSONObject2.getString("collectionGroup");
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray optJSONArray = jSONObject2.optJSONArray("fields");
                        for (int i6 = 0; optJSONArray != null && i6 < optJSONArray.length(); i6++) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(i6);
                            m l5 = m.l(jSONObject3.getString("fieldPath"));
                            if ("CONTAINS".equals(jSONObject3.optString("arrayConfig"))) {
                                dVar = new a2.d(l5, 3);
                            } else if ("ASCENDING".equals(jSONObject3.optString("order"))) {
                                dVar = new a2.d(l5, 1);
                            } else {
                                dVar = new a2.d(l5, 2);
                            }
                            arrayList2.add(dVar);
                        }
                        arrayList.add(new a(-1, string, arrayList2, a.f23e));
                    }
                }
                androidx.lifecycle.l0 l0Var2 = this.f643k;
                synchronized (l0Var2) {
                    l0Var2.I();
                    x1.a0 a0Var = (x1.a0) l0Var2.f281b;
                    a0Var.d();
                    a6 = a0Var.f3388d.a(new q.b(a0Var, 17, arrayList));
                }
                return a6;
            } catch (JSONException e6) {
                throw new IllegalArgumentException("Failed to parse index configuration", e6);
            }
        }
        throw new IllegalStateException("Cannot enable indexes when persistence is disabled");
    }

    public final f1.p i() {
        n0 n0Var = this.f641i;
        String str = this.c.f35d;
        synchronized (n0Var) {
            n0Var.f3069a.remove(str);
        }
        return this.f643k.Y();
    }

    public final void j(u1.o oVar) {
        if (oVar.f3076b != this) {
            throw new IllegalArgumentException("Provided document reference is from a different Cloud Firestore instance.");
        }
    }
}
