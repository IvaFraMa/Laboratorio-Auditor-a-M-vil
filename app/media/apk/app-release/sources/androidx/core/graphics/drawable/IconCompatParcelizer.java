package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import y.b;
import y.c;
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(b bVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i5 = iconCompat.f239a;
        if (bVar.e(1)) {
            i5 = ((c) bVar).f4241e.readInt();
        }
        iconCompat.f239a = i5;
        byte[] bArr = iconCompat.c;
        if (bVar.e(2)) {
            Parcel parcel = ((c) bVar).f4241e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.f241d = bVar.f(iconCompat.f241d, 3);
        int i6 = iconCompat.f242e;
        if (bVar.e(4)) {
            i6 = ((c) bVar).f4241e.readInt();
        }
        iconCompat.f242e = i6;
        int i7 = iconCompat.f243f;
        if (bVar.e(5)) {
            i7 = ((c) bVar).f4241e.readInt();
        }
        iconCompat.f243f = i7;
        iconCompat.f244g = (ColorStateList) bVar.f(iconCompat.f244g, 6);
        String str = iconCompat.f246i;
        if (bVar.e(7)) {
            str = ((c) bVar).f4241e.readString();
        }
        iconCompat.f246i = str;
        String str2 = iconCompat.f247j;
        if (bVar.e(8)) {
            str2 = ((c) bVar).f4241e.readString();
        }
        iconCompat.f247j = str2;
        iconCompat.f245h = PorterDuff.Mode.valueOf(iconCompat.f246i);
        switch (iconCompat.f239a) {
            case -1:
                parcelable = iconCompat.f241d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f240b = parcelable;
                break;
            case 1:
            case 5:
                parcelable = iconCompat.f241d;
                if (parcelable == null) {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.f240b = bArr3;
                    iconCompat.f239a = 3;
                    iconCompat.f242e = 0;
                    iconCompat.f243f = bArr3.length;
                    break;
                }
                iconCompat.f240b = parcelable;
                break;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.f240b = str3;
                if (iconCompat.f239a == 2 && iconCompat.f247j == null) {
                    iconCompat.f247j = str3.split(":", -1)[0];
                    break;
                }
                break;
            case 3:
                iconCompat.f240b = iconCompat.c;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f246i = iconCompat.f245h.name();
        switch (iconCompat.f239a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f241d = (Parcelable) iconCompat.f240b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.f240b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.f240b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.f240b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i5 = iconCompat.f239a;
        if (-1 != i5) {
            bVar.h(1);
            ((c) bVar).f4241e.writeInt(i5);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            bVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((c) bVar).f4241e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f241d;
        if (parcelable != null) {
            bVar.h(3);
            ((c) bVar).f4241e.writeParcelable(parcelable, 0);
        }
        int i6 = iconCompat.f242e;
        if (i6 != 0) {
            bVar.h(4);
            ((c) bVar).f4241e.writeInt(i6);
        }
        int i7 = iconCompat.f243f;
        if (i7 != 0) {
            bVar.h(5);
            ((c) bVar).f4241e.writeInt(i7);
        }
        ColorStateList colorStateList = iconCompat.f244g;
        if (colorStateList != null) {
            bVar.h(6);
            ((c) bVar).f4241e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f246i;
        if (str != null) {
            bVar.h(7);
            ((c) bVar).f4241e.writeString(str);
        }
        String str2 = iconCompat.f247j;
        if (str2 != null) {
            bVar.h(8);
            ((c) bVar).f4241e.writeString(str2);
        }
    }
}
