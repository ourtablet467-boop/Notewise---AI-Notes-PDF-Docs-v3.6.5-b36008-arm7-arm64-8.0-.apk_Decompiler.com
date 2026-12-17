package ba;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends q9.a {
    public static final Parcelable.Creator<j> CREATOR = new android.support.v4.media.a(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f2591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f2592d;

    public j(int i11, short s4, short s9) {
        this.f2590b = i11;
        this.f2591c = s4;
        this.f2592d = s9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f2590b == jVar.f2590b && this.f2591c == jVar.f2591c && this.f2592d == jVar.f2592d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2590b), Short.valueOf(this.f2591c), Short.valueOf(this.f2592d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f2590b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f2591c);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f2592d);
        tf.n(iM, parcel);
    }
}
