package p9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends q9.a {
    public static final Parcelable.Creator<n> CREATOR = new n9.r(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34539j;

    public n(int i11, int i12, int i13, long j11, long j12, String str, String str2, int i14, int i15) {
        this.f34531b = i11;
        this.f34532c = i12;
        this.f34533d = i13;
        this.f34534e = j11;
        this.f34535f = j12;
        this.f34536g = str;
        this.f34537h = str2;
        this.f34538i = i14;
        this.f34539j = i15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34531b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f34532c);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f34533d);
        tf.l(parcel, 4, 8);
        parcel.writeLong(this.f34534e);
        tf.l(parcel, 5, 8);
        parcel.writeLong(this.f34535f);
        tf.h(parcel, 6, this.f34536g);
        tf.h(parcel, 7, this.f34537h);
        tf.l(parcel, 8, 4);
        parcel.writeInt(this.f34538i);
        tf.l(parcel, 9, 4);
        parcel.writeInt(this.f34539j);
        tf.n(iM, parcel);
    }
}
