package a3;

import android.util.LongSparseArray;
import android.view.KeyEvent;
import java.util.HashMap;
import java.util.PriorityQueue;
/* loaded from: classes.dex */
public final class z implements f0 {
    public static z c;

    /* renamed from: a  reason: collision with root package name */
    public final Object f153a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f154b;

    public z() {
        this.f153a = new LongSparseArray();
        this.f154b = new PriorityQueue();
    }

    @Override // a3.f0
    public final void a(KeyEvent keyEvent, e0 e0Var) {
        String str;
        int action = keyEvent.getAction();
        boolean z5 = true;
        if (action != 0 && action != 1) {
            e0Var.a(false);
            return;
        }
        Character b6 = ((com.google.protobuf.j) this.f154b).b(keyEvent.getUnicodeChar());
        if (action == 0) {
            z5 = false;
        }
        p1.a aVar = new p1.a(8, e0Var);
        q.w wVar = (q.w) ((l0.j) this.f153a).f1897b;
        HashMap hashMap = new HashMap();
        if (z5) {
            str = "keyup";
        } else {
            str = "keydown";
        }
        hashMap.put("type", str);
        hashMap.put("keymap", "android");
        hashMap.put("flags", Integer.valueOf(keyEvent.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        if (b6 != null) {
            hashMap.put("character", b6.toString());
        }
        hashMap.put("source", Integer.valueOf(keyEvent.getSource()));
        hashMap.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        hashMap.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        wVar.h(hashMap, new p1.a(9, aVar));
    }

    public z(l0.j jVar) {
        this.f154b = new com.google.protobuf.j();
        this.f153a = jVar;
    }
}
