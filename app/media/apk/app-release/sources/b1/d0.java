package b1;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class d0 implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f319a;

    public /* synthetic */ d0(int i5) {
        this.f319a = i5;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, com.google.android.gms.maps.GoogleMapOptions] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i5 = 0;
        switch (this.f319a) {
            case 0:
                int P = x4.x.P(parcel);
                IBinder iBinder = null;
                while (parcel.dataPosition() < P) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        x4.x.J(parcel, readInt);
                    } else {
                        iBinder = x4.x.G(parcel, readInt);
                    }
                }
                x4.x.l(parcel, P);
                return new u(iBinder);
            case 1:
                int P2 = x4.x.P(parcel);
                byte b6 = -1;
                byte b7 = -1;
                CameraPosition cameraPosition = null;
                byte b8 = -1;
                byte b9 = -1;
                byte b10 = -1;
                byte b11 = -1;
                byte b12 = -1;
                byte b13 = -1;
                byte b14 = -1;
                byte b15 = -1;
                byte b16 = -1;
                Float f6 = null;
                Float f7 = null;
                LatLngBounds latLngBounds = null;
                byte b17 = -1;
                Integer num = null;
                String str = null;
                while (parcel.dataPosition() < P2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            b6 = x4.x.D(parcel, readInt2);
                            break;
                        case 3:
                            b7 = x4.x.D(parcel, readInt2);
                            break;
                        case 4:
                            i5 = x4.x.H(parcel, readInt2);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) x4.x.f(parcel, readInt2, CameraPosition.CREATOR);
                            break;
                        case 6:
                            b8 = x4.x.D(parcel, readInt2);
                            break;
                        case 7:
                            b9 = x4.x.D(parcel, readInt2);
                            break;
                        case '\b':
                            b10 = x4.x.D(parcel, readInt2);
                            break;
                        case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            b11 = x4.x.D(parcel, readInt2);
                            break;
                        case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            b12 = x4.x.D(parcel, readInt2);
                            break;
                        case 11:
                            b13 = x4.x.D(parcel, readInt2);
                            break;
                        case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            b14 = x4.x.D(parcel, readInt2);
                            break;
                        case '\r':
                        default:
                            x4.x.J(parcel, readInt2);
                            break;
                        case 14:
                            b15 = x4.x.D(parcel, readInt2);
                            break;
                        case 15:
                            b16 = x4.x.D(parcel, readInt2);
                            break;
                        case 16:
                            f6 = x4.x.F(parcel, readInt2);
                            break;
                        case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            f7 = x4.x.F(parcel, readInt2);
                            break;
                        case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            latLngBounds = (LatLngBounds) x4.x.f(parcel, readInt2, LatLngBounds.CREATOR);
                            break;
                        case 19:
                            b17 = x4.x.D(parcel, readInt2);
                            break;
                        case 20:
                            int I = x4.x.I(parcel, readInt2);
                            if (I == 0) {
                                num = null;
                                break;
                            } else {
                                x4.x.S(parcel, I);
                                num = Integer.valueOf(parcel.readInt());
                                break;
                            }
                        case 21:
                            str = x4.x.g(parcel, readInt2);
                            break;
                    }
                }
                x4.x.l(parcel, P2);
                ?? obj = new Object();
                obj.f610e = -1;
                obj.p = null;
                obj.f621q = null;
                obj.f622r = null;
                obj.f624t = null;
                obj.f625u = null;
                obj.c = m2.d0.E(b6);
                obj.f609d = m2.d0.E(b7);
                obj.f610e = i5;
                obj.f611f = cameraPosition;
                obj.f612g = m2.d0.E(b8);
                obj.f613h = m2.d0.E(b9);
                obj.f614i = m2.d0.E(b10);
                obj.f615j = m2.d0.E(b11);
                obj.f616k = m2.d0.E(b12);
                obj.f617l = m2.d0.E(b13);
                obj.f618m = m2.d0.E(b14);
                obj.f619n = m2.d0.E(b15);
                obj.f620o = m2.d0.E(b16);
                obj.p = f6;
                obj.f621q = f7;
                obj.f622r = latLngBounds;
                obj.f623s = m2.d0.E(b17);
                obj.f624t = num;
                obj.f625u = str;
                return obj;
            case 2:
                int P3 = x4.x.P(parcel);
                int i6 = 0;
                Intent intent = null;
                while (parcel.dataPosition() < P3) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                x4.x.J(parcel, readInt3);
                            } else {
                                intent = (Intent) x4.x.f(parcel, readInt3, Intent.CREATOR);
                            }
                        } else {
                            i6 = x4.x.H(parcel, readInt3);
                        }
                    } else {
                        i5 = x4.x.H(parcel, readInt3);
                    }
                }
                x4.x.l(parcel, P3);
                return new e1.b(i5, i6, intent);
            case 3:
                int P4 = x4.x.P(parcel);
                ArrayList<String> arrayList = null;
                String str2 = null;
                while (parcel.dataPosition() < P4) {
                    int readInt4 = parcel.readInt();
                    char c6 = (char) readInt4;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            x4.x.J(parcel, readInt4);
                        } else {
                            str2 = x4.x.g(parcel, readInt4);
                        }
                    } else {
                        int I2 = x4.x.I(parcel, readInt4);
                        int dataPosition = parcel.dataPosition();
                        if (I2 == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(dataPosition + I2);
                            arrayList = createStringArrayList;
                        }
                    }
                }
                x4.x.l(parcel, P4);
                return new e1.g(str2, arrayList);
            case 4:
                int P5 = x4.x.P(parcel);
                o0.r rVar = null;
                while (parcel.dataPosition() < P5) {
                    int readInt5 = parcel.readInt();
                    char c7 = (char) readInt5;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            x4.x.J(parcel, readInt5);
                        } else {
                            rVar = (o0.r) x4.x.f(parcel, readInt5, o0.r.CREATOR);
                        }
                    } else {
                        i5 = x4.x.H(parcel, readInt5);
                    }
                }
                x4.x.l(parcel, P5);
                return new e1.h(i5, rVar);
            default:
                int P6 = x4.x.P(parcel);
                l0.a aVar = null;
                o0.s sVar = null;
                while (parcel.dataPosition() < P6) {
                    int readInt6 = parcel.readInt();
                    char c8 = (char) readInt6;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                x4.x.J(parcel, readInt6);
                            } else {
                                sVar = (o0.s) x4.x.f(parcel, readInt6, o0.s.CREATOR);
                            }
                        } else {
                            aVar = (l0.a) x4.x.f(parcel, readInt6, l0.a.CREATOR);
                        }
                    } else {
                        i5 = x4.x.H(parcel, readInt6);
                    }
                }
                x4.x.l(parcel, P6);
                return new e1.i(i5, aVar, sVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        switch (this.f319a) {
            case 0:
                return new u[i5];
            case 1:
                return new GoogleMapOptions[i5];
            case 2:
                return new e1.b[i5];
            case 3:
                return new e1.g[i5];
            case 4:
                return new e1.h[i5];
            default:
                return new e1.i[i5];
        }
    }
}
