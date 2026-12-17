package p;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w2 extends c1.b {
    public static final Parcelable.Creator<w2> CREATOR = new bc.b(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34003e;

    public w2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f34002d = parcel.readInt();
        this.f34003e = parcel.readInt() != 0;
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f34002d);
        parcel.writeInt(this.f34003e ? 1 : 0);
    }
}
