package o2;

import android.content.Context;
import android.os.AsyncTask;
import b1.n;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import s3.f;
import z0.e;
import z0.i;
import z0.m;
/* loaded from: classes.dex */
public final class d implements z0.a, i, e {

    /* renamed from: a  reason: collision with root package name */
    public final r2.b f2295a;

    /* renamed from: b  reason: collision with root package name */
    public final r2.a f2296b;
    public final r2.a c;

    /* renamed from: d  reason: collision with root package name */
    public final p2.e f2297d;

    /* renamed from: e  reason: collision with root package name */
    public q2.a f2298e;

    /* renamed from: f  reason: collision with root package name */
    public final m f2299f;

    /* renamed from: g  reason: collision with root package name */
    public CameraPosition f2300g;

    /* renamed from: h  reason: collision with root package name */
    public c f2301h;

    /* renamed from: i  reason: collision with root package name */
    public final ReentrantReadWriteLock f2302i = new ReentrantReadWriteLock();

    /* renamed from: j  reason: collision with root package name */
    public s3.i f2303j;

    /* renamed from: k  reason: collision with root package name */
    public f f2304k;

    /* JADX WARN: Type inference failed for: r2v1, types: [q.e, p2.e] */
    public d(Context context, m mVar, r2.b bVar) {
        this.f2299f = mVar;
        this.f2295a = bVar;
        bVar.getClass();
        this.c = new r2.a(bVar);
        this.f2296b = new r2.a(bVar);
        this.f2298e = new q2.i(context, mVar, this);
        p2.d dVar = new p2.d(new p2.c());
        ?? eVar = new q.e(1);
        eVar.f2431b = dVar;
        this.f2297d = eVar;
        this.f2301h = new c(this);
        ((q2.i) this.f2298e).c();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2302i;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f2301h.cancel(true);
            c cVar = new c(this);
            this.f2301h = cVar;
            cVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f2299f.b().f626d));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // z0.i
    public final boolean s(n nVar) {
        return this.f2295a.s(nVar);
    }

    @Override // z0.a
    public final void x() {
        q2.a aVar = this.f2298e;
        if (aVar instanceof z0.a) {
            ((z0.a) aVar).x();
        }
        m mVar = this.f2299f;
        mVar.b();
        this.f2297d.getClass();
        CameraPosition cameraPosition = this.f2300g;
        if (cameraPosition != null) {
            if (cameraPosition.f626d == mVar.b().f626d) {
                return;
            }
        }
        this.f2300g = mVar.b();
        a();
    }

    @Override // z0.e
    public final void z(n nVar) {
        this.f2295a.z(nVar);
    }
}
