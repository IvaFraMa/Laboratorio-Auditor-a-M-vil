package m3;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import b3.d;
import i3.j;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import l1.k;
import q.w;
/* loaded from: classes.dex */
public class a implements g3.a, h3.a {

    /* renamed from: a  reason: collision with root package name */
    public final PackageManager f2028a;

    /* renamed from: b  reason: collision with root package name */
    public d f2029b;
    public HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f2030d = new HashMap();

    public a(w wVar) {
        this.f2028a = (PackageManager) wVar.f2502b;
        wVar.c = this;
    }

    @Override // g3.a
    public final void a(k kVar) {
    }

    @Override // g3.a
    public final void b(k kVar) {
    }

    @Override // h3.a
    public final void c() {
        ((Set) this.f2029b.f444d).remove(this);
        this.f2029b = null;
    }

    @Override // h3.a
    public final void d(d dVar) {
        this.f2029b = dVar;
        ((Set) dVar.f444d).add(this);
    }

    @Override // h3.a
    public final void e() {
        ((Set) this.f2029b.f444d).remove(this);
        this.f2029b = null;
    }

    @Override // h3.a
    public final void f(d dVar) {
        this.f2029b = dVar;
        ((Set) dVar.f444d).add(this);
    }

    public final void g(String str, String str2, boolean z5, j jVar) {
        if (this.f2029b == null) {
            jVar.a("error", "Plugin not bound to an Activity", null);
        } else if (Build.VERSION.SDK_INT < 23) {
            jVar.a("error", "Android version not supported", null);
        } else {
            HashMap hashMap = this.c;
            if (hashMap == null) {
                jVar.a("error", "Can not process text actions before calling queryTextActions", null);
                return;
            }
            ResolveInfo resolveInfo = (ResolveInfo) hashMap.get(str);
            if (resolveInfo == null) {
                jVar.a("error", "Text processing activity not found", null);
                return;
            }
            Integer valueOf = Integer.valueOf(jVar.hashCode());
            this.f2030d.put(valueOf, jVar);
            Intent intent = new Intent();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            intent.setAction("android.intent.action.PROCESS_TEXT");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
            intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z5);
            ((Activity) this.f2029b.f442a).startActivityForResult(intent, valueOf.intValue());
        }
    }

    public final HashMap h() {
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        HashMap hashMap = this.c;
        PackageManager packageManager = this.f2028a;
        if (hashMap == null) {
            this.c = new HashMap();
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 23) {
                Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
                if (i5 >= 33) {
                    of = PackageManager.ResolveInfoFlags.of(0L);
                    queryIntentActivities = packageManager.queryIntentActivities(type, of);
                } else {
                    queryIntentActivities = packageManager.queryIntentActivities(type, 0);
                }
                for (ResolveInfo resolveInfo : queryIntentActivities) {
                    String str = resolveInfo.activityInfo.name;
                    resolveInfo.loadLabel(packageManager).toString();
                    this.c.put(str, resolveInfo);
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (String str2 : this.c.keySet()) {
            hashMap2.put(str2, ((ResolveInfo) this.c.get(str2)).loadLabel(packageManager).toString());
        }
        return hashMap2;
    }
}
