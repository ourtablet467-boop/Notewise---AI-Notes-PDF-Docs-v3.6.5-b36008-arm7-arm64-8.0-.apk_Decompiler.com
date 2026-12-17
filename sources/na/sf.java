package na;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class sf {
    public static Bundle a(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iQ);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iQ);
        return bArrCreateByteArray;
    }

    public static byte[][] c(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        int i12 = parcel.readInt();
        byte[][] bArr = new byte[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iQ);
        return bArr;
    }

    public static int[] d(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iQ);
        return iArrCreateIntArray;
    }

    public static Parcelable e(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iQ);
        return parcelable;
    }

    public static String f(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iQ);
        return string;
    }

    public static ArrayList g(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iQ);
        return arrayListCreateStringArrayList;
    }

    public static Object[] h(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iQ);
        return objArrCreateTypedArray;
    }

    public static ArrayList i(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iQ);
        return arrayListCreateTypedArrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void j(Parcel parcel, int i11) {
        if (parcel.dataPosition() != i11) {
            throw new SafeParcelReader$ParseException(n2.q.h(i11, "Overread allowed size end=", new StringBuilder(String.valueOf(i11).length() + 26)), parcel);
        }
    }

    public static boolean k(Parcel parcel, int i11) {
        t(parcel, i11, 4);
        return parcel.readInt() != 0;
    }

    public static float l(Parcel parcel, int i11) {
        t(parcel, i11, 4);
        return parcel.readFloat();
    }

    public static IBinder m(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iQ == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iQ);
        return strongBinder;
    }

    public static int n(Parcel parcel, int i11) {
        t(parcel, i11, 4);
        return parcel.readInt();
    }

    public static long o(Parcel parcel, int i11) {
        t(parcel, i11, 8);
        return parcel.readLong();
    }

    public static Long p(Parcel parcel, int i11) {
        int iQ = q(parcel, i11);
        if (iQ == 0) {
            return null;
        }
        u(parcel, iQ, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int q(Parcel parcel, int i11) {
        return (i11 & (-65536)) != -65536 ? (char) (i11 >> 16) : parcel.readInt();
    }

    public static void r(Parcel parcel, int i11) {
        parcel.setDataPosition(parcel.dataPosition() + q(parcel, i11));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int s(Parcel parcel) {
        int i11 = parcel.readInt();
        int iQ = q(parcel, i11);
        char c8 = (char) i11;
        int iDataPosition = parcel.dataPosition();
        if (c8 != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i11))), parcel);
        }
        int i12 = iQ + iDataPosition;
        if (i12 >= iDataPosition && i12 <= parcel.dataSize()) {
            return i12;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i12).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i12);
        throw new SafeParcelReader$ParseException(sb2.toString(), parcel);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void t(Parcel parcel, int i11, int i12) {
        int iQ = q(parcel, i11);
        if (iQ == i12) {
            return;
        }
        String hexString = Integer.toHexString(iQ);
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + String.valueOf(i12).length() + 19 + String.valueOf(iQ).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(iQ);
        throw new SafeParcelReader$ParseException(df.f.m(sb2, " (0x", hexString, ")"), parcel);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void u(Parcel parcel, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        String hexString = Integer.toHexString(i11);
        int length = String.valueOf(i12).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i11).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i12);
        sb2.append(" got ");
        sb2.append(i11);
        throw new SafeParcelReader$ParseException(df.f.m(sb2, " (0x", hexString, ")"), parcel);
    }
}
