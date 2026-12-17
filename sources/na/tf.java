package na;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf {
    public static void a(Parcel parcel, int i11, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeBundle(bundle);
        n(iM, parcel);
    }

    public static void b(Parcel parcel, int i11, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeByteArray(bArr);
        n(iM, parcel);
    }

    public static void c(Parcel parcel, int i11, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        n(iM, parcel);
    }

    public static void d(Parcel parcel, int i11, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeStrongBinder(iBinder);
        n(iM, parcel);
    }

    public static void e(Parcel parcel, int i11, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeIntArray(iArr);
        n(iM, parcel);
    }

    public static void f(Parcel parcel, int i11, Long l11) {
        if (l11 == null) {
            return;
        }
        l(parcel, i11, 8);
        parcel.writeLong(l11.longValue());
    }

    public static void g(Parcel parcel, int i11, Parcelable parcelable, int i12) {
        if (parcelable == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcelable.writeToParcel(parcel, i12);
        n(iM, parcel);
    }

    public static void h(Parcel parcel, int i11, String str) {
        if (str == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeString(str);
        n(iM, parcel);
    }

    public static void i(Parcel parcel, int i11, List list) {
        if (list == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeStringList(list);
        n(iM, parcel);
    }

    public static void j(Parcel parcel, int i11, Parcelable[] parcelableArr, int i12) {
        if (parcelableArr == null) {
            return;
        }
        int iM = m(i11, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i12);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        n(iM, parcel);
    }

    public static void k(Parcel parcel, int i11, List list) {
        if (list == null) {
            return;
        }
        int iM = m(i11, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            Parcelable parcelable = (Parcelable) list.get(i12);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        n(iM, parcel);
    }

    public static void l(Parcel parcel, int i11, int i12) {
        parcel.writeInt(i11 | (i12 << 16));
    }

    public static int m(int i11, Parcel parcel) {
        parcel.writeInt(i11 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void n(int i11, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i11 - 4);
        parcel.writeInt(iDataPosition - i11);
        parcel.setDataPosition(iDataPosition);
    }
}
