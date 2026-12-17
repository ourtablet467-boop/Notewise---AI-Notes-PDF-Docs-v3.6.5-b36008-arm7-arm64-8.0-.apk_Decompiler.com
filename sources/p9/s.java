package p9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends q9.a {
    public static final Parcelable.Creator<s> CREATOR = new n9.r(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34574f;

    public s(int i11, int i12, long j11, String str, boolean z5) {
        this.f34570b = i11;
        this.f34571c = str;
        this.f34572d = j11;
        this.f34573e = i12;
        this.f34574f = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34570b);
        tf.h(parcel, 2, this.f34571c);
        tf.l(parcel, 3, 8);
        parcel.writeLong(this.f34572d);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f34573e);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34574f ? 1 : 0);
        tf.n(iM, parcel);
    }
}
