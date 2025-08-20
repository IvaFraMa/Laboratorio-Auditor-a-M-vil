package n3;

import j3.q;
import j3.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class k extends r {

    /* renamed from: d  reason: collision with root package name */
    public static final k f2141d = new Object();

    /* JADX WARN: Type inference failed for: r3v1, types: [n3.m, java.lang.Object] */
    @Override // j3.r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        l a6;
        if (b6 != Byte.MIN_VALUE) {
            if (b6 != -127) {
                return super.f(b6, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            ?? obj = new Object();
            String str = (String) arrayList.get(0);
            if (str != null) {
                obj.f2155a = str;
                Object obj2 = arrayList.get(1);
                if (obj2 == null) {
                    a6 = null;
                } else {
                    a6 = l.a((ArrayList) obj2);
                }
                if (a6 != null) {
                    obj.f2156b = a6;
                    obj.c = (Boolean) arrayList.get(2);
                    Map map = (Map) arrayList.get(3);
                    if (map != null) {
                        obj.f2157d = map;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        return l.a((ArrayList) e(byteBuffer));
    }

    @Override // j3.r
    public final void k(q qVar, Object obj) {
        ArrayList b6;
        if (obj instanceof l) {
            qVar.write(128);
            k(qVar, ((l) obj).b());
        } else if (obj instanceof m) {
            qVar.write(129);
            m mVar = (m) obj;
            mVar.getClass();
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(mVar.f2155a);
            l lVar = mVar.f2156b;
            if (lVar == null) {
                b6 = null;
            } else {
                b6 = lVar.b();
            }
            arrayList.add(b6);
            arrayList.add(mVar.c);
            arrayList.add(mVar.f2157d);
            k(qVar, arrayList);
        } else {
            super.k(qVar, obj);
        }
    }
}
