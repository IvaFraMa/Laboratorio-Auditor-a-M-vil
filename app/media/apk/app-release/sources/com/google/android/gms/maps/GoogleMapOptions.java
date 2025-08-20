package com.google.android.gms.maps;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import b1.d0;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import f.e;
import p0.a;
/* loaded from: classes.dex */
public final class GoogleMapOptions extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new d0(1);
    public Boolean c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f609d;

    /* renamed from: f  reason: collision with root package name */
    public CameraPosition f611f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f612g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f613h;

    /* renamed from: i  reason: collision with root package name */
    public Boolean f614i;

    /* renamed from: j  reason: collision with root package name */
    public Boolean f615j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f616k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f617l;

    /* renamed from: m  reason: collision with root package name */
    public Boolean f618m;

    /* renamed from: n  reason: collision with root package name */
    public Boolean f619n;

    /* renamed from: o  reason: collision with root package name */
    public Boolean f620o;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f623s;

    /* renamed from: e  reason: collision with root package name */
    public int f610e = -1;
    public Float p = null;

    /* renamed from: q  reason: collision with root package name */
    public Float f621q = null;

    /* renamed from: r  reason: collision with root package name */
    public LatLngBounds f622r = null;

    /* renamed from: t  reason: collision with root package name */
    public Integer f624t = null;

    /* renamed from: u  reason: collision with root package name */
    public String f625u = null;

    static {
        Color.argb(255, 236, 233, 225);
    }

    public final String toString() {
        e eVar = new e(this);
        eVar.l(Integer.valueOf(this.f610e), "MapType");
        eVar.l(this.f618m, "LiteMode");
        eVar.l(this.f611f, "Camera");
        eVar.l(this.f613h, "CompassEnabled");
        eVar.l(this.f612g, "ZoomControlsEnabled");
        eVar.l(this.f614i, "ScrollGesturesEnabled");
        eVar.l(this.f615j, "ZoomGesturesEnabled");
        eVar.l(this.f616k, "TiltGesturesEnabled");
        eVar.l(this.f617l, "RotateGesturesEnabled");
        eVar.l(this.f623s, "ScrollGesturesEnabledDuringRotateOrZoom");
        eVar.l(this.f619n, "MapToolbarEnabled");
        eVar.l(this.f620o, "AmbientEnabled");
        eVar.l(this.p, "MinZoomPreference");
        eVar.l(this.f621q, "MaxZoomPreference");
        eVar.l(this.f624t, "BackgroundColor");
        eVar.l(this.f622r, "LatLngBoundsForCameraTarget");
        eVar.l(this.c, "ZOrderOnTop");
        eVar.l(this.f609d, "UseViewLifecycleInFragment");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        byte D = m2.d0.D(this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(D);
        byte D2 = m2.d0.D(this.f609d);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(D2);
        int i6 = this.f610e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeInt(i6);
        t0.a.Z(parcel, 5, this.f611f, i5);
        byte D3 = m2.d0.D(this.f612g);
        t0.a.i0(parcel, 6, 4);
        parcel.writeInt(D3);
        byte D4 = m2.d0.D(this.f613h);
        t0.a.i0(parcel, 7, 4);
        parcel.writeInt(D4);
        byte D5 = m2.d0.D(this.f614i);
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(D5);
        byte D6 = m2.d0.D(this.f615j);
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(D6);
        byte D7 = m2.d0.D(this.f616k);
        t0.a.i0(parcel, 10, 4);
        parcel.writeInt(D7);
        byte D8 = m2.d0.D(this.f617l);
        t0.a.i0(parcel, 11, 4);
        parcel.writeInt(D8);
        byte D9 = m2.d0.D(this.f618m);
        t0.a.i0(parcel, 12, 4);
        parcel.writeInt(D9);
        byte D10 = m2.d0.D(this.f619n);
        t0.a.i0(parcel, 14, 4);
        parcel.writeInt(D10);
        byte D11 = m2.d0.D(this.f620o);
        t0.a.i0(parcel, 15, 4);
        parcel.writeInt(D11);
        t0.a.W(parcel, 16, this.p);
        t0.a.W(parcel, 17, this.f621q);
        t0.a.Z(parcel, 18, this.f622r, i5);
        byte D12 = m2.d0.D(this.f623s);
        t0.a.i0(parcel, 19, 4);
        parcel.writeInt(D12);
        Integer num = this.f624t;
        if (num != null) {
            t0.a.i0(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        t0.a.a0(parcel, 21, this.f625u);
        t0.a.h0(parcel, f02);
    }
}
