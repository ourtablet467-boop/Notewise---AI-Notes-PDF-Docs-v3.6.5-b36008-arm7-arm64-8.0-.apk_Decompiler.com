package bc;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends c1.b {
    public static final Parcelable.Creator<k> CREATOR = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2629e;

    public k(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2628d = parcel.readString();
        this.f2629e = parcel.readInt();
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f2628d);
        parcel.writeInt(this.f2629e);
    }
}
