package p9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends q9.a {
    public static final Parcelable.Creator<l0> CREATOR = new n9.r(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f34521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n9.d[] f34522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f34524e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.a(parcel, 1, this.f34521b);
        tf.j(parcel, 2, this.f34522c, i11);
        int i12 = this.f34523d;
        tf.l(parcel, 3, 4);
        parcel.writeInt(i12);
        tf.g(parcel, 4, this.f34524e, i11);
        tf.n(iM, parcel);
    }
}
