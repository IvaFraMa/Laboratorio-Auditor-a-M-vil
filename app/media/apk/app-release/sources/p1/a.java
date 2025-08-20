package p1;

import a3.e0;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.l0;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.f2;
import d2.x;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import o0.h0;
import org.json.JSONException;
import org.json.JSONObject;
import s3.t1;
import s3.w;
import s3.y;
import s3.y1;
import u1.d1;
import u1.g1;
import u1.j0;
import u1.l1;
import x1.a0;
import x1.i0;
import x1.p0;
import x1.q0;
import x1.r0;
import x1.w0;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements f, e2.o, f1.a, e2.q, j3.c, f1.d, j3.b, u3.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2380b;

    public /* synthetic */ a(int i5, Object obj) {
        this.f2379a = i5;
        this.f2380b = obj;
    }

    public void a(Bitmap bitmap) {
        y1 y1Var = (y1) this.f2380b;
        if (bitmap == null) {
            y1Var.a(new w("Snapshot failure", "Unable to take snapshot", null));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        y1Var.b(byteArray);
    }

    @Override // e2.o
    public Object apply(Object obj) {
        int i5 = this.f2379a;
        Object obj2 = this.f2380b;
        switch (i5) {
            case 0:
                u1.e eVar = (u1.e) obj2;
                a0 a0Var = (a0) obj;
                i0 i0Var = eVar.f3010a.f3008a;
                List list = eVar.f3011b;
                a0Var.d();
                f1.i iVar = new f1.i();
                a0Var.f3388d.a(new x1.u(a0Var, i0Var, list, iVar, 0));
                return iVar.f1234a;
            case 1:
                u1.o oVar = (u1.o) obj2;
                final a0 a0Var2 = (a0) obj;
                oVar.getClass();
                a0Var2.d();
                final a2.i iVar2 = oVar.f3075a;
                f1.p a6 = a0Var2.f3388d.f1075a.a(new Callable() { // from class: x1.v
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        a2.n x5;
                        int i6 = r3;
                        a0 a0Var3 = a0Var2;
                        Object obj3 = iVar2;
                        switch (i6) {
                            case 0:
                                a2.i iVar3 = (a2.i) obj3;
                                z1.j jVar = a0Var3.f3391g.f4538f;
                                b2.d h5 = jVar.c.h(iVar3);
                                if (h5 != null && !(h5.f404b instanceof b2.l)) {
                                    x5 = a2.n.g(iVar3);
                                } else {
                                    x5 = jVar.f4487a.x(iVar3);
                                }
                                if (h5 != null) {
                                    h5.f404b.a(x5, b2.f.f405b, new l1.p(new Date()));
                                }
                                return x5;
                            default:
                                i0 i0Var2 = (i0) obj3;
                                f.e b6 = a0Var3.f3391g.b(i0Var2, true);
                                u0 u0Var = new u0(i0Var2, (r1.g) b6.c);
                                return (w0) u0Var.a(u0Var.c((r1.d) b6.f1222b, null), null, false).f1222b;
                        }
                    }
                });
                o.c cVar = new o.c(10);
                a6.getClass();
                return a6.f(f1.j.f1235a, cVar);
            case 2:
                d1 d1Var = (d1) obj2;
                final a0 a0Var3 = (a0) obj;
                d1Var.getClass();
                a0Var3.d();
                final i0 i0Var2 = d1Var.f3008a;
                return a0Var3.f3388d.f1075a.a(new Callable() { // from class: x1.v
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        a2.n x5;
                        int i6 = r3;
                        a0 a0Var32 = a0Var3;
                        Object obj3 = i0Var2;
                        switch (i6) {
                            case 0:
                                a2.i iVar3 = (a2.i) obj3;
                                z1.j jVar = a0Var32.f3391g.f4538f;
                                b2.d h5 = jVar.c.h(iVar3);
                                if (h5 != null && !(h5.f404b instanceof b2.l)) {
                                    x5 = a2.n.g(iVar3);
                                } else {
                                    x5 = jVar.f4487a.x(iVar3);
                                }
                                if (h5 != null) {
                                    h5.f404b.a(x5, b2.f.f405b, new l1.p(new Date()));
                                }
                                return x5;
                            default:
                                i0 i0Var22 = (i0) obj3;
                                f.e b6 = a0Var32.f3391g.b(i0Var22, true);
                                u0 u0Var = new u0(i0Var22, (r1.g) b6.c);
                                return (w0) u0Var.a(u0Var.c((r1.d) b6.f1222b, null), null, false).f1222b;
                        }
                    }
                });
            case 3:
                return ((a0) obj).e((ArrayList) ((h0) obj2).f2252e);
            case 4:
                l0 l0Var = (l0) obj2;
                Cursor cursor = (Cursor) obj;
                l0Var.getClass();
                return l0Var.H(cursor.getInt(1), cursor.getBlob(0));
            default:
                r0 r0Var = (r0) obj2;
                Cursor cursor2 = (Cursor) obj;
                r0Var.getClass();
                return r0Var.m(cursor2.getInt(0), cursor2.getBlob(1));
        }
    }

    @Override // e2.q
    public Object b() {
        HashMap hashMap;
        g1.j jVar;
        a2.n g5;
        z1.g gVar = (z1.g) this.f2380b;
        g1.j jVar2 = gVar.c;
        z1.h hVar = (z1.h) jVar2.get();
        HashSet hashSet = new HashSet();
        int i5 = gVar.f4477e;
        int i6 = i5;
        while (i6 > 0) {
            String n5 = hVar.n();
            if (n5 == null || hashSet.contains(n5)) {
                break;
            }
            z3.d.p(1, "IndexBackfiller", "Processing collection: %s", n5);
            z1.h hVar2 = (z1.h) jVar2.get();
            z1.j jVar3 = (z1.j) gVar.f4476d.get();
            a2.b d6 = hVar2.d(n5);
            Map e6 = jVar3.f4487a.e(n5, d6, i6);
            if (i6 - e6.size() > 0) {
                hashMap = jVar3.c.q(d6.f31e, i6 - e6.size(), n5);
            } else {
                hashMap = new HashMap();
            }
            int i7 = -1;
            for (b2.d dVar : hashMap.values()) {
                z1.g gVar2 = gVar;
                if (!e6.containsKey(dVar.f404b.f409a)) {
                    b2.h hVar3 = dVar.f404b;
                    jVar = jVar2;
                    a2.i iVar = hVar3.f409a;
                    if (hVar3 instanceof b2.l) {
                        g5 = jVar3.f4487a.x(iVar);
                    } else {
                        g5 = a2.n.g(iVar);
                    }
                    e6.put(iVar, g5);
                } else {
                    jVar = jVar2;
                }
                i7 = Math.max(i7, dVar.f403a);
                gVar = gVar2;
                jVar2 = jVar;
            }
            z1.g gVar3 = gVar;
            g1.j jVar4 = jVar2;
            jVar3.f(hashMap, e6.keySet());
            z1.i a6 = z1.i.a(i7, jVar3.a(e6, hashMap, Collections.emptySet()));
            r1.d<Map.Entry> dVar2 = a6.f4484b;
            hVar2.o(dVar2);
            a2.b bVar = d6;
            for (Map.Entry entry : dVar2) {
                a2.b b6 = a2.b.b((a2.g) entry.getValue());
                if (b6.compareTo(bVar) > 0) {
                    bVar = b6;
                }
            }
            a2.b bVar2 = new a2.b(bVar.c, bVar.f30d, Math.max(a6.f4483a, d6.f31e));
            z3.d.p(1, "IndexBackfiller", "Updating offset: %s", bVar2);
            hVar2.m(n5, bVar2);
            i6 -= dVar2.size();
            hashSet.add(n5);
            gVar = gVar3;
            jVar2 = jVar4;
        }
        return Integer.valueOf(i5 - i6);
    }

    @Override // f1.d
    public void c(f1.h hVar) {
        n3.n nVar = (n3.n) this.f2380b;
        HashMap hashMap = n3.c.c;
        if (hVar.m()) {
            ((n3.g) nVar).a(hVar.j());
            return;
        }
        ((n3.g) nVar).e(hVar.i());
    }

    @Override // p1.f
    public Object d(l1.k kVar) {
        int i5 = this.f2379a;
        Object obj = this.f2380b;
        switch (i5) {
            case 0:
            case 1:
                return obj;
            default:
                return new f2.a((Context) kVar.a(Context.class), ((l1.h) kVar.a(l1.h.class)).f(), kVar.h(f2.b.class), kVar.c(j2.b.class), (Executor) kVar.f((u) obj));
        }
    }

    @Override // f1.a
    public Object e(f1.h hVar) {
        boolean z5;
        a2.q qVar;
        int i5 = this.f2379a;
        Object obj = this.f2380b;
        switch (i5) {
            case 0:
                u1.o oVar = (u1.o) obj;
                oVar.getClass();
                a2.g gVar = (a2.g) hVar.j();
                if (gVar != null && ((a2.n) gVar).c()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new u1.q(oVar.f3076b, oVar.f3075a, gVar, true, z5);
            case 1:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj;
                firebaseFirestore.getClass();
                i0 i0Var = (i0) hVar.j();
                if (i0Var == null) {
                    return null;
                }
                return new d1(i0Var, firebaseFirestore);
            case 2:
                d1 d1Var = (d1) obj;
                i0 i0Var2 = d1Var.f3008a;
                FirebaseFirestore firebaseFirestore2 = d1Var.f3009b;
                return new g1(new d1(i0Var2, firebaseFirestore2), (w0) hVar.j(), firebaseFirestore2);
            case 3:
                l1 l1Var = (l1) obj;
                l1Var.getClass();
                if (hVar.m()) {
                    List list = (List) hVar.j();
                    if (list.size() == 1) {
                        a2.n nVar = (a2.n) list.get(0);
                        boolean d6 = nVar.d();
                        FirebaseFirestore firebaseFirestore3 = l1Var.f3061b;
                        if (d6) {
                            return new u1.q(firebaseFirestore3, nVar.f45b, nVar, false, false);
                        }
                        if (nVar.e()) {
                            return new u1.q(firebaseFirestore3, nVar.f45b, null, false, false);
                        }
                        z3.d.q("BatchGetDocumentsRequest returned unexpected document type: " + a2.n.class.getCanonicalName(), new Object[0]);
                        throw null;
                    }
                    z3.d.q("Mismatch in docs returned from document lookup.", new Object[0]);
                    throw null;
                }
                throw hVar.i();
            case 4:
                q0 q0Var = (q0) obj;
                ThreadPoolExecutor threadPoolExecutor = q0.f3506g;
                q0Var.getClass();
                if (hVar.m()) {
                    for (a2.n nVar2 : (List) hVar.j()) {
                        if (nVar2.d()) {
                            qVar = nVar2.f46d;
                        } else if (nVar2.e()) {
                            qVar = a2.q.f52d;
                        } else {
                            z3.d.q("Unexpected document type in transaction: " + nVar2, new Object[0]);
                            throw null;
                        }
                        HashMap hashMap = q0Var.f3508b;
                        a2.i iVar = nVar2.f45b;
                        if (hashMap.containsKey(iVar)) {
                            if (!((a2.q) hashMap.get(iVar)).equals(nVar2.f46d)) {
                                throw new j0("Document version changed between two reads.", u1.i0.f3038k);
                            }
                        } else {
                            hashMap.put(iVar, qVar);
                        }
                    }
                }
                return hVar;
            default:
                d2.l lVar = (d2.l) obj;
                HashSet hashSet = d2.l.f941d;
                lVar.getClass();
                if (!hVar.m()) {
                    if ((hVar.i() instanceof j0) && ((j0) hVar.i()).c == u1.i0.f3041n) {
                        d2.r rVar = lVar.c;
                        rVar.f977b.o();
                        rVar.c.o();
                    }
                    throw hVar.i();
                }
                m2.n nVar3 = (m2.n) hVar.j();
                f2 w5 = nVar3.w();
                lVar.f942a.getClass();
                a2.q f6 = x.f(w5);
                int z6 = nVar3.z();
                ArrayList arrayList = new ArrayList(z6);
                for (int i6 = 0; i6 < z6; i6++) {
                    arrayList.add(x.d(nVar3.y(i6), f6));
                }
                return arrayList;
        }
    }

    @Override // u3.b
    public boolean f(View view) {
        for (Class cls : (Class[]) this.f2380b) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    public void g(p0 p0Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("width", Double.valueOf(p0Var.f3504a));
        hashMap.put("height", Double.valueOf(p0Var.f3505b));
        ((i3.j) ((j3.o) this.f2380b)).c(hashMap);
    }

    @Override // j3.c
    public void k(Object obj) {
        a aVar = (a) this.f2380b;
        boolean z5 = false;
        if (obj != null) {
            try {
                z5 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e6) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e6);
            }
        }
        ((e0) aVar.f2380b).a(z5);
    }

    @Override // j3.b
    public void m(Object obj, f.e eVar) {
        e0 e0Var = (e0) this.f2380b;
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        t1 t1Var = (t1) ((ArrayList) obj).get(0);
        y yVar = new y(arrayList, eVar, 1);
        if (!e0Var.f90a && e0.c == null) {
            e0.c = yVar;
            if (t1Var != null) {
                int ordinal = t1Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        i5 = 2;
                    }
                } else {
                    i5 = 1;
                }
            }
            z0.o.c((Context) e0Var.f91b, i5, e0Var);
            return;
        }
        yVar.a(new w("Renderer already initialized", "Renderer initialization called multiple times", null));
    }
}
