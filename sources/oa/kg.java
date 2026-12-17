package oa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class kg extends q9.a {
    public static final Parcelable.Creator<kg> CREATOR = new dg(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32230f;

    public kg(boolean z5, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f32226b = z5;
        this.f32227c = z11;
        this.f32228d = z12;
        this.f32229e = z13;
        this.f32230f = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.l(parcel, 1, 4);
        parcel.writeInt(this.f32226b ? 1 : 0);
        na.tf.l(parcel, 2, 4);
        parcel.writeInt(this.f32227c ? 1 : 0);
        na.tf.l(parcel, 3, 4);
        parcel.writeInt(this.f32228d ? 1 : 0);
        na.tf.l(parcel, 4, 4);
        parcel.writeInt(this.f32229e ? 1 : 0);
        na.tf.l(parcel, 5, 4);
        parcel.writeInt(this.f32230f ? 1 : 0);
        na.tf.n(iM, parcel);
    }
}
