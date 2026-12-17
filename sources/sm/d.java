package sm;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int i11 = source.readInt();
        int i12 = source.readInt();
        int i13 = source.readInt();
        long j11 = source.readLong();
        long j12 = source.readLong();
        String string = source.readString();
        if (string == null) {
            string = "";
        }
        String string2 = source.readString();
        return new e(i11, i12, i13, j11, j12, string, string2 == null ? "" : string2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new e[i11];
    }
}
