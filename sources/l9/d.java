package l9;

import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import java.util.Arrays;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q9.a {
    public static final Parcelable.Creator<d> CREATOR = new i(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27257c;

    public d(byte[] bArr, String str) {
        this.f27256b = bArr;
        this.f27257c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Arrays.equals(this.f27256b, ((d) obj).f27256b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f27256b))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.b(parcel, 1, this.f27256b);
        tf.h(parcel, 2, this.f27257c);
        tf.n(iM, parcel);
    }
}
