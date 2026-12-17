package pa;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c3 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34659a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f34659a) {
            case 0:
                int iS = na.sf.s(parcel);
                float fL = 0.0f;
                int iN = 0;
                int iN2 = 0;
                int iN3 = 0;
                int iN4 = 0;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 2) {
                        iN = na.sf.n(parcel, i11);
                    } else if (c8 == 3) {
                        iN2 = na.sf.n(parcel, i11);
                    } else if (c8 == 4) {
                        iN3 = na.sf.n(parcel, i11);
                    } else if (c8 == 5) {
                        iN4 = na.sf.n(parcel, i11);
                    } else if (c8 != 6) {
                        na.sf.r(parcel, i11);
                    } else {
                        fL = na.sf.l(parcel, i11);
                    }
                }
                na.sf.j(parcel, iS);
                return new b2(iN, iN2, iN3, iN4, fL);
            case 1:
                int iS2 = na.sf.s(parcel);
                int iN5 = 0;
                boolean zK = false;
                int iN6 = 0;
                int iN7 = 0;
                be[] beVarArr = null;
                b2 b2Var = null;
                b2 b2Var2 = null;
                b2 b2Var3 = null;
                String strF = null;
                String strF2 = null;
                float fL2 = 0.0f;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            beVarArr = (be[]) na.sf.h(parcel, i12, be.CREATOR);
                            break;
                        case 3:
                            b2Var = (b2) na.sf.e(parcel, i12, b2.CREATOR);
                            break;
                        case 4:
                            b2Var2 = (b2) na.sf.e(parcel, i12, b2.CREATOR);
                            break;
                        case 5:
                            b2Var3 = (b2) na.sf.e(parcel, i12, b2.CREATOR);
                            break;
                        case 6:
                            strF = na.sf.f(parcel, i12);
                            break;
                        case 7:
                            fL2 = na.sf.l(parcel, i12);
                            break;
                        case '\b':
                            strF2 = na.sf.f(parcel, i12);
                            break;
                        case '\t':
                            iN5 = na.sf.n(parcel, i12);
                            break;
                        case '\n':
                            zK = na.sf.k(parcel, i12);
                            break;
                        case 11:
                            iN6 = na.sf.n(parcel, i12);
                            break;
                        case '\f':
                            iN7 = na.sf.n(parcel, i12);
                            break;
                        default:
                            na.sf.r(parcel, i12);
                            break;
                    }
                }
                na.sf.j(parcel, iS2);
                return new h8(beVarArr, b2Var, b2Var2, b2Var3, strF, fL2, strF2, iN5, zK, iN6, iN7);
            case 2:
                int iS3 = na.sf.s(parcel);
                while (parcel.dataPosition() < iS3) {
                    na.sf.r(parcel, parcel.readInt());
                }
                na.sf.j(parcel, iS3);
                return new ha();
            case 3:
                int iS4 = na.sf.s(parcel);
                String strF3 = null;
                while (parcel.dataPosition() < iS4) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        na.sf.r(parcel, i13);
                    } else {
                        strF3 = na.sf.f(parcel, i13);
                    }
                }
                na.sf.j(parcel, iS4);
                return new ac(strF3);
            case 4:
                int iS5 = na.sf.s(parcel);
                boolean zK2 = false;
                ha[] haVarArr = null;
                b2 b2Var4 = null;
                b2 b2Var5 = null;
                String strF4 = null;
                String strF5 = null;
                float fL3 = 0.0f;
                while (parcel.dataPosition() < iS5) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            haVarArr = (ha[]) na.sf.h(parcel, i14, ha.CREATOR);
                            break;
                        case 3:
                            b2Var4 = (b2) na.sf.e(parcel, i14, b2.CREATOR);
                            break;
                        case 4:
                            b2Var5 = (b2) na.sf.e(parcel, i14, b2.CREATOR);
                            break;
                        case 5:
                            strF4 = na.sf.f(parcel, i14);
                            break;
                        case 6:
                            fL3 = na.sf.l(parcel, i14);
                            break;
                        case 7:
                            strF5 = na.sf.f(parcel, i14);
                            break;
                        case '\b':
                            zK2 = na.sf.k(parcel, i14);
                            break;
                        default:
                            na.sf.r(parcel, i14);
                            break;
                    }
                }
                na.sf.j(parcel, iS5);
                return new be(haVarArr, b2Var4, b2Var5, strF4, fL3, strF5, zK2);
            case 5:
                int iS6 = na.sf.s(parcel);
                String strF6 = null;
                Rect rect = null;
                ArrayList arrayListI = null;
                String strF7 = null;
                ArrayList arrayListI2 = null;
                while (parcel.dataPosition() < iS6) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        strF6 = na.sf.f(parcel, i15);
                    } else if (c11 == 2) {
                        rect = (Rect) na.sf.e(parcel, i15, Rect.CREATOR);
                    } else if (c11 == 3) {
                        arrayListI = na.sf.i(parcel, i15, Point.CREATOR);
                    } else if (c11 == 4) {
                        strF7 = na.sf.f(parcel, i15);
                    } else if (c11 != 5) {
                        na.sf.r(parcel, i15);
                    } else {
                        arrayListI2 = na.sf.i(parcel, i15, yg.CREATOR);
                    }
                }
                na.sf.j(parcel, iS6);
                return new wg(strF6, rect, arrayListI, strF7, arrayListI2);
            case 6:
                int iS7 = na.sf.s(parcel);
                Rect rect2 = null;
                String strF8 = null;
                String strF9 = null;
                ArrayList arrayListI3 = null;
                ArrayList arrayListI4 = null;
                float fL4 = 0.0f;
                float fL5 = 0.0f;
                while (parcel.dataPosition() < iS7) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strF8 = na.sf.f(parcel, i16);
                            break;
                        case 2:
                            rect2 = (Rect) na.sf.e(parcel, i16, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListI3 = na.sf.i(parcel, i16, Point.CREATOR);
                            break;
                        case 4:
                            strF9 = na.sf.f(parcel, i16);
                            break;
                        case 5:
                            fL4 = na.sf.l(parcel, i16);
                            break;
                        case 6:
                            fL5 = na.sf.l(parcel, i16);
                            break;
                        case 7:
                            arrayListI4 = na.sf.i(parcel, i16, bh.CREATOR);
                            break;
                        default:
                            na.sf.r(parcel, i16);
                            break;
                    }
                }
                na.sf.j(parcel, iS7);
                return new xg(fL4, fL5, rect2, strF8, strF9, arrayListI3, arrayListI4);
            case 7:
                int iS8 = na.sf.s(parcel);
                float fL6 = 0.0f;
                float fL7 = 0.0f;
                Rect rect3 = null;
                String strF10 = null;
                String strF11 = null;
                ArrayList arrayListI5 = null;
                ArrayList arrayListI6 = null;
                while (parcel.dataPosition() < iS8) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strF10 = na.sf.f(parcel, i17);
                            break;
                        case 2:
                            rect3 = (Rect) na.sf.e(parcel, i17, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListI5 = na.sf.i(parcel, i17, Point.CREATOR);
                            break;
                        case 4:
                            strF11 = na.sf.f(parcel, i17);
                            break;
                        case 5:
                            arrayListI6 = na.sf.i(parcel, i17, xg.CREATOR);
                            break;
                        case 6:
                            fL6 = na.sf.l(parcel, i17);
                            break;
                        case 7:
                            fL7 = na.sf.l(parcel, i17);
                            break;
                        default:
                            na.sf.r(parcel, i17);
                            break;
                    }
                }
                na.sf.j(parcel, iS8);
                return new yg(fL6, fL7, rect3, strF10, strF11, arrayListI5, arrayListI6);
            case 8:
                int iS9 = na.sf.s(parcel);
                String strF12 = null;
                ArrayList arrayListI7 = null;
                while (parcel.dataPosition() < iS9) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 1) {
                        strF12 = na.sf.f(parcel, i18);
                    } else if (c12 != 2) {
                        na.sf.r(parcel, i18);
                    } else {
                        arrayListI7 = na.sf.i(parcel, i18, wg.CREATOR);
                    }
                }
                na.sf.j(parcel, iS9);
                return new zg(strF12, arrayListI7);
            case 9:
                int iS10 = na.sf.s(parcel);
                boolean zK3 = false;
                int iN8 = 0;
                boolean zK4 = false;
                String strF13 = null;
                String strF14 = null;
                String strF15 = null;
                String strF16 = null;
                while (parcel.dataPosition() < iS10) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strF13 = na.sf.f(parcel, i19);
                            break;
                        case 2:
                            strF14 = na.sf.f(parcel, i19);
                            break;
                        case 3:
                            strF15 = na.sf.f(parcel, i19);
                            break;
                        case 4:
                            zK3 = na.sf.k(parcel, i19);
                            break;
                        case 5:
                            iN8 = na.sf.n(parcel, i19);
                            break;
                        case 6:
                            strF16 = na.sf.f(parcel, i19);
                            break;
                        case 7:
                            zK4 = na.sf.k(parcel, i19);
                            break;
                        default:
                            na.sf.r(parcel, i19);
                            break;
                    }
                }
                na.sf.j(parcel, iS10);
                return new ah(strF13, strF14, strF15, zK3, iN8, strF16, zK4);
            default:
                int iS11 = na.sf.s(parcel);
                float fL8 = 0.0f;
                float fL9 = 0.0f;
                String strF17 = null;
                Rect rect4 = null;
                ArrayList arrayListI8 = null;
                while (parcel.dataPosition() < iS11) {
                    int i21 = parcel.readInt();
                    char c13 = (char) i21;
                    if (c13 == 1) {
                        strF17 = na.sf.f(parcel, i21);
                    } else if (c13 == 2) {
                        rect4 = (Rect) na.sf.e(parcel, i21, Rect.CREATOR);
                    } else if (c13 == 3) {
                        arrayListI8 = na.sf.i(parcel, i21, Point.CREATOR);
                    } else if (c13 == 4) {
                        fL8 = na.sf.l(parcel, i21);
                    } else if (c13 != 5) {
                        na.sf.r(parcel, i21);
                    } else {
                        fL9 = na.sf.l(parcel, i21);
                    }
                }
                na.sf.j(parcel, iS11);
                return new bh(strF17, rect4, arrayListI8, fL8, fL9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f34659a) {
            case 0:
                return new b2[i11];
            case 1:
                return new h8[i11];
            case 2:
                return new ha[i11];
            case 3:
                return new ac[i11];
            case 4:
                return new be[i11];
            case 5:
                return new wg[i11];
            case 6:
                return new xg[i11];
            case 7:
                return new yg[i11];
            case 8:
                return new zg[i11];
            case 9:
                return new ah[i11];
            default:
                return new bh[i11];
        }
    }
}
