package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import y.b;
import y.c;
import y.d;
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVar = remoteActionCompat.f233a;
        boolean z5 = true;
        if (bVar.e(1)) {
            dVar = bVar.g();
        }
        remoteActionCompat.f233a = (IconCompat) dVar;
        CharSequence charSequence = remoteActionCompat.f234b;
        if (bVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f4241e);
        }
        remoteActionCompat.f234b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (bVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f4241e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.f235d = (PendingIntent) bVar.f(remoteActionCompat.f235d, 4);
        boolean z6 = remoteActionCompat.f236e;
        if (bVar.e(5)) {
            if (((c) bVar).f4241e.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        remoteActionCompat.f236e = z6;
        boolean z7 = remoteActionCompat.f237f;
        if (bVar.e(6)) {
            if (((c) bVar).f4241e.readInt() == 0) {
                z5 = false;
            }
            z7 = z5;
        }
        remoteActionCompat.f237f = z7;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f233a;
        bVar.h(1);
        bVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f234b;
        bVar.h(2);
        Parcel parcel = ((c) bVar).f4241e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        bVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f235d;
        bVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z5 = remoteActionCompat.f236e;
        bVar.h(5);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = remoteActionCompat.f237f;
        bVar.h(6);
        parcel.writeInt(z6 ? 1 : 0);
    }
}
