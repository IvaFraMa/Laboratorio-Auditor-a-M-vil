package i3;

import android.os.Build;
import java.util.ArrayList;
import m2.a2;
import m2.h2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.c0;
import q.w;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1514a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1515b;
    public final boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1516d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1517e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1518f;

    /* renamed from: g  reason: collision with root package name */
    public final o f1519g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f1520h;

    /* renamed from: i  reason: collision with root package name */
    public final String f1521i;

    /* renamed from: j  reason: collision with root package name */
    public final w f1522j;

    /* renamed from: k  reason: collision with root package name */
    public final String[] f1523k;

    /* renamed from: l  reason: collision with root package name */
    public final n[] f1524l;

    public n(boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i5, o oVar, Integer num, String str, w wVar, String[] strArr, n[] nVarArr) {
        this.f1514a = z5;
        this.f1515b = z6;
        this.c = z7;
        this.f1516d = z8;
        this.f1517e = z9;
        this.f1518f = i5;
        this.f1519g = oVar;
        this.f1520h = num;
        this.f1521i = str;
        this.f1522j = wVar;
        this.f1523k = strArr;
        this.f1524l = nVarArr;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, q.w] */
    public static n a(JSONObject jSONObject) {
        n[] nVarArr;
        int i5;
        Integer num;
        JSONArray jSONArray;
        int[] e6;
        String string;
        String string2;
        String str;
        o oVar;
        String str2;
        w wVar;
        String string3 = jSONObject.getString("inputAction");
        if (string3 != null) {
            if (!jSONObject.isNull("fields")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("fields");
                int length = jSONArray2.length();
                n[] nVarArr2 = new n[length];
                for (int i6 = 0; i6 < length; i6++) {
                    nVarArr2[i6] = a(jSONArray2.getJSONObject(i6));
                }
                nVarArr = nVarArr2;
            } else {
                nVarArr = null;
            }
            string3.hashCode();
            char c = 65535;
            switch (string3.hashCode()) {
                case -737377923:
                    if (string3.equals("TextInputAction.done")) {
                        c = 0;
                        break;
                    }
                    break;
                case -737089298:
                    if (string3.equals("TextInputAction.next")) {
                        c = 1;
                        break;
                    }
                    break;
                case -737080013:
                    if (string3.equals("TextInputAction.none")) {
                        c = 2;
                        break;
                    }
                    break;
                case -736940669:
                    if (string3.equals("TextInputAction.send")) {
                        c = 3;
                        break;
                    }
                    break;
                case 469250275:
                    if (string3.equals("TextInputAction.search")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1241689507:
                    if (string3.equals("TextInputAction.go")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1539450297:
                    if (string3.equals("TextInputAction.newline")) {
                        c = 6;
                        break;
                    }
                    break;
                case 2110497650:
                    if (string3.equals("TextInputAction.previous")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i5 = 6;
                    num = i5;
                    break;
                case 1:
                    i5 = 5;
                    num = i5;
                    break;
                case 2:
                case 6:
                    num = 1;
                    break;
                case 3:
                    i5 = 4;
                    num = i5;
                    break;
                case 4:
                    i5 = 3;
                    num = i5;
                    break;
                case 5:
                    i5 = 2;
                    num = i5;
                    break;
                case 7:
                    i5 = 7;
                    num = i5;
                    break;
                default:
                    num = 0;
                    break;
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject.isNull("contentCommitMimeTypes")) {
                jSONArray = null;
            } else {
                jSONArray = jSONObject.getJSONArray("contentCommitMimeTypes");
            }
            if (jSONArray != null) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    arrayList.add(jSONArray.optString(i7));
                }
            }
            boolean optBoolean = jSONObject.optBoolean("obscureText");
            boolean optBoolean2 = jSONObject.optBoolean("autocorrect", true);
            boolean optBoolean3 = jSONObject.optBoolean("enableSuggestions");
            boolean optBoolean4 = jSONObject.optBoolean("enableIMEPersonalizedLearning");
            boolean optBoolean5 = jSONObject.optBoolean("enableDeltaModel");
            String string4 = jSONObject.getString("textCapitalization");
            for (int i8 : c0.e(4)) {
                if (a2.l.g(i8).equals(string4)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("inputType");
                    String string5 = jSONObject2.getString("name");
                    int[] e7 = c0.e(13);
                    int length2 = e7.length;
                    int i9 = 0;
                    while (i9 < length2) {
                        int i10 = e7[i9];
                        int[] iArr = e7;
                        if (a2.l.h(i10).equals(string5)) {
                            int i11 = 0;
                            o oVar2 = new o(i10, jSONObject2.optBoolean("signed", false), jSONObject2.optBoolean("decimal", false));
                            if (jSONObject.isNull("actionLabel")) {
                                string = null;
                            } else {
                                string = jSONObject.getString("actionLabel");
                            }
                            if (jSONObject.isNull("autofill")) {
                                str = string;
                                oVar = oVar2;
                                wVar = null;
                            } else {
                                JSONObject jSONObject3 = jSONObject.getJSONObject("autofill");
                                String string6 = jSONObject3.getString("uniqueIdentifier");
                                JSONArray jSONArray3 = jSONObject3.getJSONArray("hints");
                                if (jSONObject3.isNull("hintText")) {
                                    string2 = null;
                                } else {
                                    string2 = jSONObject3.getString("hintText");
                                }
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("editingValue");
                                String[] strArr = new String[jSONArray3.length()];
                                str = string;
                                while (i11 < jSONArray3.length()) {
                                    String string7 = jSONArray3.getString(i11);
                                    JSONArray jSONArray4 = jSONArray3;
                                    o oVar3 = oVar2;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        string7.getClass();
                                        string7.hashCode();
                                        char c6 = 65535;
                                        switch (string7.hashCode()) {
                                            case -2058889126:
                                                str2 = "newUsername";
                                                if (string7.equals("birthdayYear")) {
                                                    c6 = 0;
                                                    break;
                                                }
                                                break;
                                            case -1917283616:
                                                str2 = "newUsername";
                                                if (string7.equals("oneTimeCode")) {
                                                    c6 = 1;
                                                    break;
                                                }
                                                break;
                                            case -1844815832:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardExpirationMonth")) {
                                                    c6 = 2;
                                                    break;
                                                }
                                                break;
                                            case -1825589953:
                                                str2 = "newUsername";
                                                if (string7.equals("telephoneNumberNational")) {
                                                    c6 = 3;
                                                    break;
                                                }
                                                break;
                                            case -1821235109:
                                                str2 = "newUsername";
                                                if (string7.equals("newPassword")) {
                                                    c6 = 4;
                                                    break;
                                                }
                                                break;
                                            case -1757573738:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardSecurityCode")) {
                                                    c6 = 5;
                                                    break;
                                                }
                                                break;
                                            case -1682373820:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardExpirationDay")) {
                                                    c6 = 6;
                                                    break;
                                                }
                                                break;
                                            case -1658955742:
                                                str2 = "newUsername";
                                                if (string7.equals("fullStreetAddress")) {
                                                    c6 = 7;
                                                    break;
                                                }
                                                break;
                                            case -1567118045:
                                                str2 = "newUsername";
                                                if (string7.equals("telephoneNumberDevice")) {
                                                    c6 = '\b';
                                                    break;
                                                }
                                                break;
                                            case -1476752575:
                                                str2 = "newUsername";
                                                if (string7.equals("countryName")) {
                                                    c6 = '\t';
                                                    break;
                                                }
                                                break;
                                            case -1413737489:
                                                str2 = "newUsername";
                                                if (string7.equals("middleInitial")) {
                                                    c6 = '\n';
                                                    break;
                                                }
                                                break;
                                            case -1377792129:
                                                str2 = "newUsername";
                                                if (string7.equals("addressCity")) {
                                                    c6 = 11;
                                                    break;
                                                }
                                                break;
                                            case -1249512767:
                                                str2 = "newUsername";
                                                if (string7.equals("gender")) {
                                                    c6 = '\f';
                                                    break;
                                                }
                                                break;
                                            case -1186060294:
                                                str2 = "newUsername";
                                                if (string7.equals("postalAddressExtendedPostalCode")) {
                                                    c6 = '\r';
                                                    break;
                                                }
                                                break;
                                            case -1151034798:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardNumber")) {
                                                    c6 = 14;
                                                    break;
                                                }
                                                break;
                                            case -835992323:
                                                str2 = "newUsername";
                                                if (string7.equals("namePrefix")) {
                                                    c6 = 15;
                                                    break;
                                                }
                                                break;
                                            case -818219584:
                                                str2 = "newUsername";
                                                if (string7.equals("middleName")) {
                                                    c6 = 16;
                                                    break;
                                                }
                                                break;
                                            case -747304516:
                                                str2 = "newUsername";
                                                if (string7.equals("nameSuffix")) {
                                                    c6 = 17;
                                                    break;
                                                }
                                                break;
                                            case -613980922:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardExpirationDate")) {
                                                    c6 = 18;
                                                    break;
                                                }
                                                break;
                                            case -613352043:
                                                str2 = "newUsername";
                                                if (string7.equals("creditCardExpirationYear")) {
                                                    c6 = 19;
                                                    break;
                                                }
                                                break;
                                            case -549230602:
                                                str2 = "newUsername";
                                                if (string7.equals("telephoneNumberCountryCode")) {
                                                    c6 = 20;
                                                    break;
                                                }
                                                break;
                                            case -265713450:
                                                str2 = "newUsername";
                                                if (string7.equals("username")) {
                                                    c6 = 21;
                                                    break;
                                                }
                                                break;
                                            case 3373707:
                                                str2 = "newUsername";
                                                if (string7.equals("name")) {
                                                    c6 = 22;
                                                    break;
                                                }
                                                break;
                                            case 96619420:
                                                str2 = "newUsername";
                                                if (string7.equals("email")) {
                                                    c6 = 23;
                                                    break;
                                                }
                                                break;
                                            case 253202685:
                                                str2 = "newUsername";
                                                if (string7.equals("addressState")) {
                                                    c6 = 24;
                                                    break;
                                                }
                                                break;
                                            case 588174851:
                                                str2 = "newUsername";
                                                if (string7.equals("birthdayMonth")) {
                                                    c6 = 25;
                                                    break;
                                                }
                                                break;
                                            case 798554127:
                                                str2 = "newUsername";
                                                if (string7.equals("familyName")) {
                                                    c6 = 26;
                                                    break;
                                                }
                                                break;
                                            case 892233837:
                                                str2 = "newUsername";
                                                if (string7.equals("telephoneNumber")) {
                                                    c6 = 27;
                                                    break;
                                                }
                                                break;
                                            case 991032982:
                                                str2 = "newUsername";
                                                if (string7.equals("newUsername")) {
                                                    c6 = 28;
                                                    break;
                                                }
                                                break;
                                            case 1069376125:
                                                str2 = "newUsername";
                                                if (string7.equals("birthday")) {
                                                    c6 = 29;
                                                    break;
                                                }
                                                break;
                                            case 1216985755:
                                                str2 = "newUsername";
                                                if (string7.equals("password")) {
                                                    c6 = 30;
                                                    break;
                                                }
                                                break;
                                            case 1469046696:
                                                str2 = "newUsername";
                                                if (string7.equals("givenName")) {
                                                    c6 = 31;
                                                    break;
                                                }
                                                break;
                                            case 1662667945:
                                                str2 = "newUsername";
                                                if (string7.equals("postalAddress")) {
                                                    c6 = ' ';
                                                    break;
                                                }
                                                break;
                                            case 1921869058:
                                                str2 = "newUsername";
                                                if (string7.equals("postalAddressExtended")) {
                                                    c6 = '!';
                                                    break;
                                                }
                                                break;
                                            case 2011152728:
                                                str2 = "newUsername";
                                                if (string7.equals("postalCode")) {
                                                    c6 = '\"';
                                                    break;
                                                }
                                                break;
                                            case 2011773919:
                                                str2 = "newUsername";
                                                if (string7.equals("birthdayDay")) {
                                                    c6 = '#';
                                                    break;
                                                }
                                                break;
                                            default:
                                                str2 = "newUsername";
                                                break;
                                        }
                                        switch (c6) {
                                            case 0:
                                                string7 = "birthDateYear";
                                                continue;
                                            case 1:
                                                string7 = "smsOTPCode";
                                                continue;
                                            case 2:
                                                string7 = "creditCardExpirationMonth";
                                                continue;
                                            case 3:
                                                string7 = "phoneNational";
                                                continue;
                                            case 4:
                                                string7 = "newPassword";
                                                continue;
                                            case 5:
                                                string7 = "creditCardSecurityCode";
                                                continue;
                                            case 6:
                                                string7 = "creditCardExpirationDay";
                                                continue;
                                            case 7:
                                                string7 = "streetAddress";
                                                continue;
                                            case '\b':
                                                string7 = "phoneNumberDevice";
                                                continue;
                                            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                                string7 = "addressCountry";
                                                continue;
                                            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                                string7 = "personMiddleInitial";
                                                continue;
                                            case 11:
                                                string7 = "addressLocality";
                                                continue;
                                            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                                string7 = "gender";
                                                continue;
                                            case '\r':
                                                string7 = "extendedPostalCode";
                                                continue;
                                            case 14:
                                                string7 = "creditCardNumber";
                                                continue;
                                            case 15:
                                                string7 = "personNamePrefix";
                                                continue;
                                            case 16:
                                                string7 = "personMiddleName";
                                                continue;
                                            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                                string7 = "personNameSuffix";
                                                continue;
                                            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                                string7 = "creditCardExpirationDate";
                                                continue;
                                            case 19:
                                                string7 = "creditCardExpirationYear";
                                                continue;
                                            case 20:
                                                string7 = "phoneCountryCode";
                                                continue;
                                            case 21:
                                                string7 = "username";
                                                continue;
                                            case 22:
                                                string7 = "personName";
                                                continue;
                                            case 23:
                                                string7 = "emailAddress";
                                                continue;
                                            case 24:
                                                string7 = "addressRegion";
                                                continue;
                                            case 25:
                                                string7 = "birthDateMonth";
                                                continue;
                                            case 26:
                                                string7 = "personFamilyName";
                                                continue;
                                            case 27:
                                                string7 = "phoneNumber";
                                                continue;
                                            case 28:
                                                string7 = str2;
                                                continue;
                                            case 29:
                                                string7 = "birthDateFull";
                                                continue;
                                            case 30:
                                                string7 = "password";
                                                continue;
                                            case 31:
                                                string7 = "personGivenName";
                                                continue;
                                            case ' ':
                                                string7 = "postalAddress";
                                                continue;
                                            case '!':
                                                string7 = "extendedAddress";
                                                continue;
                                            case '\"':
                                                string7 = "postalCode";
                                                continue;
                                            case '#':
                                                string7 = "birthDateDay";
                                                continue;
                                        }
                                    }
                                    strArr[i11] = string7;
                                    i11++;
                                    jSONArray3 = jSONArray4;
                                    oVar2 = oVar3;
                                }
                                oVar = oVar2;
                                p a6 = p.a(jSONObject4);
                                ?? obj = new Object();
                                obj.f2501a = string6;
                                obj.f2502b = strArr;
                                obj.f2503d = string2;
                                obj.c = a6;
                                wVar = obj;
                            }
                            return new n(optBoolean, optBoolean2, optBoolean3, optBoolean4, optBoolean5, i8, oVar, num, str, wVar, (String[]) arrayList.toArray(new String[arrayList.size()]), nVarArr);
                        }
                        i9++;
                        e7 = iArr;
                    }
                    throw new NoSuchFieldException(a2.l.m("No such TextInputType: ", string5));
                }
            }
            throw new NoSuchFieldException(a2.l.m("No such TextCapitalization: ", string4));
        }
        throw new JSONException("Configuration JSON missing 'inputAction' property.");
    }
}
