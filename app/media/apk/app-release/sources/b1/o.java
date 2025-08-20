package b1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public class o extends p0.a {
    public static final Parcelable.Creator<o> CREATOR = new y.a(26);
    public LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public String f349d;

    /* renamed from: e  reason: collision with root package name */
    public String f350e;

    /* renamed from: f  reason: collision with root package name */
    public b f351f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f354i;
    public float p;

    /* renamed from: r  reason: collision with root package name */
    public View f362r;

    /* renamed from: s  reason: collision with root package name */
    public int f363s;

    /* renamed from: t  reason: collision with root package name */
    public String f364t;

    /* renamed from: u  reason: collision with root package name */
    public float f365u;

    /* renamed from: g  reason: collision with root package name */
    public float f352g = 0.5f;

    /* renamed from: h  reason: collision with root package name */
    public float f353h = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    public boolean f355j = true;

    /* renamed from: k  reason: collision with root package name */
    public boolean f356k = false;

    /* renamed from: l  reason: collision with root package name */
    public float f357l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    public float f358m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    public float f359n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    public float f360o = 1.0f;

    /* renamed from: q  reason: collision with root package name */
    public int f361q = 0;

    public final void a(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.c = latLng;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        IBinder asBinder;
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        t0.a.a0(parcel, 3, this.f349d);
        t0.a.a0(parcel, 4, this.f350e);
        b bVar = this.f351f;
        if (bVar == null) {
            asBinder = null;
        } else {
            asBinder = bVar.f311a.asBinder();
        }
        t0.a.X(parcel, 5, asBinder);
        float f6 = this.f352g;
        t0.a.i0(parcel, 6, 4);
        parcel.writeFloat(f6);
        float f7 = this.f353h;
        t0.a.i0(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z5 = this.f354i;
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f355j;
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f356k;
        t0.a.i0(parcel, 10, 4);
        parcel.writeInt(z7 ? 1 : 0);
        float f8 = this.f357l;
        t0.a.i0(parcel, 11, 4);
        parcel.writeFloat(f8);
        float f9 = this.f358m;
        t0.a.i0(parcel, 12, 4);
        parcel.writeFloat(f9);
        float f10 = this.f359n;
        t0.a.i0(parcel, 13, 4);
        parcel.writeFloat(f10);
        float f11 = this.f360o;
        t0.a.i0(parcel, 14, 4);
        parcel.writeFloat(f11);
        float f12 = this.p;
        t0.a.i0(parcel, 15, 4);
        parcel.writeFloat(f12);
        t0.a.i0(parcel, 17, 4);
        parcel.writeInt(this.f361q);
        t0.a.X(parcel, 18, new u0.b(this.f362r));
        int i6 = this.f363s;
        t0.a.i0(parcel, 19, 4);
        parcel.writeInt(i6);
        t0.a.a0(parcel, 20, this.f364t);
        t0.a.i0(parcel, 21, 4);
        parcel.writeFloat(this.f365u);
        t0.a.h0(parcel, f02);
    }
}
