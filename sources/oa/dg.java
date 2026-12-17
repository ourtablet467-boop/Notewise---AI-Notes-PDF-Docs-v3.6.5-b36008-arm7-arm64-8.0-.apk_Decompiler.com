package oa;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class dg implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31871a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f31871a) {
            case 0:
                int iS = na.sf.s(parcel);
                long jO = 0;
                int iN = 0;
                int iN2 = 0;
                int iN3 = 0;
                int iN4 = 0;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iN = na.sf.n(parcel, i11);
                    } else if (c8 == 2) {
                        iN2 = na.sf.n(parcel, i11);
                    } else if (c8 == 3) {
                        iN3 = na.sf.n(parcel, i11);
                    } else if (c8 == 4) {
                        iN4 = na.sf.n(parcel, i11);
                    } else if (c8 != 5) {
                        na.sf.r(parcel, i11);
                    } else {
                        jO = na.sf.o(parcel, i11);
                    }
                }
                na.sf.j(parcel, iS);
                return new bg(iN, iN2, iN3, iN4, jO);
            case 1:
                int iS2 = na.sf.s(parcel);
                int iN5 = 0;
                int iN6 = 0;
                int iN7 = 0;
                int iN8 = 0;
                int iN9 = 0;
                float[] fArrCreateFloatArray = null;
                Bitmap bitmap = null;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            int iQ = na.sf.q(parcel, i12);
                            int iDataPosition = parcel.dataPosition();
                            if (iQ == 0) {
                                fArrCreateFloatArray = null;
                            } else {
                                fArrCreateFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(iDataPosition + iQ);
                            }
                            break;
                        case 2:
                            bitmap = (Bitmap) na.sf.e(parcel, i12, Bitmap.CREATOR);
                            break;
                        case 3:
                            iN5 = na.sf.n(parcel, i12);
                            break;
                        case 4:
                            iN6 = na.sf.n(parcel, i12);
                            break;
                        case 5:
                            iN7 = na.sf.n(parcel, i12);
                            break;
                        case 6:
                            iN8 = na.sf.n(parcel, i12);
                            break;
                        case 7:
                            iN9 = na.sf.n(parcel, i12);
                            break;
                        default:
                            na.sf.r(parcel, i12);
                            break;
                    }
                }
                na.sf.j(parcel, iS2);
                return new ig(fArrCreateFloatArray, bitmap, iN5, iN6, iN7, iN8, iN9);
            case 2:
                int iS3 = na.sf.s(parcel);
                ArrayList arrayListI = null;
                float[] fArr = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList = null;
                while (parcel.dataPosition() < iS3) {
                    int i13 = parcel.readInt();
                    char c11 = (char) i13;
                    if (c11 == 1) {
                        arrayListI = na.sf.i(parcel, i13, ig.CREATOR);
                    } else if (c11 == 2) {
                        int iQ2 = na.sf.q(parcel, i13);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iQ2 == 0) {
                            fArr = null;
                        } else {
                            float[] fArrCreateFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(iDataPosition2 + iQ2);
                            fArr = fArrCreateFloatArray2;
                        }
                    } else if (c11 == 3) {
                        bitmap2 = (Bitmap) na.sf.e(parcel, i13, Bitmap.CREATOR);
                    } else if (c11 != 4) {
                        na.sf.r(parcel, i13);
                    } else {
                        int iQ3 = na.sf.q(parcel, i13);
                        int iDataPosition3 = parcel.dataPosition();
                        if (iQ3 == 0) {
                            arrayList = null;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            int i14 = parcel.readInt();
                            for (int i15 = 0; i15 < i14; i15++) {
                                arrayList2.add(Float.valueOf(parcel.readFloat()));
                            }
                            parcel.setDataPosition(iDataPosition3 + iQ3);
                            arrayList = arrayList2;
                        }
                    }
                }
                na.sf.j(parcel, iS3);
                return new jg(arrayListI, fArr, bitmap2, arrayList);
            default:
                int iS4 = na.sf.s(parcel);
                boolean zK = false;
                boolean zK2 = false;
                boolean zK3 = false;
                boolean zK4 = false;
                boolean zK5 = false;
                while (parcel.dataPosition() < iS4) {
                    int i16 = parcel.readInt();
                    char c12 = (char) i16;
                    if (c12 == 1) {
                        zK = na.sf.k(parcel, i16);
                    } else if (c12 == 2) {
                        zK2 = na.sf.k(parcel, i16);
                    } else if (c12 == 3) {
                        zK3 = na.sf.k(parcel, i16);
                    } else if (c12 == 4) {
                        zK4 = na.sf.k(parcel, i16);
                    } else if (c12 != 5) {
                        na.sf.r(parcel, i16);
                    } else {
                        zK5 = na.sf.k(parcel, i16);
                    }
                }
                na.sf.j(parcel, iS4);
                return new kg(zK, zK2, zK3, zK4, zK5);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f31871a) {
            case 0:
                return new bg[i11];
            case 1:
                return new ig[i11];
            case 2:
                return new jg[i11];
            default:
                return new kg[i11];
        }
    }
}
