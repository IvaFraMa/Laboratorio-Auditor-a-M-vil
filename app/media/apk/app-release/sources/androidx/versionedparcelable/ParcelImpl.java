package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import y.a;
import y.c;
import y.d;
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(0);
    public final d c;

    public ParcelImpl(Parcel parcel) {
        this.c = new c(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new c(parcel).i(this.c);
    }
}
