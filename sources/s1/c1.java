package s1;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.perf.metrics.Trace;
import com.huawei.hms.network.embedded.x5;
import java.util.ArrayList;
import na.sf;
import na.tf;
import va.d4;
import va.k3;
import va.n3;
import va.o3;
import va.p3;
import va.y3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38618a;

    public /* synthetic */ c1(int i11) {
        this.f38618a = i11;
    }

    public static void a(va.t tVar, Parcel parcel, int i11) {
        String str = tVar.f42849b;
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 2, str);
        tf.g(parcel, 3, tVar.f42850c, i11);
        tf.h(parcel, 4, tVar.f42851d);
        long j11 = tVar.f42852e;
        tf.l(parcel, 5, 8);
        parcel.writeLong(j11);
        long j12 = tVar.f42853f;
        tf.l(parcel, 6, 8);
        parcel.writeLong(j12);
        tf.n(iM, parcel);
    }

    public static void b(y3 y3Var, Parcel parcel) {
        int i11 = y3Var.f43064b;
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(i11);
        tf.h(parcel, 2, y3Var.f43065c);
        long j11 = y3Var.f43066d;
        tf.l(parcel, 3, 8);
        parcel.writeLong(j11);
        tf.f(parcel, 4, y3Var.f43067e);
        tf.h(parcel, 6, y3Var.f43068f);
        tf.h(parcel, 7, y3Var.f43069g);
        Double d11 = y3Var.f43070h;
        if (d11 != null) {
            tf.l(parcel, 8, 8);
            parcel.writeDouble(d11.doubleValue());
        }
        tf.n(iM, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f38618a) {
            case 0:
                return new d1(parcel);
            case 1:
                int iS = sf.s(parcel);
                int iN = 102;
                long jO = x5.g.f14170g;
                long jO2 = 600000;
                boolean zK = false;
                long jO3 = 0;
                float fL = 0.0f;
                int iN2 = Integer.MAX_VALUE;
                long jO4 = Long.MAX_VALUE;
                boolean zK2 = false;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    boolean z5 = zK2;
                    switch ((char) i11) {
                        case 1:
                            iN = sf.n(parcel, i11);
                            break;
                        case 2:
                            jO = sf.o(parcel, i11);
                            break;
                        case 3:
                            jO2 = sf.o(parcel, i11);
                            break;
                        case 4:
                            zK = sf.k(parcel, i11);
                            break;
                        case 5:
                            jO4 = sf.o(parcel, i11);
                            break;
                        case 6:
                            iN2 = sf.n(parcel, i11);
                            break;
                        case 7:
                            fL = sf.l(parcel, i11);
                            break;
                        case '\b':
                            jO3 = sf.o(parcel, i11);
                            break;
                        case '\t':
                            zK2 = sf.k(parcel, i11);
                            continue;
                        default:
                            sf.r(parcel, i11);
                            break;
                    }
                    zK2 = z5;
                }
                sf.j(parcel, iS);
                LocationRequest locationRequest = new LocationRequest();
                locationRequest.f8692b = iN;
                locationRequest.f8693c = jO;
                locationRequest.f8694d = jO2;
                locationRequest.f8695e = zK;
                locationRequest.f8696f = jO4;
                locationRequest.f8697g = iN2;
                locationRequest.f8698h = fL;
                locationRequest.f8699i = jO3;
                locationRequest.f8700j = zK2;
                return locationRequest;
            case 2:
                t6.e eVar = new t6.e(parcel);
                eVar.f39971b = parcel.readString();
                eVar.f39973d = parcel.readFloat();
                eVar.f39974e = parcel.readInt() == 1;
                eVar.f39975f = parcel.readString();
                eVar.f39976g = parcel.readInt();
                eVar.f39977h = parcel.readInt();
                return eVar;
            case 3:
                int iS2 = sf.s(parcel);
                boolean zK3 = false;
                int iN3 = 0;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    char c8 = (char) i12;
                    if (c8 == 1) {
                        zK3 = sf.k(parcel, i12);
                    } else if (c8 != 2) {
                        sf.r(parcel, i12);
                    } else {
                        iN3 = sf.n(parcel, i12);
                    }
                }
                sf.j(parcel, iS2);
                return new t9.a(iN3, zK3);
            case 4:
                int iS3 = sf.s(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iS3) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        sf.r(parcel, i13);
                    } else {
                        pendingIntent = (PendingIntent) sf.e(parcel, i13, PendingIntent.CREATOR);
                    }
                }
                sf.j(parcel, iS3);
                return new t9.b(pendingIntent);
            case 5:
                int iS4 = sf.s(parcel);
                int iN4 = 0;
                boolean zK4 = false;
                while (parcel.dataPosition() < iS4) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        iN4 = sf.n(parcel, i14);
                    } else if (c11 != 2) {
                        sf.r(parcel, i14);
                    } else {
                        zK4 = sf.k(parcel, i14);
                    }
                }
                sf.j(parcel, iS4);
                return new t9.c(iN4, zK4);
            case 6:
                int iS5 = sf.s(parcel);
                ArrayList arrayListI = null;
                String strF = null;
                boolean zK5 = false;
                String strF2 = null;
                while (parcel.dataPosition() < iS5) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        arrayListI = sf.i(parcel, i15, n9.d.CREATOR);
                    } else if (c12 == 2) {
                        zK5 = sf.k(parcel, i15);
                    } else if (c12 == 3) {
                        strF2 = sf.f(parcel, i15);
                    } else if (c12 != 4) {
                        sf.r(parcel, i15);
                    } else {
                        strF = sf.f(parcel, i15);
                    }
                }
                sf.j(parcel, iS5);
                return new u9.a(arrayListI, zK5, strF2, strF);
            case 7:
                um.a aVar = new um.a();
                aVar.f41385b = parcel.readInt();
                aVar.f41386c = parcel.createTypedArrayList(um.b.CREATOR);
                return aVar;
            case 8:
                um.b bVar = new um.b();
                bVar.f41388c = 1;
                bVar.f41387b = parcel.readInt();
                bVar.f41388c = parcel.readInt();
                bVar.f41389d = parcel.readFloat();
                bVar.f41390e = parcel.readFloat();
                bVar.f41391f = parcel.readFloat();
                bVar.f41392g = parcel.readLong();
                return bVar;
            case 9:
                int iS6 = sf.s(parcel);
                long jO5 = 0;
                long jO6 = 0;
                int iN5 = 0;
                while (parcel.dataPosition() < iS6) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 1) {
                        jO5 = sf.o(parcel, i16);
                    } else if (c13 == 2) {
                        iN5 = sf.n(parcel, i16);
                    } else if (c13 != 3) {
                        sf.r(parcel, i16);
                    } else {
                        jO6 = sf.o(parcel, i16);
                    }
                }
                sf.j(parcel, iS6);
                return new va.d(jO5, jO6, iN5);
            case 10:
                int iS7 = sf.s(parcel);
                String strF3 = null;
                String strF4 = null;
                y3 y3Var = null;
                String strF5 = null;
                va.t tVar = null;
                va.t tVar2 = null;
                va.t tVar3 = null;
                long jO7 = 0;
                long jO8 = 0;
                long jO9 = 0;
                boolean zK6 = false;
                while (parcel.dataPosition() < iS7) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            strF3 = sf.f(parcel, i17);
                            break;
                        case 3:
                            strF4 = sf.f(parcel, i17);
                            break;
                        case 4:
                            y3Var = (y3) sf.e(parcel, i17, y3.CREATOR);
                            break;
                        case 5:
                            jO7 = sf.o(parcel, i17);
                            break;
                        case 6:
                            zK6 = sf.k(parcel, i17);
                            break;
                        case 7:
                            strF5 = sf.f(parcel, i17);
                            break;
                        case '\b':
                            tVar = (va.t) sf.e(parcel, i17, va.t.CREATOR);
                            break;
                        case '\t':
                            jO8 = sf.o(parcel, i17);
                            break;
                        case '\n':
                            tVar2 = (va.t) sf.e(parcel, i17, va.t.CREATOR);
                            break;
                        case 11:
                            jO9 = sf.o(parcel, i17);
                            break;
                        case '\f':
                            tVar3 = (va.t) sf.e(parcel, i17, va.t.CREATOR);
                            break;
                        default:
                            sf.r(parcel, i17);
                            break;
                    }
                }
                sf.j(parcel, iS7);
                return new va.e(strF3, strF4, y3Var, jO7, zK6, strF5, tVar, jO8, tVar2, jO9, tVar3);
            case 11:
                int iS8 = sf.s(parcel);
                Bundle bundleA = null;
                while (parcel.dataPosition() < iS8) {
                    int i18 = parcel.readInt();
                    if (((char) i18) != 1) {
                        sf.r(parcel, i18);
                    } else {
                        bundleA = sf.a(parcel, i18);
                    }
                }
                sf.j(parcel, iS8);
                return new va.i(bundleA);
            case 12:
                int iS9 = sf.s(parcel);
                Bundle bundleA2 = null;
                while (parcel.dataPosition() < iS9) {
                    int i19 = parcel.readInt();
                    if (((char) i19) != 2) {
                        sf.r(parcel, i19);
                    } else {
                        bundleA2 = sf.a(parcel, i19);
                    }
                }
                sf.j(parcel, iS9);
                return new va.s(bundleA2);
            case 13:
                int iS10 = sf.s(parcel);
                long jO10 = 0;
                long jO11 = 0;
                String strF6 = null;
                va.s sVar = null;
                String strF7 = null;
                while (parcel.dataPosition() < iS10) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 2) {
                        strF6 = sf.f(parcel, i21);
                    } else if (c14 == 3) {
                        sVar = (va.s) sf.e(parcel, i21, va.s.CREATOR);
                    } else if (c14 == 4) {
                        strF7 = sf.f(parcel, i21);
                    } else if (c14 == 5) {
                        jO10 = sf.o(parcel, i21);
                    } else if (c14 != 6) {
                        sf.r(parcel, i21);
                    } else {
                        jO11 = sf.o(parcel, i21);
                    }
                }
                sf.j(parcel, iS10);
                return new va.t(strF6, sVar, strF7, jO10, jO11);
            case 14:
                int iS11 = sf.s(parcel);
                int iN6 = 0;
                long jO12 = 0;
                String strF8 = null;
                while (parcel.dataPosition() < iS11) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 1) {
                        strF8 = sf.f(parcel, i22);
                    } else if (c15 == 2) {
                        jO12 = sf.o(parcel, i22);
                    } else if (c15 != 3) {
                        sf.r(parcel, i22);
                    } else {
                        iN6 = sf.n(parcel, i22);
                    }
                }
                sf.j(parcel, iS11);
                return new k3(strF8, jO12, iN6);
            case 15:
                int iS12 = sf.s(parcel);
                byte[] bArrB = null;
                String strF9 = null;
                Bundle bundleA3 = null;
                String strF10 = null;
                long jO13 = 0;
                long jO14 = 0;
                int iN7 = 0;
                while (parcel.dataPosition() < iS12) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 1:
                            jO13 = sf.o(parcel, i23);
                            break;
                        case 2:
                            bArrB = sf.b(parcel, i23);
                            break;
                        case 3:
                            strF9 = sf.f(parcel, i23);
                            break;
                        case 4:
                            bundleA3 = sf.a(parcel, i23);
                            break;
                        case 5:
                            iN7 = sf.n(parcel, i23);
                            break;
                        case 6:
                            jO14 = sf.o(parcel, i23);
                            break;
                        case 7:
                            strF10 = sf.f(parcel, i23);
                            break;
                        default:
                            sf.r(parcel, i23);
                            break;
                    }
                }
                sf.j(parcel, iS12);
                return new n3(jO13, bArrB, strF9, bundleA3, iN7, jO14, strF10);
            case 16:
                int iS13 = sf.s(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (true) {
                        if (parcel.dataPosition() >= iS13) {
                            sf.j(parcel, iS13);
                            return new o3(arrayList);
                        }
                        int i24 = parcel.readInt();
                        if (((char) i24) != 1) {
                            sf.r(parcel, i24);
                        } else {
                            int iQ = sf.q(parcel, i24);
                            int iDataPosition = parcel.dataPosition();
                            if (iQ == 0) {
                                break;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int i25 = parcel.readInt();
                            for (int i26 = 0; i26 < i25; i26++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(iDataPosition + iQ);
                            arrayList = arrayList2;
                        }
                    }
                }
                break;
            case 17:
                int iS14 = sf.s(parcel);
                ArrayList arrayListI2 = null;
                while (parcel.dataPosition() < iS14) {
                    int i27 = parcel.readInt();
                    if (((char) i27) != 1) {
                        sf.r(parcel, i27);
                    } else {
                        arrayListI2 = sf.i(parcel, i27, n3.CREATOR);
                    }
                }
                sf.j(parcel, iS14);
                return new p3(arrayListI2);
            case 18:
                int iS15 = sf.s(parcel);
                String strF11 = null;
                Long lP = null;
                Float fValueOf = null;
                String strF12 = null;
                String strF13 = null;
                Double dValueOf = null;
                long jO15 = 0;
                int iN8 = 0;
                while (parcel.dataPosition() < iS15) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iN8 = sf.n(parcel, i28);
                            break;
                        case 2:
                            strF11 = sf.f(parcel, i28);
                            break;
                        case 3:
                            jO15 = sf.o(parcel, i28);
                            break;
                        case 4:
                            lP = sf.p(parcel, i28);
                            break;
                        case 5:
                            int iQ2 = sf.q(parcel, i28);
                            if (iQ2 == 0) {
                                fValueOf = null;
                            } else {
                                sf.u(parcel, iQ2, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            }
                            break;
                        case 6:
                            strF12 = sf.f(parcel, i28);
                            break;
                        case 7:
                            strF13 = sf.f(parcel, i28);
                            break;
                        case '\b':
                            int iQ3 = sf.q(parcel, i28);
                            if (iQ3 == 0) {
                                dValueOf = null;
                            } else {
                                sf.u(parcel, iQ3, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            }
                            break;
                        default:
                            sf.r(parcel, i28);
                            break;
                    }
                }
                sf.j(parcel, iS15);
                return new y3(iN8, strF11, jO15, lP, fValueOf, strF12, strF13, dValueOf);
            case 19:
                int iS16 = sf.s(parcel);
                long jO16 = 0;
                long jO17 = 0;
                long jO18 = 0;
                long jO19 = 0;
                long jO20 = 0;
                long jO21 = 0;
                long jO22 = 0;
                long jO23 = 0;
                boolean zK7 = false;
                int iN9 = 0;
                boolean zK8 = false;
                boolean zK9 = false;
                int iN10 = 0;
                int iN11 = 0;
                String strF14 = "";
                String strF15 = strF14;
                String strF16 = strF15;
                String strF17 = strF16;
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                String strF21 = null;
                String strF22 = null;
                String strF23 = null;
                Boolean boolValueOf = null;
                ArrayList arrayListG = null;
                String strF24 = null;
                String strF25 = null;
                int iN12 = 100;
                boolean zK10 = true;
                boolean zK11 = true;
                long jO24 = -2147483648L;
                while (parcel.dataPosition() < iS16) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 2:
                            strF18 = sf.f(parcel, i29);
                            break;
                        case 3:
                            strF19 = sf.f(parcel, i29);
                            break;
                        case 4:
                            strF20 = sf.f(parcel, i29);
                            break;
                        case 5:
                            strF21 = sf.f(parcel, i29);
                            break;
                        case 6:
                            jO16 = sf.o(parcel, i29);
                            break;
                        case 7:
                            jO17 = sf.o(parcel, i29);
                            break;
                        case '\b':
                            strF22 = sf.f(parcel, i29);
                            break;
                        case '\t':
                            zK10 = sf.k(parcel, i29);
                            break;
                        case '\n':
                            zK7 = sf.k(parcel, i29);
                            break;
                        case 11:
                            jO24 = sf.o(parcel, i29);
                            break;
                        case '\f':
                            strF23 = sf.f(parcel, i29);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            sf.r(parcel, i29);
                            break;
                        case 14:
                            jO18 = sf.o(parcel, i29);
                            break;
                        case 15:
                            iN9 = sf.n(parcel, i29);
                            break;
                        case 16:
                            zK11 = sf.k(parcel, i29);
                            break;
                        case 18:
                            zK8 = sf.k(parcel, i29);
                            break;
                        case 21:
                            int iQ4 = sf.q(parcel, i29);
                            if (iQ4 == 0) {
                                boolValueOf = null;
                            } else {
                                sf.u(parcel, iQ4, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            }
                            break;
                        case 22:
                            jO19 = sf.o(parcel, i29);
                            break;
                        case 23:
                            arrayListG = sf.g(parcel, i29);
                            break;
                        case 25:
                            strF14 = sf.f(parcel, i29);
                            break;
                        case 26:
                            strF15 = sf.f(parcel, i29);
                            break;
                        case 27:
                            strF24 = sf.f(parcel, i29);
                            break;
                        case 28:
                            zK9 = sf.k(parcel, i29);
                            break;
                        case 29:
                            jO20 = sf.o(parcel, i29);
                            break;
                        case 30:
                            iN12 = sf.n(parcel, i29);
                            break;
                        case 31:
                            strF16 = sf.f(parcel, i29);
                            break;
                        case ' ':
                            iN10 = sf.n(parcel, i29);
                            break;
                        case '\"':
                            jO21 = sf.o(parcel, i29);
                            break;
                        case '#':
                            strF25 = sf.f(parcel, i29);
                            break;
                        case '$':
                            strF17 = sf.f(parcel, i29);
                            break;
                        case '%':
                            jO22 = sf.o(parcel, i29);
                            break;
                        case '&':
                            iN11 = sf.n(parcel, i29);
                            break;
                        case '\'':
                            jO23 = sf.o(parcel, i29);
                            break;
                    }
                }
                sf.j(parcel, iS16);
                return new d4(strF18, strF19, strF20, strF21, jO16, jO17, strF22, zK10, zK7, jO24, strF23, jO18, iN9, zK11, zK8, boolValueOf, jO19, arrayListG, strF14, strF15, strF24, zK9, jO20, iN12, strF16, iN10, jO21, strF25, strF17, jO22, iN11, jO23);
            case 20:
                return new wf.c(parcel);
            case 21:
                return new Trace(parcel, false);
            case 22:
                xb.j jVar = new xb.j();
                jVar.f45197b = parcel.readInt();
                jVar.f45198c = (ub.k) parcel.readParcelable(xb.j.class.getClassLoader());
                return jVar;
            case 23:
                y0.h hVar = new y0.h(parcel);
                hVar.f45806b = parcel.readInt();
                return hVar;
            case 24:
                return new ParcelImpl(parcel);
            case 25:
                int iS17 = sf.s(parcel);
                Intent intent = null;
                int iN13 = 0;
                int iN14 = 0;
                while (parcel.dataPosition() < iS17) {
                    int i31 = parcel.readInt();
                    char c16 = (char) i31;
                    if (c16 == 1) {
                        iN13 = sf.n(parcel, i31);
                    } else if (c16 == 2) {
                        iN14 = sf.n(parcel, i31);
                    } else if (c16 != 3) {
                        sf.r(parcel, i31);
                    } else {
                        intent = (Intent) sf.e(parcel, i31, Intent.CREATOR);
                    }
                }
                sf.j(parcel, iS17);
                return new ya.b(iN13, iN14, intent);
            case 26:
                int iS18 = sf.s(parcel);
                ArrayList arrayListG2 = null;
                String strF26 = null;
                while (parcel.dataPosition() < iS18) {
                    int i32 = parcel.readInt();
                    char c17 = (char) i32;
                    if (c17 == 1) {
                        arrayListG2 = sf.g(parcel, i32);
                    } else if (c17 != 2) {
                        sf.r(parcel, i32);
                    } else {
                        strF26 = sf.f(parcel, i32);
                    }
                }
                sf.j(parcel, iS18);
                return new ya.f(strF26, arrayListG2);
            case 27:
                int iS19 = sf.s(parcel);
                p9.x xVar = null;
                int iN15 = 0;
                while (parcel.dataPosition() < iS19) {
                    int i33 = parcel.readInt();
                    char c18 = (char) i33;
                    if (c18 == 1) {
                        iN15 = sf.n(parcel, i33);
                    } else if (c18 != 2) {
                        sf.r(parcel, i33);
                    } else {
                        xVar = (p9.x) sf.e(parcel, i33, p9.x.CREATOR);
                    }
                }
                sf.j(parcel, iS19);
                return new ya.g(iN15, xVar);
            case 28:
                int iS20 = sf.s(parcel);
                n9.b bVar2 = null;
                int iN16 = 0;
                p9.y yVar = null;
                while (parcel.dataPosition() < iS20) {
                    int i34 = parcel.readInt();
                    char c19 = (char) i34;
                    if (c19 == 1) {
                        iN16 = sf.n(parcel, i34);
                    } else if (c19 == 2) {
                        bVar2 = (n9.b) sf.e(parcel, i34, n9.b.CREATOR);
                    } else if (c19 != 3) {
                        sf.r(parcel, i34);
                    } else {
                        yVar = (p9.y) sf.e(parcel, i34, p9.y.CREATOR);
                    }
                }
                sf.j(parcel, iS20);
                return new ya.h(iN16, bVar2, yVar);
            default:
                return new zf.a(parcel);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f38618a) {
            case 0:
                return new d1[i11];
            case 1:
                return new LocationRequest[i11];
            case 2:
                return new t6.e[i11];
            case 3:
                return new t9.a[i11];
            case 4:
                return new t9.b[i11];
            case 5:
                return new t9.c[i11];
            case 6:
                return new u9.a[i11];
            case 7:
                return new um.a[i11];
            case 8:
                return new um.b[i11];
            case 9:
                return new va.d[i11];
            case 10:
                return new va.e[i11];
            case 11:
                return new va.i[i11];
            case 12:
                return new va.s[i11];
            case 13:
                return new va.t[i11];
            case 14:
                return new k3[i11];
            case 15:
                return new n3[i11];
            case 16:
                return new o3[i11];
            case 17:
                return new p3[i11];
            case 18:
                return new y3[i11];
            case 19:
                return new d4[i11];
            case 20:
                return new wf.c[i11];
            case 21:
                return new Trace[i11];
            case 22:
                return new xb.j[i11];
            case 23:
                return new y0.h[i11];
            case 24:
                return new ParcelImpl[i11];
            case 25:
                return new ya.b[i11];
            case 26:
                return new ya.f[i11];
            case 27:
                return new ya.g[i11];
            case 28:
                return new ya.h[i11];
            default:
                return new zf.a[i11];
        }
    }
}
