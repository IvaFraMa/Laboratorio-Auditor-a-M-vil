package i;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public Context f1437a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f1438b;
    public ArrayList c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f1439d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f1440e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f1441f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f1442g;

    /* renamed from: h  reason: collision with root package name */
    public int f1443h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1444i;

    /* renamed from: j  reason: collision with root package name */
    public f f1445j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1446k;

    /* renamed from: l  reason: collision with root package name */
    public Bundle f1447l;

    /* renamed from: m  reason: collision with root package name */
    public String f1448m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1449n;

    /* renamed from: o  reason: collision with root package name */
    public Notification f1450o;
    public ArrayList p;

    public static CharSequence a(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    public final void b(d dVar) {
        if (this.f1445j != dVar) {
            this.f1445j = dVar;
            if (dVar.f1451a != this) {
                dVar.f1451a = this;
                b(dVar);
            }
        }
    }
}
