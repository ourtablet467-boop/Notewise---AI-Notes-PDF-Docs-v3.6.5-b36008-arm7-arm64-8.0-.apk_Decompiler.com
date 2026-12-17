package rd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.g0;
import java.util.ArrayList;
import na.sf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38025a;

    public /* synthetic */ b(int i11) {
        this.f38025a = i11;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f38025a) {
            case 0:
                int iS = sf.s(parcel);
                d dVar = null;
                t tVar = null;
                qd.t tVar2 = null;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        dVar = (d) sf.e(parcel, i11, d.CREATOR);
                    } else if (c8 == 2) {
                        tVar = (t) sf.e(parcel, i11, t.CREATOR);
                    } else if (c8 != 3) {
                        sf.r(parcel, i11);
                    } else {
                        tVar2 = (qd.t) sf.e(parcel, i11, qd.t.CREATOR);
                    }
                }
                sf.j(parcel, iS);
                u uVar = new u();
                uVar.f38071b = dVar;
                uVar.f38072c = tVar;
                uVar.f38073d = tVar2;
                return uVar;
            case 1:
                int iS2 = sf.s(parcel);
                String strF = null;
                String strF2 = null;
                String strF3 = null;
                String strF4 = null;
                String strF5 = null;
                String strF6 = null;
                String strF7 = null;
                boolean zK = false;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            strF = sf.f(parcel, i12);
                            break;
                        case 2:
                            strF2 = sf.f(parcel, i12);
                            break;
                        case 3:
                            strF5 = sf.f(parcel, i12);
                            break;
                        case 4:
                            strF4 = sf.f(parcel, i12);
                            break;
                        case 5:
                            strF3 = sf.f(parcel, i12);
                            break;
                        case 6:
                            strF6 = sf.f(parcel, i12);
                            break;
                        case 7:
                            zK = sf.k(parcel, i12);
                            break;
                        case '\b':
                            strF7 = sf.f(parcel, i12);
                            break;
                        default:
                            sf.r(parcel, i12);
                            break;
                    }
                }
                sf.j(parcel, iS2);
                return new v(strF, strF2, strF3, strF4, strF5, strF6, zK, strF7);
            case 2:
                int iS3 = sf.s(parcel);
                l lVar = null;
                ArrayList arrayListI = null;
                g0 g0Var = null;
                v vVar = null;
                String strF8 = null;
                String strF9 = null;
                ArrayList arrayListI2 = null;
                ArrayList arrayListG = null;
                String strF10 = null;
                Boolean boolValueOf = null;
                e eVar = null;
                boolean zK2 = false;
                qd.t tVar3 = null;
                while (parcel.dataPosition() < iS3) {
                    int i13 = parcel.readInt();
                    ArrayList arrayList = arrayListI;
                    switch ((char) i13) {
                        case 1:
                            g0Var = (g0) sf.e(parcel, i13, g0.CREATOR);
                            break;
                        case 2:
                            vVar = (v) sf.e(parcel, i13, v.CREATOR);
                            break;
                        case 3:
                            strF8 = sf.f(parcel, i13);
                            break;
                        case 4:
                            strF9 = sf.f(parcel, i13);
                            break;
                        case 5:
                            arrayListI2 = sf.i(parcel, i13, v.CREATOR);
                            break;
                        case 6:
                            arrayListG = sf.g(parcel, i13);
                            break;
                        case 7:
                            strF10 = sf.f(parcel, i13);
                            break;
                        case '\b':
                            int iQ = sf.q(parcel, i13);
                            if (iQ != 0) {
                                sf.u(parcel, iQ, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            } else {
                                boolValueOf = null;
                            }
                            break;
                        case '\t':
                            eVar = (e) sf.e(parcel, i13, e.CREATOR);
                            break;
                        case '\n':
                            zK2 = sf.k(parcel, i13);
                            break;
                        case 11:
                            tVar3 = (qd.t) sf.e(parcel, i13, qd.t.CREATOR);
                            break;
                        case '\f':
                            lVar = (l) sf.e(parcel, i13, l.CREATOR);
                            break;
                        case '\r':
                            arrayListI = sf.i(parcel, i13, qd.s.CREATOR);
                            continue;
                        default:
                            sf.r(parcel, i13);
                            break;
                    }
                    arrayListI = arrayList;
                }
                sf.j(parcel, iS3);
                d dVar2 = new d();
                dVar2.f38026b = g0Var;
                dVar2.f38027c = vVar;
                dVar2.f38028d = strF8;
                dVar2.f38029e = strF9;
                dVar2.f38030f = arrayListI2;
                dVar2.f38031g = arrayListG;
                dVar2.f38032h = strF10;
                dVar2.f38033i = boolValueOf;
                dVar2.f38034j = eVar;
                dVar2.k = zK2;
                dVar2.f38035l = tVar3;
                dVar2.f38036m = lVar;
                dVar2.f38037n = arrayListI;
                return dVar2;
            case 3:
                int iS4 = sf.s(parcel);
                long jO = 0;
                long jO2 = 0;
                while (parcel.dataPosition() < iS4) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        jO = sf.o(parcel, i14);
                    } else if (c11 != 2) {
                        sf.r(parcel, i14);
                    } else {
                        jO2 = sf.o(parcel, i14);
                    }
                }
                sf.j(parcel, iS4);
                return new e(jO, jO2);
            case 4:
                int iS5 = sf.s(parcel);
                ArrayList arrayListI3 = null;
                ArrayList arrayListI4 = null;
                while (parcel.dataPosition() < iS5) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        arrayListI3 = sf.i(parcel, i15, qd.k.CREATOR);
                    } else if (c12 != 2) {
                        sf.r(parcel, i15);
                    } else {
                        arrayListI4 = sf.i(parcel, i15, qd.m.CREATOR);
                    }
                }
                sf.j(parcel, iS5);
                return new l(arrayListI3, arrayListI4);
            default:
                int iS6 = sf.s(parcel);
                String strF11 = null;
                boolean zK3 = false;
                String strF12 = null;
                while (parcel.dataPosition() < iS6) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 1) {
                        strF11 = sf.f(parcel, i16);
                    } else if (c13 == 2) {
                        strF12 = sf.f(parcel, i16);
                    } else if (c13 != 3) {
                        sf.r(parcel, i16);
                    } else {
                        zK3 = sf.k(parcel, i16);
                    }
                }
                sf.j(parcel, iS6);
                return new t(strF11, strF12, zK3);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f38025a) {
            case 0:
                return new u[i11];
            case 1:
                return new v[i11];
            case 2:
                return new d[i11];
            case 3:
                return new e[i11];
            case 4:
                return new l[i11];
            default:
                return new t[i11];
        }
    }
}
