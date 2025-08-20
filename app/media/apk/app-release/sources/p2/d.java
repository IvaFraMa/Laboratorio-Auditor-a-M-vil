package p2;

import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.o;
import s3.s;
/* loaded from: classes.dex */
public final class d extends q.e {

    /* renamed from: b  reason: collision with root package name */
    public final a f2428b;
    public final g.f c;

    /* renamed from: d  reason: collision with root package name */
    public final ReentrantReadWriteLock f2429d;

    /* renamed from: e  reason: collision with root package name */
    public final ExecutorService f2430e;

    public d(c cVar) {
        super(1);
        this.c = new g.f();
        this.f2429d = new ReentrantReadWriteLock();
        this.f2430e = Executors.newCachedThreadPool();
        this.f2428b = cVar;
    }

    @Override // p2.a
    public final int a() {
        return this.f2428b.a();
    }

    @Override // p2.a
    public final boolean b(s sVar) {
        boolean b6 = this.f2428b.b(sVar);
        if (b6) {
            this.c.b(-1);
        }
        return b6;
    }

    @Override // p2.a
    public final void c() {
        this.f2428b.c();
        this.c.b(-1);
    }

    @Override // p2.a
    public final Set d(float f6) {
        int i5 = (int) f6;
        Set j5 = j(i5);
        int i6 = i5 + 1;
        Integer valueOf = Integer.valueOf(i6);
        g.f fVar = this.c;
        Object a6 = fVar.a(valueOf);
        ExecutorService executorService = this.f2430e;
        if (a6 == null) {
            executorService.execute(new o(i6, 1, this));
        }
        int i7 = i5 - 1;
        if (fVar.a(Integer.valueOf(i7)) == null) {
            executorService.execute(new o(i7, 1, this));
        }
        return j5;
    }

    @Override // p2.a
    public final boolean e(s sVar) {
        boolean e6 = this.f2428b.e(sVar);
        if (e6) {
            this.c.b(-1);
        }
        return e6;
    }

    public final Set j(int i5) {
        this.f2429d.readLock().lock();
        Set set = (Set) this.c.a(Integer.valueOf(i5));
        this.f2429d.readLock().unlock();
        if (set == null) {
            this.f2429d.writeLock().lock();
            set = (Set) this.c.a(Integer.valueOf(i5));
            if (set == null) {
                set = this.f2428b.d(i5);
                g.f fVar = this.c;
                Integer valueOf = Integer.valueOf(i5);
                fVar.getClass();
                if (valueOf != null && set != null) {
                    synchronized (fVar) {
                        try {
                            fVar.f1297b++;
                            if (fVar.f1296a.put(valueOf, set) != null) {
                                fVar.f1297b--;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    fVar.b(5);
                } else {
                    throw new NullPointerException("key == null || value == null");
                }
            }
            this.f2429d.writeLock().unlock();
        }
        return set;
    }
}
