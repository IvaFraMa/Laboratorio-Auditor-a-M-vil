package l0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.example.proyectomovilesii.R;
import java.util.ArrayList;
import java.util.Iterator;
import m2.d0;
/* loaded from: classes.dex */
public final class d extends e {
    public static final Object c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final d f1891d = new Object();

    public static AlertDialog d(Context context, int i5, o0.q qVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i5 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843529, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(o0.n.c(context, i5));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String b6 = o0.n.b(context, i5);
        if (b6 != null) {
            builder.setPositiveButton(b6, qVar);
        }
        String d6 = o0.n.d(context, i5);
        if (d6 != null) {
            builder.setTitle(d6);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i5)), new IllegalArgumentException());
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        b bVar = new b();
        if (alertDialog != null) {
            alertDialog.setOnCancelListener(null);
            alertDialog.setOnDismissListener(null);
            bVar.f1887a = alertDialog;
            if (onCancelListener != null) {
                bVar.f1888b = onCancelListener;
            }
            bVar.show(fragmentManager, str);
            return;
        }
        throw new NullPointerException("Cannot display null dialog");
    }

    @Override // l0.e
    public final Intent a(Context context, int i5, String str) {
        return super.a(context, i5, str);
    }

    @Override // l0.e
    public final int b(Context context, int i5) {
        return super.b(context, i5);
    }

    public final void c(Activity activity, int i5, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog d6 = d(activity, i5, new o0.o(activity, super.a(activity, i5, "d")), onCancelListener);
        if (d6 == null) {
            return;
        }
        e(activity, d6, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [i.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence, long[], android.net.Uri, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, i.d] */
    public final void f(Context context, int i5, PendingIntent pendingIntent) {
        NotificationManager notificationManager;
        ?? r32;
        int i6;
        Bundle bundle;
        int i7;
        ArrayList arrayList;
        Notification.Action.Builder e6;
        Icon icon;
        int i8;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i5), null), new IllegalArgumentException());
        if (i5 == 18) {
            new l(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i5 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            String f6 = i5 == 6 ? o0.n.f(context, "common_google_play_services_resolution_required_title") : o0.n.d(context, i5);
            if (f6 == null) {
                f6 = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            String e7 = (i5 == 6 || i5 == 19) ? o0.n.e(context, "common_google_play_services_resolution_required_text", o0.n.a(context)) : o0.n.c(context, i5);
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            t0.a.k(systemService);
            NotificationManager notificationManager2 = (NotificationManager) systemService;
            ?? obj = new Object();
            ArrayList arrayList2 = new ArrayList();
            obj.f1438b = arrayList2;
            obj.c = new ArrayList();
            obj.f1439d = new ArrayList();
            obj.f1444i = true;
            obj.f1446k = false;
            Notification notification = new Notification();
            obj.f1450o = notification;
            obj.f1437a = context;
            obj.f1448m = null;
            notification.when = System.currentTimeMillis();
            notification.audioStreamType = -1;
            obj.f1443h = 0;
            obj.p = new ArrayList();
            obj.f1449n = true;
            obj.f1446k = true;
            notification.flags |= 16;
            obj.f1440e = i.e.a(f6);
            ?? obj2 = new Object();
            obj2.f1436b = i.e.a(e7);
            obj.b(obj2);
            PackageManager packageManager = context.getPackageManager();
            if (d0.f1978f == null) {
                d0.f1978f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            }
            if (d0.f1978f.booleanValue()) {
                notification.icon = context.getApplicationInfo().icon;
                obj.f1443h = 2;
                if (d0.u(context)) {
                    arrayList2.add(new i.c(resources.getString(R.string.common_open_on_phone), pendingIntent));
                } else {
                    obj.f1442g = pendingIntent;
                }
            } else {
                notification.icon = 17301642;
                notification.tickerText = i.e.a(resources.getString(R.string.common_google_play_services_notification_ticker));
                notification.when = System.currentTimeMillis();
                obj.f1442g = pendingIntent;
                obj.f1441f = i.e.a(e7);
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 26) {
                if (i9 >= 26) {
                    synchronized (c) {
                    }
                    notificationChannel = notificationManager2.getNotificationChannel("com.google.android.gms.availability");
                    String string = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
                    if (notificationChannel == null) {
                        notificationManager2.createNotificationChannel(io.flutter.view.k.b(string));
                    } else {
                        name = notificationChannel.getName();
                        if (!string.contentEquals(name)) {
                            notificationChannel.setName(string);
                            notificationManager2.createNotificationChannel(notificationChannel);
                        }
                    }
                    obj.f1448m = "com.google.android.gms.availability";
                } else {
                    throw new IllegalStateException();
                }
            }
            new ArrayList();
            Bundle bundle2 = new Bundle();
            Context context2 = obj.f1437a;
            int i10 = Build.VERSION.SDK_INT;
            Notification.Builder a6 = i10 >= 26 ? i.k.a(context2, obj.f1448m) : new Notification.Builder(obj.f1437a);
            Notification notification2 = obj.f1450o;
            a6.setWhen(notification2.when).setSmallIcon(notification2.icon, notification2.iconLevel).setContent(notification2.contentView).setTicker(notification2.tickerText, null).setVibrate(notification2.vibrate).setLights(notification2.ledARGB, notification2.ledOnMS, notification2.ledOffMS).setOngoing((notification2.flags & 2) != 0).setOnlyAlertOnce((notification2.flags & 8) != 0).setAutoCancel((notification2.flags & 16) != 0).setDefaults(notification2.defaults).setContentTitle(obj.f1440e).setContentText(obj.f1441f).setContentInfo(null).setContentIntent(obj.f1442g).setDeleteIntent(notification2.deleteIntent).setFullScreenIntent(null, (notification2.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
            int i11 = 23;
            if (i10 < 23) {
                a6.setLargeIcon((Bitmap) null);
            } else {
                i.i.b(a6, null);
            }
            a6.setSubText(null).setUsesChronometer(false).setPriority(obj.f1443h);
            Iterator it = obj.f1438b.iterator();
            while (it.hasNext()) {
                i.c cVar = (i.c) it.next();
                int i12 = Build.VERSION.SDK_INT;
                if (cVar.f1431b == null && (i8 = cVar.f1433e) != 0) {
                    cVar.f1431b = IconCompat.b(i8);
                }
                IconCompat iconCompat = cVar.f1431b;
                PendingIntent pendingIntent2 = cVar.f1435g;
                CharSequence charSequence = cVar.f1434f;
                if (i12 >= i11) {
                    if (iconCompat == null) {
                        icon = null;
                    } else if (i12 < i11) {
                        throw new UnsupportedOperationException("This method is only supported on API level 23+");
                    } else {
                        icon = l.a.c(iconCompat, null);
                    }
                    e6 = i.i.a(icon, charSequence, pendingIntent2);
                } else {
                    e6 = i.g.e(iconCompat != null ? iconCompat.c() : 0, charSequence, pendingIntent2);
                }
                Bundle bundle3 = cVar.f1430a;
                Bundle bundle4 = bundle3 != null ? new Bundle(bundle3) : new Bundle();
                boolean z5 = cVar.c;
                bundle4.putBoolean("android.support.allowGeneratedReplies", z5);
                if (i12 >= 24) {
                    i.j.a(e6, z5);
                }
                bundle4.putInt("android.support.action.semanticAction", 0);
                if (i12 >= 28) {
                    i.l.b(e6, 0);
                }
                if (i12 >= 29) {
                    i.m.c(e6, false);
                }
                if (i12 >= 31) {
                    i.n.a(e6, false);
                }
                bundle4.putBoolean("android.support.action.showsUserInterface", cVar.f1432d);
                i.g.b(e6, bundle4);
                i.g.a(a6, i.g.d(e6));
                i11 = 23;
            }
            Bundle bundle5 = obj.f1447l;
            if (bundle5 != null) {
                bundle2.putAll(bundle5);
            }
            int i13 = Build.VERSION.SDK_INT;
            a6.setShowWhen(obj.f1444i);
            i.g.i(a6, obj.f1446k);
            i.g.g(a6, null);
            i.g.j(a6, null);
            i.g.h(a6, false);
            i.h.b(a6, null);
            i.h.c(a6, 0);
            i.h.f(a6, 0);
            i.h.d(a6, null);
            i.h.e(a6, notification2.sound, notification2.audioAttributes);
            ArrayList arrayList3 = obj.c;
            ArrayList<String> arrayList4 = obj.p;
            if (i13 < 28) {
                if (arrayList3 == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(arrayList3.size());
                    Iterator it2 = arrayList3.iterator();
                    if (it2.hasNext()) {
                        a2.l.u(it2.next());
                        throw null;
                    }
                }
                if (arrayList != null) {
                    if (arrayList4 == null) {
                        arrayList4 = arrayList;
                    } else {
                        g.c cVar2 = new g.c(arrayList4.size() + arrayList.size());
                        cVar2.addAll(arrayList);
                        cVar2.addAll(arrayList4);
                        arrayList4 = new ArrayList(cVar2);
                    }
                }
            }
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                for (String str : arrayList4) {
                    i.h.a(a6, str);
                }
            }
            ArrayList arrayList5 = obj.f1439d;
            if (arrayList5.size() > 0) {
                if (obj.f1447l == null) {
                    obj.f1447l = new Bundle();
                }
                Bundle bundle6 = obj.f1447l.getBundle("android.car.EXTENSIONS");
                if (bundle6 == null) {
                    bundle6 = new Bundle();
                }
                Bundle bundle7 = new Bundle(bundle6);
                Bundle bundle8 = new Bundle();
                int i14 = 0;
                while (i14 < arrayList5.size()) {
                    String num = Integer.toString(i14);
                    ArrayList arrayList6 = arrayList5;
                    i.c cVar3 = (i.c) arrayList5.get(i14);
                    Bundle bundle9 = new Bundle();
                    NotificationManager notificationManager3 = notificationManager2;
                    if (cVar3.f1431b == null && (i7 = cVar3.f1433e) != 0) {
                        cVar3.f1431b = IconCompat.b(i7);
                    }
                    IconCompat iconCompat2 = cVar3.f1431b;
                    bundle9.putInt("icon", iconCompat2 != null ? iconCompat2.c() : 0);
                    bundle9.putCharSequence("title", cVar3.f1434f);
                    bundle9.putParcelable("actionIntent", cVar3.f1435g);
                    Bundle bundle10 = cVar3.f1430a;
                    Bundle bundle11 = bundle10 != null ? new Bundle(bundle10) : new Bundle();
                    bundle11.putBoolean("android.support.allowGeneratedReplies", cVar3.c);
                    bundle9.putBundle("extras", bundle11);
                    bundle9.putParcelableArray("remoteInputs", null);
                    bundle9.putBoolean("showsUserInterface", cVar3.f1432d);
                    bundle9.putInt("semanticAction", 0);
                    bundle8.putBundle(num, bundle9);
                    i14++;
                    notificationManager2 = notificationManager3;
                    arrayList5 = arrayList6;
                }
                notificationManager = notificationManager2;
                bundle6.putBundle("invisible_actions", bundle8);
                bundle7.putBundle("invisible_actions", bundle8);
                if (obj.f1447l == null) {
                    obj.f1447l = new Bundle();
                }
                obj.f1447l.putBundle("android.car.EXTENSIONS", bundle6);
                bundle2.putBundle("android.car.EXTENSIONS", bundle7);
            } else {
                notificationManager = notificationManager2;
            }
            int i15 = Build.VERSION.SDK_INT;
            if (i15 >= 24) {
                a6.setExtras(obj.f1447l);
                r32 = 0;
                i.j.e(a6, null);
            } else {
                r32 = 0;
            }
            if (i15 >= 26) {
                i.k.b(a6, 0);
                i.k.e(a6, r32);
                i.k.f(a6, r32);
                i.k.g(a6, 0L);
                i.k.d(a6, 0);
                if (!TextUtils.isEmpty(obj.f1448m)) {
                    a6.setSound(r32).setDefaults(0).setLights(0, 0, 0).setVibrate(r32);
                }
            }
            if (i15 >= 28) {
                Iterator it3 = arrayList3.iterator();
                if (it3.hasNext()) {
                    a2.l.u(it3.next());
                    throw null;
                }
            }
            if (i15 >= 29) {
                i.m.a(a6, obj.f1449n);
                i.m.b(a6, null);
            }
            i.f fVar = obj.f1445j;
            if (fVar != null) {
                new Notification.BigTextStyle(a6).setBigContentTitle(null).bigText(((i.d) fVar).f1436b);
            }
            if (i9 < 26 && i9 < 24) {
                a6.setExtras(bundle2);
            }
            Notification build = a6.build();
            if (fVar != null) {
                obj.f1445j.getClass();
            }
            if (fVar != null && (bundle = build.extras) != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
            }
            if (i5 == 1 || i5 == 2 || i5 == 3) {
                i.f1894a.set(false);
                i6 = 10436;
            } else {
                i6 = 39789;
            }
            notificationManager.notify(i6, build);
        }
    }

    public final void g(Activity activity, n0.g gVar, int i5, n0.l lVar) {
        AlertDialog d6 = d(activity, i5, new o0.p(super.a(activity, i5, "d"), gVar), lVar);
        if (d6 == null) {
            return;
        }
        e(activity, d6, "GooglePlayServicesErrorDialog", lVar);
    }
}
