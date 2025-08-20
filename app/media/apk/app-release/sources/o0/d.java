package o0;

import android.accounts.Account;
import android.graphics.Matrix;
import android.graphics.Rect;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2202a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2203b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2204d;

    /* renamed from: e  reason: collision with root package name */
    public Object f2205e;

    /* renamed from: f  reason: collision with root package name */
    public Object f2206f;

    public d() {
        this.f2202a = 0;
        this.f2206f = d1.a.f863a;
    }

    public final e a() {
        return new e((Account) this.c, (g.c) this.f2204d, (String) this.f2203b, (String) this.f2205e, (d1.a) this.f2206f);
    }

    public final String toString() {
        switch (this.f2202a) {
            case 4:
                return "RemoteEvent{snapshotVersion=" + ((a2.q) this.c) + ", targetChanges=" + ((Map) this.f2204d) + ", targetMismatches=" + ((Map) this.f2203b) + ", documentUpdates=" + ((Map) this.f2205e) + ", resolvedLimboDocuments=" + ((Set) this.f2206f) + '}';
            default:
                return super.toString();
        }
    }

    public d(FlutterMutatorsStack flutterMutatorsStack, Matrix matrix) {
        this.f2202a = 5;
        this.f2206f = flutterMutatorsStack;
        this.f2205e = f3.c.f1270e;
        this.c = matrix;
    }

    public d(FlutterMutatorsStack flutterMutatorsStack, Rect rect) {
        this.f2202a = 5;
        this.f2206f = flutterMutatorsStack;
        this.f2205e = f3.c.c;
        this.f2204d = rect;
    }

    public d(FlutterMutatorsStack flutterMutatorsStack, Rect rect, float[] fArr) {
        this.f2202a = 5;
        this.f2206f = flutterMutatorsStack;
        this.f2205e = f3.c.f1269d;
        this.f2204d = rect;
        this.f2203b = fArr;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, Iterable iterable, int i5) {
        this.f2202a = i5;
        this.c = obj;
        this.f2204d = obj2;
        this.f2203b = obj3;
        this.f2205e = obj4;
        this.f2206f = iterable;
    }
}
