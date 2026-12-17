package ba;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q9.a {
    public static final Parcelable.Creator<b> CREATOR = new android.support.v4.media.a(13);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2566b;

    public b(boolean z5) {
        this.f2566b = z5;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof b) && this.f2566b == ((b) obj).f2566b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2566b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f2566b ? 1 : 0);
        tf.n(iM, parcel);
    }
}
