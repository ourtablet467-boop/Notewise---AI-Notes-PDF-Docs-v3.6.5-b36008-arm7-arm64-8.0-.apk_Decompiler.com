package va;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k3 extends q9.a {
    public static final Parcelable.Creator<k3> CREATOR = new s1.c1(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42678d;

    public k3(String str, long j11, int i11) {
        this.f42676b = str;
        this.f42677c = j11;
        this.f42678d = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f42676b);
        tf.l(parcel, 2, 8);
        parcel.writeLong(this.f42677c);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f42678d);
        tf.n(iM, parcel);
    }
}
