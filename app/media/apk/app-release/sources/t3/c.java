package t3;

import j3.q;
import j3.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class c extends r {

    /* renamed from: d  reason: collision with root package name */
    public static final c f2939d = new Object();

    /* JADX WARN: Type inference failed for: r4v1, types: [t3.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [t3.a, java.lang.Object] */
    @Override // j3.r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        if (b6 != -127) {
            if (b6 != -126) {
                return super.f(b6, byteBuffer);
            }
            ?? obj = new Object();
            Boolean bool = (Boolean) ((ArrayList) e(byteBuffer)).get(0);
            if (bool != null) {
                obj.f2937a = bool;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
        }
        ArrayList arrayList = (ArrayList) e(byteBuffer);
        ?? obj2 = new Object();
        Boolean bool2 = (Boolean) arrayList.get(0);
        if (bool2 != null) {
            obj2.f2942a = bool2;
            Boolean bool3 = (Boolean) arrayList.get(1);
            if (bool3 != null) {
                obj2.f2943b = bool3;
                Map map = (Map) arrayList.get(2);
                if (map != null) {
                    obj2.c = map;
                    return obj2;
                }
                throw new IllegalStateException("Nonnull field \"headers\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
    }

    @Override // j3.r
    public final void k(q qVar, Object obj) {
        ArrayList arrayList;
        if (obj instanceof f) {
            qVar.write(129);
            f fVar = (f) obj;
            fVar.getClass();
            arrayList = new ArrayList(3);
            arrayList.add(fVar.f2942a);
            arrayList.add(fVar.f2943b);
            arrayList.add(fVar.c);
        } else if (obj instanceof a) {
            qVar.write(130);
            a aVar = (a) obj;
            aVar.getClass();
            arrayList = new ArrayList(1);
            arrayList.add(aVar.f2937a);
        } else {
            super.k(qVar, obj);
            return;
        }
        k(qVar, arrayList);
    }
}
