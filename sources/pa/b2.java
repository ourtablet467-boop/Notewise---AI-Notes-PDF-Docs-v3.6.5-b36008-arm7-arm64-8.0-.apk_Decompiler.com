package pa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b2 extends q9.a {
    public static final Parcelable.Creator<b2> CREATOR = new c3(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f34637f;

    public b2(int i11, int i12, int i13, int i14, float f10) {
        this.f34633b = i11;
        this.f34634c = i12;
        this.f34635d = i13;
        this.f34636e = i14;
        this.f34637f = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.l(parcel, 2, 4);
        parcel.writeInt(this.f34633b);
        na.tf.l(parcel, 3, 4);
        parcel.writeInt(this.f34634c);
        na.tf.l(parcel, 4, 4);
        parcel.writeInt(this.f34635d);
        na.tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34636e);
        na.tf.l(parcel, 6, 4);
        parcel.writeFloat(this.f34637f);
        na.tf.n(iM, parcel);
    }
}
