package l0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
/* loaded from: classes.dex */
public final class b extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    public Dialog f1887a;

    /* renamed from: b  reason: collision with root package name */
    public DialogInterface.OnCancelListener f1888b;
    public AlertDialog c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f1888b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f1887a;
        if (dialog == null) {
            setShowsDialog(false);
            if (this.c == null) {
                Activity activity = getActivity();
                t0.a.k(activity);
                this.c = new AlertDialog.Builder(activity).create();
            }
            return this.c;
        }
        return dialog;
    }

    @Override // android.app.DialogFragment
    public final void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
