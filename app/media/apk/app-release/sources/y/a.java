package y;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import b1.b0;
import b1.m;
import b1.o;
import b1.p;
import b1.t;
import b1.v;
import b1.w;
import b1.x;
import b1.z;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import m2.a2;
import m2.h2;
import o0.c0;
import o0.f;
import o0.g;
import o0.i;
import o0.k;
import o0.l;
import o0.r;
import o0.s;
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4237a;

    public /* synthetic */ a(int i5) {
        this.f4237a = i5;
    }

    public static void a(g gVar, Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        int i6 = gVar.c;
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(i6);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(gVar.f2230d);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(gVar.f2231e);
        t0.a.a0(parcel, 4, gVar.f2232f);
        t0.a.X(parcel, 5, gVar.f2233g);
        t0.a.b0(parcel, 6, gVar.f2234h, i5);
        Bundle bundle = gVar.f2235i;
        if (bundle != null) {
            int f03 = t0.a.f0(parcel, 7);
            parcel.writeBundle(bundle);
            t0.a.h0(parcel, f03);
        }
        t0.a.Z(parcel, 8, gVar.f2236j, i5);
        t0.a.b0(parcel, 10, gVar.f2237k, i5);
        t0.a.b0(parcel, 11, gVar.f2238l, i5);
        t0.a.i0(parcel, 12, 4);
        parcel.writeInt(gVar.f2239m ? 1 : 0);
        t0.a.i0(parcel, 13, 4);
        parcel.writeInt(gVar.f2240n);
        boolean z5 = gVar.f2241o;
        t0.a.i0(parcel, 14, 4);
        parcel.writeInt(z5 ? 1 : 0);
        t0.a.a0(parcel, 15, gVar.p);
        t0.a.h0(parcel, f02);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 822
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r39) {
        /*
            Method dump skipped, instructions count: 3048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.a.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f4237a) {
            case 0:
                return new ParcelImpl[i5];
            case 1:
                return new GoogleSignInAccount[i5];
            case 2:
                return new Scope[i5];
            case 3:
                return new Status[i5];
            case 4:
                return new l[i5];
            case 5:
                return new i[i5];
            case 6:
                return new r[i5];
            case 7:
                return new s[i5];
            case 8:
                return new k[i5];
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new c0[i5];
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new f[i5];
            case 11:
                return new g[i5];
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new l0.a[i5];
            case 13:
                return new l0.c[i5];
            case 14:
                return new CameraPosition[i5];
            case 15:
                return new v[i5];
            case 16:
                return new w[i5];
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new x[i5];
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new z[i5];
            case 19:
                return new b0[i5];
            case 20:
                return new b1.d[i5];
            case 21:
                return new b1.f[i5];
            case 22:
                return new b1.k[i5];
            case 23:
                return new LatLngBounds[i5];
            case 24:
                return new LatLng[i5];
            case 25:
                return new m[i5];
            case 26:
                return new o[i5];
            case 27:
                return new p[i5];
            case 28:
                return new b1.r[i5];
            default:
                return new t[i5];
        }
    }
}
