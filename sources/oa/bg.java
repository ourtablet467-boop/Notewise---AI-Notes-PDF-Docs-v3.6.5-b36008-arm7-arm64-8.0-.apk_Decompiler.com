package oa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends q9.a {
    public static final Parcelable.Creator<bg> CREATOR = new dg(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f31830f;

    public bg(int i11, int i12, int i13, int i14, long j11) {
        this.f31826b = i11;
        this.f31827c = i12;
        this.f31828d = i13;
        this.f31829e = i14;
        this.f31830f = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.l(parcel, 1, 4);
        parcel.writeInt(this.f31826b);
        na.tf.l(parcel, 2, 4);
        parcel.writeInt(this.f31827c);
        na.tf.l(parcel, 3, 4);
        parcel.writeInt(this.f31828d);
        na.tf.l(parcel, 4, 4);
        parcel.writeInt(this.f31829e);
        na.tf.l(parcel, 5, 8);
        parcel.writeLong(this.f31830f);
        na.tf.n(iM, parcel);
    }
}
