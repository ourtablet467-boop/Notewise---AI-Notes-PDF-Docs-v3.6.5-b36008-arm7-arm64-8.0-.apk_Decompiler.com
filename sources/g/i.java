package g;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import g5.j0;
import g5.y1;
import g5.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.sf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19559a;

    public /* synthetic */ i(int i11) {
        this.f19559a = i11;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f19559a) {
            case 0:
                Intrinsics.checkNotNullParameter(parcel, "inParcel");
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable);
                return new j((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 1:
                j0 j0Var = new j0();
                j0Var.f20067b = parcel.readInt();
                j0Var.f20068c = parcel.readInt();
                j0Var.f20069d = parcel.readInt() == 1;
                return j0Var;
            case 2:
                y1 y1Var = new y1();
                y1Var.f20260b = parcel.readInt();
                y1Var.f20261c = parcel.readInt();
                y1Var.f20263e = parcel.readInt() == 1;
                int i11 = parcel.readInt();
                if (i11 > 0) {
                    int[] iArr = new int[i11];
                    y1Var.f20262d = iArr;
                    parcel.readIntArray(iArr);
                }
                return y1Var;
            case 3:
                z1 z1Var = new z1();
                z1Var.f20266b = parcel.readInt();
                z1Var.f20267c = parcel.readInt();
                int i12 = parcel.readInt();
                z1Var.f20268d = i12;
                if (i12 > 0) {
                    int[] iArr2 = new int[i12];
                    z1Var.f20269e = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i13 = parcel.readInt();
                z1Var.f20270f = i13;
                if (i13 > 0) {
                    int[] iArr3 = new int[i13];
                    z1Var.f20271g = iArr3;
                    parcel.readIntArray(iArr3);
                }
                z1Var.f20273i = parcel.readInt() == 1;
                z1Var.f20274j = parcel.readInt() == 1;
                z1Var.k = parcel.readInt() == 1;
                z1Var.f20272h = parcel.readArrayList(y1.class.getClassLoader());
                return z1Var;
            case 4:
                return new hh.c(parcel.readArrayList(hh.c.class.getClassLoader()), (hh.e) parcel.readParcelable(hh.c.class.getClassLoader()));
            case 5:
                return new hh.d((Uri) parcel.readParcelable(hh.d.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null);
            case 6:
                return new hh.e((Uri) parcel.readParcelable(hh.e.class.getClassLoader()), parcel.readInt());
            case 7:
                int iS = sf.s(parcel);
                boolean zK = false;
                int iN = 0;
                boolean zK2 = false;
                i9.e eVar = null;
                i9.b bVar = null;
                String strF = null;
                i9.d dVar = null;
                i9.c cVar = null;
                while (parcel.dataPosition() < iS) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            eVar = (i9.e) sf.e(parcel, i14, i9.e.CREATOR);
                            break;
                        case 2:
                            bVar = (i9.b) sf.e(parcel, i14, i9.b.CREATOR);
                            break;
                        case 3:
                            strF = sf.f(parcel, i14);
                            break;
                        case 4:
                            zK = sf.k(parcel, i14);
                            break;
                        case 5:
                            iN = sf.n(parcel, i14);
                            break;
                        case 6:
                            dVar = (i9.d) sf.e(parcel, i14, i9.d.CREATOR);
                            break;
                        case 7:
                            cVar = (i9.c) sf.e(parcel, i14, i9.c.CREATOR);
                            break;
                        case '\b':
                            zK2 = sf.k(parcel, i14);
                            break;
                        default:
                            sf.r(parcel, i14);
                            break;
                    }
                }
                sf.j(parcel, iS);
                return new i9.f(eVar, bVar, strF, zK, iN, dVar, cVar, zK2);
            case 8:
                int iS2 = sf.s(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iS2) {
                    int i15 = parcel.readInt();
                    if (((char) i15) != 1) {
                        sf.r(parcel, i15);
                    } else {
                        pendingIntent = (PendingIntent) sf.e(parcel, i15, PendingIntent.CREATOR);
                    }
                }
                sf.j(parcel, iS2);
                return new i9.g(pendingIntent);
            case 9:
                int iS3 = sf.s(parcel);
                boolean zK3 = false;
                String strF2 = null;
                while (parcel.dataPosition() < iS3) {
                    int i16 = parcel.readInt();
                    char c8 = (char) i16;
                    if (c8 == 1) {
                        strF2 = sf.f(parcel, i16);
                    } else if (c8 != 2) {
                        sf.r(parcel, i16);
                    } else {
                        zK3 = sf.k(parcel, i16);
                    }
                }
                sf.j(parcel, iS3);
                return new i9.i(strF2, zK3);
            case 10:
                int iS4 = sf.s(parcel);
                String strF3 = null;
                String strF4 = null;
                String strF5 = null;
                ArrayList arrayListG = null;
                ArrayList arrayListI = null;
                String strF6 = null;
                boolean zK4 = false;
                boolean zK5 = false;
                boolean zK6 = false;
                while (parcel.dataPosition() < iS4) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            zK4 = sf.k(parcel, i17);
                            break;
                        case 2:
                            strF3 = sf.f(parcel, i17);
                            break;
                        case 3:
                            strF4 = sf.f(parcel, i17);
                            break;
                        case 4:
                            zK5 = sf.k(parcel, i17);
                            break;
                        case 5:
                            strF5 = sf.f(parcel, i17);
                            break;
                        case 6:
                            arrayListG = sf.g(parcel, i17);
                            break;
                        case 7:
                            zK6 = sf.k(parcel, i17);
                            break;
                        case '\b':
                            arrayListI = sf.i(parcel, i17, i9.i.CREATOR);
                            break;
                        case '\t':
                            strF6 = sf.f(parcel, i17);
                            break;
                        default:
                            sf.r(parcel, i17);
                            break;
                    }
                }
                sf.j(parcel, iS4);
                return new i9.b(zK4, strF3, strF4, zK5, strF5, arrayListG, zK6, arrayListI, strF6);
            case 11:
                int iS5 = sf.s(parcel);
                String strF7 = null;
                boolean zK7 = false;
                while (parcel.dataPosition() < iS5) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 1) {
                        zK7 = sf.k(parcel, i18);
                    } else if (c11 != 2) {
                        sf.r(parcel, i18);
                    } else {
                        strF7 = sf.f(parcel, i18);
                    }
                }
                sf.j(parcel, iS5);
                return new i9.c(zK7, strF7);
            case 12:
                int iS6 = sf.s(parcel);
                byte[] bArrB = null;
                boolean zK8 = false;
                String strF8 = null;
                while (parcel.dataPosition() < iS6) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 1) {
                        zK8 = sf.k(parcel, i19);
                    } else if (c12 == 2) {
                        bArrB = sf.b(parcel, i19);
                    } else if (c12 != 3) {
                        sf.r(parcel, i19);
                    } else {
                        strF8 = sf.f(parcel, i19);
                    }
                }
                sf.j(parcel, iS6);
                return new i9.d(strF8, zK8, bArrB);
            case 13:
                int iS7 = sf.s(parcel);
                boolean zK9 = false;
                while (parcel.dataPosition() < iS7) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        sf.r(parcel, i21);
                    } else {
                        zK9 = sf.k(parcel, i21);
                    }
                }
                sf.j(parcel, iS7);
                return new i9.e(zK9);
            case 14:
                int iS8 = sf.s(parcel);
                String strF9 = null;
                String strF10 = null;
                String strF11 = null;
                String strF12 = null;
                Uri uri = null;
                String strF13 = null;
                String strF14 = null;
                String strF15 = null;
                ba.h hVar = null;
                while (parcel.dataPosition() < iS8) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            strF9 = sf.f(parcel, i22);
                            break;
                        case 2:
                            strF10 = sf.f(parcel, i22);
                            break;
                        case 3:
                            strF11 = sf.f(parcel, i22);
                            break;
                        case 4:
                            strF12 = sf.f(parcel, i22);
                            break;
                        case 5:
                            uri = (Uri) sf.e(parcel, i22, Uri.CREATOR);
                            break;
                        case 6:
                            strF13 = sf.f(parcel, i22);
                            break;
                        case 7:
                            strF14 = sf.f(parcel, i22);
                            break;
                        case '\b':
                            strF15 = sf.f(parcel, i22);
                            break;
                        case '\t':
                            hVar = (ba.h) sf.e(parcel, i22, ba.h.CREATOR);
                            break;
                        default:
                            sf.r(parcel, i22);
                            break;
                    }
                }
                sf.j(parcel, iS8);
                return new i9.h(strF9, strF10, strF11, strF12, uri, strF13, strF14, strF15, hVar);
            case 15:
                int iS9 = sf.s(parcel);
                String strF16 = null;
                String strF17 = null;
                String strF18 = null;
                String strF19 = null;
                Uri uri2 = null;
                String strF20 = null;
                String strF21 = null;
                ArrayList arrayListI2 = null;
                String strF22 = null;
                String strF23 = null;
                long jO = 0;
                while (parcel.dataPosition() < iS9) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 2:
                            strF16 = sf.f(parcel, i23);
                            break;
                        case 3:
                            strF17 = sf.f(parcel, i23);
                            break;
                        case 4:
                            strF18 = sf.f(parcel, i23);
                            break;
                        case 5:
                            strF19 = sf.f(parcel, i23);
                            break;
                        case 6:
                            uri2 = (Uri) sf.e(parcel, i23, Uri.CREATOR);
                            break;
                        case 7:
                            strF20 = sf.f(parcel, i23);
                            break;
                        case '\b':
                            jO = sf.o(parcel, i23);
                            break;
                        case '\t':
                            strF21 = sf.f(parcel, i23);
                            break;
                        case '\n':
                            arrayListI2 = sf.i(parcel, i23, Scope.CREATOR);
                            break;
                        case 11:
                            strF22 = sf.f(parcel, i23);
                            break;
                        case '\f':
                            strF23 = sf.f(parcel, i23);
                            break;
                        default:
                            sf.r(parcel, i23);
                            break;
                    }
                }
                sf.j(parcel, iS9);
                return new GoogleSignInAccount(strF16, strF17, strF18, strF19, uri2, strF20, jO, strF21, arrayListI2, strF22, strF23);
            case 16:
                int iS10 = sf.s(parcel);
                ArrayList arrayListI3 = null;
                ArrayList arrayListI4 = null;
                Account account = null;
                String strF24 = null;
                String strF25 = null;
                String strF26 = null;
                int iN2 = 0;
                boolean zK10 = false;
                boolean zK11 = false;
                boolean zK12 = false;
                while (parcel.dataPosition() < iS10) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            iN2 = sf.n(parcel, i24);
                            break;
                        case 2:
                            arrayListI4 = sf.i(parcel, i24, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) sf.e(parcel, i24, Account.CREATOR);
                            break;
                        case 4:
                            zK10 = sf.k(parcel, i24);
                            break;
                        case 5:
                            zK11 = sf.k(parcel, i24);
                            break;
                        case 6:
                            zK12 = sf.k(parcel, i24);
                            break;
                        case 7:
                            strF24 = sf.f(parcel, i24);
                            break;
                        case '\b':
                            strF25 = sf.f(parcel, i24);
                            break;
                        case '\t':
                            arrayListI3 = sf.i(parcel, i24, k9.a.CREATOR);
                            break;
                        case '\n':
                            strF26 = sf.f(parcel, i24);
                            break;
                        default:
                            sf.r(parcel, i24);
                            break;
                    }
                }
                sf.j(parcel, iS10);
                return new GoogleSignInOptions(iN2, arrayListI4, account, zK10, zK11, zK12, strF24, strF25, GoogleSignInOptions.h(arrayListI3), strF26);
            case 17:
                int iS11 = sf.s(parcel);
                String strF27 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String strF28 = "";
                while (parcel.dataPosition() < iS11) {
                    int i25 = parcel.readInt();
                    char c13 = (char) i25;
                    if (c13 == 4) {
                        strF27 = sf.f(parcel, i25);
                    } else if (c13 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) sf.e(parcel, i25, GoogleSignInAccount.CREATOR);
                    } else if (c13 != '\b') {
                        sf.r(parcel, i25);
                    } else {
                        strF28 = sf.f(parcel, i25);
                    }
                }
                sf.j(parcel, iS11);
                return new SignInAccount(strF27, googleSignInAccount, strF28);
            case 18:
                int iS12 = sf.s(parcel);
                Status status = null;
                while (parcel.dataPosition() < iS12) {
                    int i26 = parcel.readInt();
                    if (((char) i26) != 1) {
                        sf.r(parcel, i26);
                    } else {
                        status = (Status) sf.e(parcel, i26, Status.CREATOR);
                    }
                }
                sf.j(parcel, iS12);
                return new ja.a(status);
            case 19:
                int iS13 = sf.s(parcel);
                List listI = ja.g.f24932m;
                LocationRequest locationRequest = null;
                String strF29 = null;
                String strF30 = null;
                String strF31 = null;
                boolean zK13 = false;
                boolean zK14 = false;
                boolean zK15 = false;
                boolean zK16 = false;
                boolean zK17 = false;
                long jO2 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iS13) {
                    int i27 = parcel.readInt();
                    char c14 = (char) i27;
                    if (c14 != 1) {
                        switch (c14) {
                            case 5:
                                listI = sf.i(parcel, i27, p9.g.CREATOR);
                                break;
                            case 6:
                                strF29 = sf.f(parcel, i27);
                                break;
                            case 7:
                                zK13 = sf.k(parcel, i27);
                                break;
                            case '\b':
                                zK14 = sf.k(parcel, i27);
                                break;
                            case '\t':
                                zK15 = sf.k(parcel, i27);
                                break;
                            case '\n':
                                strF30 = sf.f(parcel, i27);
                                break;
                            case 11:
                                zK16 = sf.k(parcel, i27);
                                break;
                            case '\f':
                                zK17 = sf.k(parcel, i27);
                                break;
                            case '\r':
                                strF31 = sf.f(parcel, i27);
                                break;
                            case 14:
                                jO2 = sf.o(parcel, i27);
                                break;
                            default:
                                sf.r(parcel, i27);
                                break;
                        }
                    } else {
                        locationRequest = (LocationRequest) sf.e(parcel, i27, LocationRequest.CREATOR);
                    }
                }
                sf.j(parcel, iS13);
                return new ja.g(locationRequest, listI, strF29, zK13, zK14, zK15, strF30, zK16, zK17, strF31, jO2);
            case 20:
                int iS14 = sf.s(parcel);
                Bundle bundleA = null;
                int iN3 = 0;
                int iN4 = 0;
                while (parcel.dataPosition() < iS14) {
                    int i28 = parcel.readInt();
                    char c15 = (char) i28;
                    if (c15 == 1) {
                        iN3 = sf.n(parcel, i28);
                    } else if (c15 == 2) {
                        iN4 = sf.n(parcel, i28);
                    } else if (c15 != 3) {
                        sf.r(parcel, i28);
                    } else {
                        bundleA = sf.a(parcel, i28);
                    }
                }
                sf.j(parcel, iS14);
                return new k9.a(iN3, iN4, bundleA);
            case 21:
                int iS15 = sf.s(parcel);
                String strF32 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iS15) {
                    int i29 = parcel.readInt();
                    char c16 = (char) i29;
                    if (c16 == 2) {
                        strF32 = sf.f(parcel, i29);
                    } else if (c16 != 5) {
                        sf.r(parcel, i29);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) sf.e(parcel, i29, GoogleSignInOptions.CREATOR);
                    }
                }
                sf.j(parcel, iS15);
                return new SignInConfiguration(strF32, googleSignInOptions);
            case 22:
                int iS16 = sf.s(parcel);
                byte[] bArrB2 = null;
                String strF33 = null;
                while (parcel.dataPosition() < iS16) {
                    int i31 = parcel.readInt();
                    char c17 = (char) i31;
                    if (c17 == 1) {
                        bArrB2 = sf.b(parcel, i31);
                    } else if (c17 != 2) {
                        sf.r(parcel, i31);
                    } else {
                        strF33 = sf.f(parcel, i31);
                    }
                }
                sf.j(parcel, iS16);
                return new l9.d(bArrB2, strF33);
            case 23:
                int iS17 = sf.s(parcel);
                boolean zK18 = false;
                ArrayList arrayListG2 = null;
                while (parcel.dataPosition() < iS17) {
                    int i32 = parcel.readInt();
                    char c18 = (char) i32;
                    if (c18 == 1) {
                        arrayListG2 = sf.g(parcel, i32);
                    } else if (c18 != 2) {
                        sf.r(parcel, i32);
                    } else {
                        zK18 = sf.k(parcel, i32);
                    }
                }
                sf.j(parcel, iS17);
                return new l9.b(arrayListG2, zK18);
            case 24:
                int iS18 = sf.s(parcel);
                boolean zK19 = false;
                ArrayList arrayListG3 = null;
                while (parcel.dataPosition() < iS18) {
                    int i33 = parcel.readInt();
                    char c19 = (char) i33;
                    if (c19 == 1) {
                        arrayListG3 = sf.g(parcel, i33);
                    } else if (c19 != 2) {
                        sf.r(parcel, i33);
                    } else {
                        zK19 = sf.k(parcel, i33);
                    }
                }
                sf.j(parcel, iS18);
                return new l9.c(arrayListG3, zK19);
            case 25:
                int iS19 = sf.s(parcel);
                Bundle bundleA2 = null;
                ArrayList arrayListI5 = null;
                while (parcel.dataPosition() < iS19) {
                    int i34 = parcel.readInt();
                    char c21 = (char) i34;
                    if (c21 == 1) {
                        bundleA2 = sf.a(parcel, i34);
                    } else if (c21 != 2) {
                        sf.r(parcel, i34);
                    } else {
                        arrayListI5 = sf.i(parcel, i34, l9.d.CREATOR);
                    }
                }
                sf.j(parcel, iS19);
                return new l9.e(bundleA2, arrayListI5);
            case 26:
                int iS20 = sf.s(parcel);
                String strF34 = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
                boolean zK20 = false;
                byte[] bArrB3 = null;
                while (parcel.dataPosition() < iS20) {
                    int i35 = parcel.readInt();
                    char c22 = (char) i35;
                    if (c22 == 1) {
                        bArrB3 = sf.b(parcel, i35);
                    } else if (c22 == 2) {
                        zK20 = sf.k(parcel, i35);
                    } else if (c22 != 3) {
                        sf.r(parcel, i35);
                    } else {
                        strF34 = sf.f(parcel, i35);
                    }
                }
                sf.j(parcel, iS20);
                return new l9.f(strF34, zK20, bArrB3);
            case 27:
                lb.a aVar = new lb.a(parcel);
                aVar.f27626b = ((Integer) parcel.readValue(lb.a.class.getClassLoader())).intValue();
                return aVar;
            case 28:
                int iS21 = sf.s(parcel);
                PendingIntent pendingIntent2 = null;
                String strF35 = null;
                Integer numValueOf = null;
                int iN5 = 0;
                int iN6 = 0;
                while (parcel.dataPosition() < iS21) {
                    int i36 = parcel.readInt();
                    char c23 = (char) i36;
                    if (c23 == 1) {
                        iN5 = sf.n(parcel, i36);
                    } else if (c23 == 2) {
                        iN6 = sf.n(parcel, i36);
                    } else if (c23 == 3) {
                        pendingIntent2 = (PendingIntent) sf.e(parcel, i36, PendingIntent.CREATOR);
                    } else if (c23 == 4) {
                        strF35 = sf.f(parcel, i36);
                    } else if (c23 != 5) {
                        sf.r(parcel, i36);
                    } else {
                        int iQ = sf.q(parcel, i36);
                        if (iQ == 0) {
                            numValueOf = null;
                        } else {
                            sf.u(parcel, iQ, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                sf.j(parcel, iS21);
                return new n9.b(iN5, iN6, pendingIntent2, strF35, numValueOf);
            default:
                int iS22 = sf.s(parcel);
                int iN7 = 0;
                boolean zK21 = false;
                long jO3 = -1;
                String strF36 = null;
                while (parcel.dataPosition() < iS22) {
                    int i37 = parcel.readInt();
                    char c24 = (char) i37;
                    if (c24 == 1) {
                        strF36 = sf.f(parcel, i37);
                    } else if (c24 == 2) {
                        iN7 = sf.n(parcel, i37);
                    } else if (c24 == 3) {
                        jO3 = sf.o(parcel, i37);
                    } else if (c24 != 4) {
                        sf.r(parcel, i37);
                    } else {
                        zK21 = sf.k(parcel, i37);
                    }
                }
                sf.j(parcel, iS22);
                return new n9.d(jO3, iN7, strF36, zK21);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f19559a) {
            case 0:
                return new j[i11];
            case 1:
                return new j0[i11];
            case 2:
                return new y1[i11];
            case 3:
                return new z1[i11];
            case 4:
                return new hh.c[i11];
            case 5:
                return new hh.d[i11];
            case 6:
                return new hh.e[i11];
            case 7:
                return new i9.f[i11];
            case 8:
                return new i9.g[i11];
            case 9:
                return new i9.i[i11];
            case 10:
                return new i9.b[i11];
            case 11:
                return new i9.c[i11];
            case 12:
                return new i9.d[i11];
            case 13:
                return new i9.e[i11];
            case 14:
                return new i9.h[i11];
            case 15:
                return new GoogleSignInAccount[i11];
            case 16:
                return new GoogleSignInOptions[i11];
            case 17:
                return new SignInAccount[i11];
            case 18:
                return new ja.a[i11];
            case 19:
                return new ja.g[i11];
            case 20:
                return new k9.a[i11];
            case 21:
                return new SignInConfiguration[i11];
            case 22:
                return new l9.d[i11];
            case 23:
                return new l9.b[i11];
            case 24:
                return new l9.c[i11];
            case 25:
                return new l9.e[i11];
            case 26:
                return new l9.f[i11];
            case 27:
                return new lb.a[i11];
            case 28:
                return new n9.b[i11];
            default:
                return new n9.d[i11];
        }
    }
}
