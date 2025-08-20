package q2;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import b1.n;
import g.k;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class e extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f2550a;

    /* renamed from: b  reason: collision with root package name */
    public final Condition f2551b;
    public final LinkedList c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedList f2552d;

    /* renamed from: e  reason: collision with root package name */
    public final LinkedList f2553e;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedList f2554f;

    /* renamed from: g  reason: collision with root package name */
    public final LinkedList f2555g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2556h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ i f2557i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(Looper.getMainLooper());
        this.f2557i = iVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f2550a = reentrantLock;
        this.f2551b = reentrantLock.newCondition();
        this.c = new LinkedList();
        this.f2552d = new LinkedList();
        this.f2553e = new LinkedList();
        this.f2554f = new LinkedList();
        this.f2555g = new LinkedList();
    }

    public final void a(boolean z5, d dVar) {
        ReentrantLock reentrantLock = this.f2550a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        (z5 ? this.f2552d : this.c).add(dVar);
        reentrantLock.unlock();
    }

    public final boolean b() {
        boolean z5;
        ReentrantLock reentrantLock = this.f2550a;
        try {
            reentrantLock.lock();
            if (this.c.isEmpty() && this.f2552d.isEmpty() && this.f2554f.isEmpty() && this.f2553e.isEmpty()) {
                if (this.f2555g.isEmpty()) {
                    z5 = false;
                    return z5;
                }
            }
            z5 = true;
            return z5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c() {
        LinkedList linkedList = this.f2554f;
        boolean isEmpty = linkedList.isEmpty();
        i iVar = this.f2557i;
        if (!isEmpty) {
            n nVar = (n) linkedList.poll();
            iVar.f2578j.b(nVar);
            iVar.f2581m.b(nVar);
            r2.a aVar = (r2.a) ((Map) iVar.c.f2295a.c).get(nVar);
            if (aVar != null && aVar.f2625a.remove(nVar)) {
                k kVar = aVar.f2626b;
                ((Map) kVar.c).remove(nVar);
                kVar.n(nVar);
                return;
            }
            return;
        }
        LinkedList linkedList2 = this.f2555g;
        if (!linkedList2.isEmpty()) {
            c cVar = (c) linkedList2.poll();
            cVar.getClass();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setInterpolator(i.f2569s);
            ofFloat.setDuration(cVar.f2546g.f2573e);
            ofFloat.addUpdateListener(cVar);
            ofFloat.addListener(cVar);
            ofFloat.start();
            return;
        }
        LinkedList linkedList3 = this.f2552d;
        if (linkedList3.isEmpty()) {
            linkedList3 = this.c;
            if (linkedList3.isEmpty()) {
                LinkedList linkedList4 = this.f2553e;
                if (!linkedList4.isEmpty()) {
                    n nVar2 = (n) linkedList4.poll();
                    iVar.f2578j.b(nVar2);
                    iVar.f2581m.b(nVar2);
                    r2.a aVar2 = (r2.a) ((Map) iVar.c.f2295a.c).get(nVar2);
                    if (aVar2 != null && aVar2.f2625a.remove(nVar2)) {
                        k kVar2 = aVar2.f2626b;
                        ((Map) kVar2.c).remove(nVar2);
                        kVar2.n(nVar2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        d.a((d) linkedList3.poll(), this);
    }

    public final void d(n nVar, boolean z5) {
        ReentrantLock reentrantLock = this.f2550a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        (z5 ? this.f2554f : this.f2553e).add(nVar);
        reentrantLock.unlock();
    }

    public final void e() {
        while (b()) {
            sendEmptyMessage(0);
            ReentrantLock reentrantLock = this.f2550a;
            reentrantLock.lock();
            try {
                try {
                    if (b()) {
                        this.f2551b.await();
                    }
                } catch (InterruptedException e6) {
                    throw new RuntimeException(e6);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (!this.f2556h) {
            Looper.myQueue().addIdleHandler(this);
            this.f2556h = true;
        }
        removeMessages(0);
        ReentrantLock reentrantLock = this.f2550a;
        reentrantLock.lock();
        for (int i5 = 0; i5 < 10; i5++) {
            try {
                c();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (b()) {
            sendEmptyMessageDelayed(0, 10L);
        } else {
            this.f2556h = false;
            Looper.myQueue().removeIdleHandler(this);
            this.f2551b.signalAll();
        }
        reentrantLock.unlock();
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        sendEmptyMessage(0);
        return true;
    }
}
