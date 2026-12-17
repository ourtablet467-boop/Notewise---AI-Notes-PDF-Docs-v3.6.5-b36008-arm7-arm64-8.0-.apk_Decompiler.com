package na;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class uf {
    public static q9.b a(byte[] bArr, Parcelable.Creator creator) {
        p9.e0.g(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        q9.b bVar = (q9.b) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return bVar;
    }
}
