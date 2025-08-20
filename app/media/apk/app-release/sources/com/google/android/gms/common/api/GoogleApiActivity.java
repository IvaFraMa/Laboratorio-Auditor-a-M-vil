package com.google.android.gms.common.api;

import a2.l;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import l0.a;
import l0.d;
import n0.e;
/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f580b = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f581a = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i5 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f581a = 0;
            setResult(i6, intent);
            if (booleanExtra) {
                e e6 = e.e(this);
                if (i6 != -1) {
                    if (i6 == 0) {
                        e6.f(new a(13, null), getIntent().getIntExtra("failing_client_id", -1));
                    }
                } else {
                    w0.e eVar = e6.f2065m;
                    eVar.sendMessage(eVar.obtainMessage(3));
                }
            }
        } else if (i5 == 2) {
            this.f581a = 0;
            setResult(i6, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f581a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f581a = bundle.getInt("resolution");
        }
        if (this.f581a != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                str = "Activity started without extras";
            } else {
                PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
                Integer num = (Integer) extras.get("error_code");
                if (pendingIntent == null && num == null) {
                    str = "Activity started without resolution";
                } else if (pendingIntent != null) {
                    try {
                        startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        this.f581a = 1;
                        return;
                    } catch (ActivityNotFoundException e6) {
                        if (extras.getBoolean("notify_manager", true)) {
                            e.e(this).f(new a(22, null), getIntent().getIntExtra("failing_client_id", -1));
                        } else {
                            String n5 = l.n("Activity not found while launching ", pendingIntent.toString(), ".");
                            if (Build.FINGERPRINT.contains("generic")) {
                                n5 = n5.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                            }
                            Log.e("GoogleApiActivity", n5, e6);
                        }
                        this.f581a = 1;
                    } catch (IntentSender.SendIntentException e7) {
                        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e7);
                    }
                } else {
                    t0.a.k(num);
                    d.f1891d.c(this, num.intValue(), this);
                    this.f581a = 1;
                    return;
                }
            }
            Log.e("GoogleApiActivity", str);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f581a);
        super.onSaveInstanceState(bundle);
    }
}
