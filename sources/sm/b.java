package sm;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import rm.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int i11 = source.readInt();
        String string = source.readString();
        if (string == null) {
            string = "";
        }
        long j11 = source.readLong();
        long j12 = source.readLong();
        String string2 = source.readString();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = source.readString();
        if (string3 == null) {
            string3 = "";
        }
        Serializable serializable = source.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        return new c(i11, string, j11, j12, string2, string3, new g((HashMap) serializable), source.readInt(), source.readInt(), source.readInt() == 1);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new c[i11];
    }
}
