package j3;

import android.util.Log;
import java.nio.ByteBuffer;
import q.w;
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1834a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1835b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, int i5, Object obj2) {
        this.f1834a = i5;
        this.c = obj;
        this.f1835b = obj2;
    }

    @Override // j3.e
    public final void a(ByteBuffer byteBuffer) {
        int i5 = this.f1834a;
        Object obj = this.f1835b;
        Object obj2 = this.c;
        switch (i5) {
            case 0:
                try {
                    ((c) obj).k(((l) ((w) obj2).c).a(byteBuffer));
                    return;
                } catch (RuntimeException e6) {
                    Log.e("BasicMessageChannel#" + ((String) ((w) obj2).f2502b), "Failed to handle message reply", e6);
                    return;
                }
            default:
                try {
                    if (byteBuffer == null) {
                        ((i3.j) ((o) obj)).b();
                    } else {
                        try {
                            ((i3.j) ((o) obj)).c(((p) ((w) obj2).c).f(byteBuffer));
                        } catch (j e7) {
                            ((i3.j) ((o) obj)).a(e7.c, e7.getMessage(), e7.f1840d);
                        }
                    }
                    return;
                } catch (RuntimeException e8) {
                    Log.e("MethodChannel#" + ((String) ((w) obj2).f2502b), "Failed to handle method call result", e8);
                    return;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(w wVar, c cVar) {
        this(wVar, 0, cVar);
        this.f1834a = 0;
    }
}
