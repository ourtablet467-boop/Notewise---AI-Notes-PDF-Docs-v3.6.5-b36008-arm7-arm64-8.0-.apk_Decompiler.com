package n9;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.internal.p000firebaseauthapi.n0;
import com.google.android.gms.internal.p000firebaseauthapi.o0;
import java.util.ArrayList;
import na.sf;
import na.tf;
import p.k0;
import p9.l0;
import p9.x;
import p9.y;
import s1.q0;
import s1.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29982a;

    public /* synthetic */ r(int i11) {
        this.f29982a = i11;
    }

    public static void a(p9.j jVar, Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        int i12 = jVar.f34505b;
        tf.l(parcel, 1, 4);
        parcel.writeInt(i12);
        int i13 = jVar.f34506c;
        tf.l(parcel, 2, 4);
        parcel.writeInt(i13);
        int i14 = jVar.f34507d;
        tf.l(parcel, 3, 4);
        parcel.writeInt(i14);
        tf.h(parcel, 4, jVar.f34508e);
        tf.d(parcel, 5, jVar.f34509f);
        tf.j(parcel, 6, jVar.f34510g, i11);
        tf.a(parcel, 7, jVar.f34511h);
        tf.g(parcel, 8, jVar.f34512i, i11);
        tf.j(parcel, 10, jVar.f34513j, i11);
        tf.j(parcel, 11, jVar.k, i11);
        boolean z5 = jVar.f34514l;
        tf.l(parcel, 12, 4);
        parcel.writeInt(z5 ? 1 : 0);
        int i15 = jVar.f34515m;
        tf.l(parcel, 13, 4);
        parcel.writeInt(i15);
        boolean z11 = jVar.f34516n;
        tf.l(parcel, 14, 4);
        parcel.writeInt(z11 ? 1 : 0);
        tf.h(parcel, 15, jVar.f34517o);
        tf.n(iM, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f29982a) {
            case 0:
                int iS = sf.s(parcel);
                long jO = -1;
                int iN = 0;
                int iN2 = 0;
                boolean zK = false;
                String strF = null;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        zK = sf.k(parcel, i11);
                    } else if (c8 == 2) {
                        strF = sf.f(parcel, i11);
                    } else if (c8 == 3) {
                        iN = sf.n(parcel, i11);
                    } else if (c8 == 4) {
                        iN2 = sf.n(parcel, i11);
                    } else if (c8 != 5) {
                        sf.r(parcel, i11);
                    } else {
                        jO = sf.o(parcel, i11);
                    }
                }
                sf.j(parcel, iS);
                return new q(iN, iN2, jO, strF, zK);
            case 1:
                int iS2 = sf.s(parcel);
                int iN3 = 0;
                ParcelFileDescriptor parcelFileDescriptor = null;
                int iN4 = 0;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    char c11 = (char) i12;
                    if (c11 == 1) {
                        iN3 = sf.n(parcel, i12);
                    } else if (c11 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) sf.e(parcel, i12, ParcelFileDescriptor.CREATOR);
                    } else if (c11 != 3) {
                        sf.r(parcel, i12);
                    } else {
                        iN4 = sf.n(parcel, i12);
                    }
                }
                sf.j(parcel, iS2);
                return new BitmapTeleporter(iN3, parcelFileDescriptor, iN4);
            case 2:
                return new oc.b((PendingIntent) parcel.readParcelable(oc.a.class.getClassLoader()), parcel.readInt() != 0);
            case 3:
                p.j jVar = new p.j();
                jVar.f33824b = parcel.readInt();
                return jVar;
            case 4:
                k0 k0Var = new k0(parcel);
                k0Var.f33849b = parcel.readByte() != 0;
                return k0Var;
            case 5:
                int iS3 = sf.s(parcel);
                String strF2 = null;
                int iN5 = 0;
                while (parcel.dataPosition() < iS3) {
                    int i13 = parcel.readInt();
                    char c12 = (char) i13;
                    if (c12 == 1) {
                        iN5 = sf.n(parcel, i13);
                    } else if (c12 != 2) {
                        sf.r(parcel, i13);
                    } else {
                        strF2 = sf.f(parcel, i13);
                    }
                }
                sf.j(parcel, iS3);
                return new p9.g(iN5, strF2);
            case 6:
                int iS4 = sf.s(parcel);
                ArrayList arrayListI = null;
                int iN6 = 0;
                while (parcel.dataPosition() < iS4) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 1) {
                        iN6 = sf.n(parcel, i14);
                    } else if (c13 != 2) {
                        sf.r(parcel, i14);
                    } else {
                        arrayListI = sf.i(parcel, i14, p9.n.CREATOR);
                    }
                }
                sf.j(parcel, iS4);
                return new p9.q(iN6, arrayListI);
            case 7:
                int iS5 = sf.s(parcel);
                int iN7 = 0;
                int iN8 = 0;
                boolean zK2 = false;
                long jO2 = 0;
                String strF3 = null;
                while (parcel.dataPosition() < iS5) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 1) {
                        iN7 = sf.n(parcel, i15);
                    } else if (c14 == 2) {
                        strF3 = sf.f(parcel, i15);
                    } else if (c14 == 3) {
                        jO2 = sf.o(parcel, i15);
                    } else if (c14 == 4) {
                        iN8 = sf.n(parcel, i15);
                    } else if (c14 != 5) {
                        sf.r(parcel, i15);
                    } else {
                        zK2 = sf.k(parcel, i15);
                    }
                }
                sf.j(parcel, iS5);
                return new p9.s(iN7, iN8, jO2, strF3, zK2);
            case 8:
                int iS6 = sf.s(parcel);
                int iN9 = -1;
                int iN10 = 0;
                int iN11 = 0;
                int iN12 = 0;
                int iN13 = 0;
                String strF4 = null;
                String strF5 = null;
                long jO3 = 0;
                long jO4 = 0;
                while (parcel.dataPosition() < iS6) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iN10 = sf.n(parcel, i16);
                            break;
                        case 2:
                            iN11 = sf.n(parcel, i16);
                            break;
                        case 3:
                            iN12 = sf.n(parcel, i16);
                            break;
                        case 4:
                            jO3 = sf.o(parcel, i16);
                            break;
                        case 5:
                            jO4 = sf.o(parcel, i16);
                            break;
                        case 6:
                            strF4 = sf.f(parcel, i16);
                            break;
                        case 7:
                            strF5 = sf.f(parcel, i16);
                            break;
                        case '\b':
                            iN13 = sf.n(parcel, i16);
                            break;
                        case '\t':
                            iN9 = sf.n(parcel, i16);
                            break;
                        default:
                            sf.r(parcel, i16);
                            break;
                    }
                }
                sf.j(parcel, iS6);
                return new p9.n(iN10, iN11, iN12, jO3, jO4, strF4, strF5, iN13, iN9);
            case 9:
                int iS7 = sf.s(parcel);
                Account account = null;
                int iN14 = 0;
                int iN15 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iS7) {
                    int i17 = parcel.readInt();
                    char c15 = (char) i17;
                    if (c15 == 1) {
                        iN14 = sf.n(parcel, i17);
                    } else if (c15 == 2) {
                        account = (Account) sf.e(parcel, i17, Account.CREATOR);
                    } else if (c15 == 3) {
                        iN15 = sf.n(parcel, i17);
                    } else if (c15 != 4) {
                        sf.r(parcel, i17);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) sf.e(parcel, i17, GoogleSignInAccount.CREATOR);
                    }
                }
                sf.j(parcel, iS7);
                return new x(iN14, account, iN15, googleSignInAccount);
            case 10:
                int iS8 = sf.s(parcel);
                int iN16 = 0;
                boolean zK3 = false;
                boolean zK4 = false;
                IBinder iBinderM = null;
                b bVar = null;
                while (parcel.dataPosition() < iS8) {
                    int i18 = parcel.readInt();
                    char c16 = (char) i18;
                    if (c16 == 1) {
                        iN16 = sf.n(parcel, i18);
                    } else if (c16 == 2) {
                        iBinderM = sf.m(parcel, i18);
                    } else if (c16 == 3) {
                        bVar = (b) sf.e(parcel, i18, b.CREATOR);
                    } else if (c16 == 4) {
                        zK3 = sf.k(parcel, i18);
                    } else if (c16 != 5) {
                        sf.r(parcel, i18);
                    } else {
                        zK4 = sf.k(parcel, i18);
                    }
                }
                sf.j(parcel, iS8);
                return new y(iN16, iBinderM, bVar, zK3, zK4);
            case 11:
                int iS9 = sf.s(parcel);
                int iN17 = 0;
                boolean zK5 = false;
                boolean zK6 = false;
                int iN18 = 0;
                int iN19 = 0;
                while (parcel.dataPosition() < iS9) {
                    int i19 = parcel.readInt();
                    char c17 = (char) i19;
                    if (c17 == 1) {
                        iN17 = sf.n(parcel, i19);
                    } else if (c17 == 2) {
                        zK5 = sf.k(parcel, i19);
                    } else if (c17 == 3) {
                        zK6 = sf.k(parcel, i19);
                    } else if (c17 == 4) {
                        iN18 = sf.n(parcel, i19);
                    } else if (c17 != 5) {
                        sf.r(parcel, i19);
                    } else {
                        iN19 = sf.n(parcel, i19);
                    }
                }
                sf.j(parcel, iS9);
                return new p9.p(iN17, zK5, zK6, iN18, iN19);
            case 12:
                int iS10 = sf.s(parcel);
                Bundle bundleA = null;
                p9.i iVar = null;
                int iN20 = 0;
                d[] dVarArr = null;
                while (parcel.dataPosition() < iS10) {
                    int i21 = parcel.readInt();
                    char c18 = (char) i21;
                    if (c18 == 1) {
                        bundleA = sf.a(parcel, i21);
                    } else if (c18 == 2) {
                        dVarArr = (d[]) sf.h(parcel, i21, d.CREATOR);
                    } else if (c18 == 3) {
                        iN20 = sf.n(parcel, i21);
                    } else if (c18 != 4) {
                        sf.r(parcel, i21);
                    } else {
                        iVar = (p9.i) sf.e(parcel, i21, p9.i.CREATOR);
                    }
                }
                sf.j(parcel, iS10);
                l0 l0Var = new l0();
                l0Var.f34521b = bundleA;
                l0Var.f34522c = dVarArr;
                l0Var.f34523d = iN20;
                l0Var.f34524e = iVar;
                return l0Var;
            case 13:
                int iS11 = sf.s(parcel);
                p9.p pVar = null;
                int[] iArrD = null;
                int[] iArrD2 = null;
                boolean zK7 = false;
                boolean zK8 = false;
                int iN21 = 0;
                while (parcel.dataPosition() < iS11) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            pVar = (p9.p) sf.e(parcel, i22, p9.p.CREATOR);
                            break;
                        case 2:
                            zK7 = sf.k(parcel, i22);
                            break;
                        case 3:
                            zK8 = sf.k(parcel, i22);
                            break;
                        case 4:
                            iArrD = sf.d(parcel, i22);
                            break;
                        case 5:
                            iN21 = sf.n(parcel, i22);
                            break;
                        case 6:
                            iArrD2 = sf.d(parcel, i22);
                            break;
                        default:
                            sf.r(parcel, i22);
                            break;
                    }
                }
                sf.j(parcel, iS11);
                return new p9.i(pVar, zK7, zK8, iArrD, iN21, iArrD2);
            case 14:
                int iS12 = sf.s(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = p9.j.f34503p;
                String strF6 = null;
                IBinder iBinderM2 = null;
                Account account2 = null;
                String strF7 = null;
                int iN22 = 0;
                int iN23 = 0;
                int iN24 = 0;
                boolean zK9 = false;
                int iN25 = 0;
                boolean zK10 = false;
                d[] dVarArr2 = p9.j.f34504q;
                d[] dVarArr3 = dVarArr2;
                while (parcel.dataPosition() < iS12) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            iN22 = sf.n(parcel, i23);
                            break;
                        case 2:
                            iN23 = sf.n(parcel, i23);
                            break;
                        case 3:
                            iN24 = sf.n(parcel, i23);
                            break;
                        case 4:
                            strF6 = sf.f(parcel, i23);
                            break;
                        case 5:
                            iBinderM2 = sf.m(parcel, i23);
                            break;
                        case 6:
                            scopeArr = (Scope[]) sf.h(parcel, i23, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = sf.a(parcel, i23);
                            break;
                        case '\b':
                            account2 = (Account) sf.e(parcel, i23, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            sf.r(parcel, i23);
                            break;
                        case '\n':
                            dVarArr2 = (d[]) sf.h(parcel, i23, d.CREATOR);
                            break;
                        case 11:
                            dVarArr3 = (d[]) sf.h(parcel, i23, d.CREATOR);
                            break;
                        case '\f':
                            zK9 = sf.k(parcel, i23);
                            break;
                        case '\r':
                            iN25 = sf.n(parcel, i23);
                            break;
                        case 14:
                            zK10 = sf.k(parcel, i23);
                            break;
                        case 15:
                            strF7 = sf.f(parcel, i23);
                            break;
                    }
                }
                sf.j(parcel, iS12);
                return new p9.j(iN22, iN23, iN24, strF6, iBinderM2, scopeArr, bundle, account2, dVarArr2, dVarArr3, zK9, iN25, zK10, strF7);
            case 15:
                int iS13 = sf.s(parcel);
                String strF8 = null;
                while (parcel.dataPosition() < iS13) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 1) {
                        sf.r(parcel, i24);
                    } else {
                        strF8 = sf.f(parcel, i24);
                    }
                }
                sf.j(parcel, iS13);
                return new qd.g(strF8);
            case 16:
                int iS14 = sf.s(parcel);
                String strF9 = null;
                String strF10 = null;
                while (parcel.dataPosition() < iS14) {
                    int i25 = parcel.readInt();
                    char c19 = (char) i25;
                    if (c19 == 1) {
                        strF9 = sf.f(parcel, i25);
                    } else if (c19 != 2) {
                        sf.r(parcel, i25);
                    } else {
                        strF10 = sf.f(parcel, i25);
                    }
                }
                sf.j(parcel, iS14);
                return new qd.h(strF9, strF10);
            case 17:
                int iS15 = sf.s(parcel);
                String strF11 = null;
                String strF12 = null;
                String strF13 = null;
                while (parcel.dataPosition() < iS15) {
                    int i26 = parcel.readInt();
                    char c21 = (char) i26;
                    if (c21 == 1) {
                        strF11 = sf.f(parcel, i26);
                    } else if (c21 == 2) {
                        strF12 = sf.f(parcel, i26);
                    } else if (c21 != 3) {
                        sf.r(parcel, i26);
                    } else {
                        strF13 = sf.f(parcel, i26);
                    }
                }
                sf.j(parcel, iS15);
                return new qd.s(strF11, strF12, strF13);
            case 18:
                int iS16 = sf.s(parcel);
                String strF14 = null;
                String strF15 = null;
                String strF16 = null;
                String strF17 = null;
                boolean zK11 = false;
                while (parcel.dataPosition() < iS16) {
                    int i27 = parcel.readInt();
                    char c22 = (char) i27;
                    if (c22 == 1) {
                        strF14 = sf.f(parcel, i27);
                    } else if (c22 == 2) {
                        strF15 = sf.f(parcel, i27);
                    } else if (c22 == 4) {
                        strF16 = sf.f(parcel, i27);
                    } else if (c22 == 5) {
                        zK11 = sf.k(parcel, i27);
                    } else if (c22 != 6) {
                        sf.r(parcel, i27);
                    } else {
                        strF17 = sf.f(parcel, i27);
                    }
                }
                sf.j(parcel, iS16);
                return new qd.j(strF14, strF15, strF16, strF17, zK11);
            case 19:
                int iS17 = sf.s(parcel);
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                long jO5 = 0;
                while (parcel.dataPosition() < iS17) {
                    int i28 = parcel.readInt();
                    char c23 = (char) i28;
                    if (c23 == 1) {
                        strF18 = sf.f(parcel, i28);
                    } else if (c23 == 2) {
                        strF19 = sf.f(parcel, i28);
                    } else if (c23 == 3) {
                        jO5 = sf.o(parcel, i28);
                    } else if (c23 != 4) {
                        sf.r(parcel, i28);
                    } else {
                        strF20 = sf.f(parcel, i28);
                    }
                }
                sf.j(parcel, iS17);
                return new qd.k(strF18, strF19, strF20, jO5);
            case 20:
                int iS18 = sf.s(parcel);
                String strF21 = null;
                while (parcel.dataPosition() < iS18) {
                    int i29 = parcel.readInt();
                    if (((char) i29) != 1) {
                        sf.r(parcel, i29);
                    } else {
                        strF21 = sf.f(parcel, i29);
                    }
                }
                sf.j(parcel, iS18);
                return new qd.l(strF21);
            case 21:
                int iS19 = sf.s(parcel);
                String strF22 = null;
                String strF23 = null;
                n0 n0Var = null;
                long jO6 = 0;
                while (parcel.dataPosition() < iS19) {
                    int i31 = parcel.readInt();
                    char c24 = (char) i31;
                    if (c24 == 1) {
                        strF22 = sf.f(parcel, i31);
                    } else if (c24 == 2) {
                        strF23 = sf.f(parcel, i31);
                    } else if (c24 == 3) {
                        jO6 = sf.o(parcel, i31);
                    } else if (c24 != 4) {
                        sf.r(parcel, i31);
                    } else {
                        n0Var = (n0) sf.e(parcel, i31, n0.CREATOR);
                    }
                }
                sf.j(parcel, iS19);
                return new qd.m(strF22, strF23, jO6, n0Var);
            case 22:
                int iS20 = sf.s(parcel);
                String strF24 = null;
                String strF25 = null;
                while (parcel.dataPosition() < iS20) {
                    int i32 = parcel.readInt();
                    char c25 = (char) i32;
                    if (c25 == 1) {
                        strF24 = sf.f(parcel, i32);
                    } else if (c25 != 2) {
                        sf.r(parcel, i32);
                    } else {
                        strF25 = sf.f(parcel, i32);
                    }
                }
                sf.j(parcel, iS20);
                return new qd.n(strF24, strF25);
            case 23:
                int iS21 = sf.s(parcel);
                String strF26 = null;
                String strF27 = null;
                String strF28 = null;
                o0 o0Var = null;
                String strF29 = null;
                String strF30 = null;
                String strF31 = null;
                while (parcel.dataPosition() < iS21) {
                    int i33 = parcel.readInt();
                    switch ((char) i33) {
                        case 1:
                            strF26 = sf.f(parcel, i33);
                            break;
                        case 2:
                            strF27 = sf.f(parcel, i33);
                            break;
                        case 3:
                            strF28 = sf.f(parcel, i33);
                            break;
                        case 4:
                            o0Var = (o0) sf.e(parcel, i33, o0.CREATOR);
                            break;
                        case 5:
                            strF29 = sf.f(parcel, i33);
                            break;
                        case 6:
                            strF30 = sf.f(parcel, i33);
                            break;
                        case 7:
                            strF31 = sf.f(parcel, i33);
                            break;
                        default:
                            sf.r(parcel, i33);
                            break;
                    }
                }
                sf.j(parcel, iS21);
                return new qd.t(strF26, strF27, strF28, o0Var, strF29, strF30, strF31);
            case 24:
                int iS22 = sf.s(parcel);
                String strF32 = null;
                String strF33 = null;
                String strF34 = null;
                String strF35 = null;
                boolean zK12 = false;
                while (parcel.dataPosition() < iS22) {
                    int i34 = parcel.readInt();
                    char c26 = (char) i34;
                    if (c26 == 1) {
                        strF32 = sf.f(parcel, i34);
                    } else if (c26 == 2) {
                        strF33 = sf.f(parcel, i34);
                    } else if (c26 == 3) {
                        strF34 = sf.f(parcel, i34);
                    } else if (c26 == 4) {
                        strF35 = sf.f(parcel, i34);
                    } else if (c26 != 5) {
                        sf.r(parcel, i34);
                    } else {
                        zK12 = sf.k(parcel, i34);
                    }
                }
                sf.j(parcel, iS22);
                return new qd.b(strF32, strF33, strF34, strF35, zK12);
            case 25:
                int iS23 = sf.s(parcel);
                String strF36 = null;
                while (parcel.dataPosition() < iS23) {
                    int i35 = parcel.readInt();
                    if (((char) i35) != 1) {
                        sf.r(parcel, i35);
                    } else {
                        strF36 = sf.f(parcel, i35);
                    }
                }
                sf.j(parcel, iS23);
                return new qd.c(strF36);
            case 26:
                return new s1.b(parcel);
            case 27:
                return new s1.c(parcel);
            case 28:
                q0 q0Var = new q0();
                q0Var.f38739b = parcel.readString();
                q0Var.f38740c = parcel.readInt();
                return q0Var;
            default:
                y0 y0Var = new y0();
                y0Var.f38822f = null;
                y0Var.f38823g = new ArrayList();
                y0Var.f38824h = new ArrayList();
                y0Var.f38818b = parcel.createStringArrayList();
                y0Var.f38819c = parcel.createStringArrayList();
                y0Var.f38820d = (s1.b[]) parcel.createTypedArray(s1.b.CREATOR);
                y0Var.f38821e = parcel.readInt();
                y0Var.f38822f = parcel.readString();
                y0Var.f38823g = parcel.createStringArrayList();
                y0Var.f38824h = parcel.createTypedArrayList(s1.c.CREATOR);
                y0Var.f38825i = parcel.createTypedArrayList(q0.CREATOR);
                return y0Var;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f29982a) {
            case 0:
                return new q[i11];
            case 1:
                return new BitmapTeleporter[i11];
            case 2:
                return new oc.a[i11];
            case 3:
                return new p.j[i11];
            case 4:
                return new k0[i11];
            case 5:
                return new p9.g[i11];
            case 6:
                return new p9.q[i11];
            case 7:
                return new p9.s[i11];
            case 8:
                return new p9.n[i11];
            case 9:
                return new x[i11];
            case 10:
                return new y[i11];
            case 11:
                return new p9.p[i11];
            case 12:
                return new l0[i11];
            case 13:
                return new p9.i[i11];
            case 14:
                return new p9.j[i11];
            case 15:
                return new qd.g[i11];
            case 16:
                return new qd.h[i11];
            case 17:
                return new qd.s[i11];
            case 18:
                return new qd.j[i11];
            case 19:
                return new qd.k[i11];
            case 20:
                return new qd.l[i11];
            case 21:
                return new qd.m[i11];
            case 22:
                return new qd.n[i11];
            case 23:
                return new qd.t[i11];
            case 24:
                return new qd.b[i11];
            case 25:
                return new qd.c[i11];
            case 26:
                return new s1.b[i11];
            case 27:
                return new s1.c[i11];
            case 28:
                return new q0[i11];
            default:
                return new y0[i11];
        }
    }
}
