package va;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q9.a {
    public static final Parcelable.Creator<d> CREATOR = new s1.c1(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f42482d;

    public d(long j11, long j12, int i11) {
        this.f42480b = j11;
        this.f42481c = i11;
        this.f42482d = j12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 8);
        parcel.writeLong(this.f42480b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f42481c);
        tf.l(parcel, 3, 8);
        parcel.writeLong(this.f42482d);
        tf.n(iM, parcel);
    }
}
