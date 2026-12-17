package g5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Parcelable {
    public static final Parcelable.Creator<j0> CREATOR = new g.i(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20069d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f20067b);
        parcel.writeInt(this.f20068c);
        parcel.writeInt(this.f20069d ? 1 : 0);
    }
}
