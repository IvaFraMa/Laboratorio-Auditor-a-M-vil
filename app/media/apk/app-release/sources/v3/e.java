package v3;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: k  reason: collision with root package name */
    public static final e f3176k;

    /* renamed from: a  reason: collision with root package name */
    public final y f3177a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3178b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final f f3179d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3180e;

    /* renamed from: f  reason: collision with root package name */
    public final Object[][] f3181f;

    /* renamed from: g  reason: collision with root package name */
    public final List f3182g;

    /* renamed from: h  reason: collision with root package name */
    public final Boolean f3183h;

    /* renamed from: i  reason: collision with root package name */
    public final Integer f3184i;

    /* renamed from: j  reason: collision with root package name */
    public final Integer f3185j;

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.d, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f3166f = (Object[][]) Array.newInstance(Object.class, 0, 2);
        obj.f3167g = Collections.emptyList();
        f3176k = new e(obj);
    }

    public e(d dVar) {
        this.f3177a = dVar.f3162a;
        this.f3178b = dVar.f3163b;
        this.c = dVar.c;
        this.f3179d = dVar.f3164d;
        this.f3180e = dVar.f3165e;
        this.f3181f = dVar.f3166f;
        this.f3182g = dVar.f3167g;
        this.f3183h = dVar.f3168h;
        this.f3184i = dVar.f3169i;
        this.f3185j = dVar.f3170j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.d, java.lang.Object] */
    public static d b(e eVar) {
        ?? obj = new Object();
        obj.f3162a = eVar.f3177a;
        obj.f3163b = eVar.f3178b;
        obj.c = eVar.c;
        obj.f3164d = eVar.f3179d;
        obj.f3165e = eVar.f3180e;
        obj.f3166f = eVar.f3181f;
        obj.f3167g = eVar.f3182g;
        obj.f3168h = eVar.f3183h;
        obj.f3169i = eVar.f3184i;
        obj.f3170j = eVar.f3185j;
        return obj;
    }

    public final Object a(j3.m mVar) {
        m2.d0.j(mVar, "key");
        int i5 = 0;
        while (true) {
            Object[][] objArr = this.f3181f;
            if (i5 >= objArr.length) {
                return mVar.c;
            }
            if (mVar.equals(objArr[i5][0])) {
                return objArr[i5][1];
            }
            i5++;
        }
    }

    public final e c(j3.m mVar, Object obj) {
        Object[][] objArr;
        int i5;
        m2.d0.j(mVar, "key");
        m2.d0.j(obj, "value");
        d b6 = b(this);
        int i6 = 0;
        while (true) {
            objArr = this.f3181f;
            if (i6 < objArr.length) {
                if (mVar.equals(objArr[i6][0])) {
                    break;
                }
                i6++;
            } else {
                i6 = -1;
                break;
            }
        }
        int length = objArr.length;
        if (i6 == -1) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, length + i5, 2);
        b6.f3166f = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        if (i6 == -1) {
            Object[][] objArr3 = b6.f3166f;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[2];
            objArr4[0] = mVar;
            objArr4[1] = obj;
            objArr3[length2] = objArr4;
        } else {
            Object[][] objArr5 = b6.f3166f;
            Object[] objArr6 = new Object[2];
            objArr6[0] = mVar;
            objArr6[1] = obj;
            objArr5[i6] = objArr6;
        }
        return new e(b6);
    }

    public final String toString() {
        Class<?> cls;
        g1.f C = m2.d0.C(this);
        C.b(this.f3177a, "deadline");
        C.b(this.c, "authority");
        C.b(this.f3179d, "callCredentials");
        Executor executor = this.f3178b;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        C.b(cls, "executor");
        C.b(this.f3180e, "compressorName");
        C.b(Arrays.deepToString(this.f3181f), "customOptions");
        C.c("waitForReady", Boolean.TRUE.equals(this.f3183h));
        C.b(this.f3184i, "maxInboundMessageSize");
        C.b(this.f3185j, "maxOutboundMessageSize");
        C.b(this.f3182g, "streamTracerFactories");
        return C.toString();
    }
}
