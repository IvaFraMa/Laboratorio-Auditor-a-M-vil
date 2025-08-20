package b3;

import a1.q;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import j3.o;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import x4.x;
import y0.p;
import z0.s;
import z0.t;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public Object f442a;

    /* renamed from: b  reason: collision with root package name */
    public Object f443b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f444d;

    /* renamed from: e  reason: collision with root package name */
    public Object f445e;

    /* renamed from: f  reason: collision with root package name */
    public Object f446f;

    /* renamed from: g  reason: collision with root package name */
    public Object f447g;

    /* renamed from: h  reason: collision with root package name */
    public Serializable f448h;

    public final boolean a(int i5, int i6, Intent intent) {
        String str;
        Iterator it = new HashSet((Set) this.f444d).iterator();
        while (true) {
            boolean z5 = false;
            while (it.hasNext()) {
                HashMap hashMap = ((m3.a) it.next()).f2030d;
                if (!hashMap.containsKey(Integer.valueOf(i5))) {
                    if (z5) {
                    }
                } else {
                    if (i6 == -1) {
                        str = intent.getStringExtra("android.intent.extra.PROCESS_TEXT");
                    } else {
                        str = null;
                    }
                    ((i3.j) ((o) hashMap.remove(Integer.valueOf(i5)))).c(str);
                }
                z5 = true;
            }
            return z5;
        }
    }

    public final void b(Bundle bundle) {
        for (s3.i iVar : (Set) this.f448h) {
            if (!iVar.f2740n) {
                t tVar = iVar.f2731e.f4400a;
                s sVar = tVar.f4409a;
                if (sVar != null) {
                    try {
                        Bundle bundle2 = new Bundle();
                        x.T(bundle, bundle2);
                        q qVar = sVar.f4408b;
                        Parcel c = qVar.c();
                        p.c(c, bundle2);
                        Parcel b6 = qVar.b(c, 7);
                        if (b6.readInt() != 0) {
                            bundle2.readFromParcel(b6);
                        }
                        b6.recycle();
                        x.T(bundle2, bundle);
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                } else {
                    Bundle bundle3 = tVar.f4410b;
                    if (bundle3 != null) {
                        bundle.putAll(bundle3);
                    }
                }
            }
        }
    }
}
