package p9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends q9.a {
    public static final Parcelable.Creator<p> CREATOR = new n9.r(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34555f;

    public p(int i11, boolean z5, boolean z11, int i12, int i13) {
        this.f34551b = i11;
        this.f34552c = z5;
        this.f34553d = z11;
        this.f34554e = i12;
        this.f34555f = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34551b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f34552c ? 1 : 0);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f34553d ? 1 : 0);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f34554e);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34555f);
        tf.n(iM, parcel);
    }
}
