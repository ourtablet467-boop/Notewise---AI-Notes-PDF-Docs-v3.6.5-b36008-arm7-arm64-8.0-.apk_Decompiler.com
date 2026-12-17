package n9;

import android.os.Parcel;
import android.os.Parcelable;
import na.gc;
import na.hc;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends q9.a {
    public static final Parcelable.Creator<q> CREATOR = new r(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f29981f;

    public q(int i11, int i12, long j11, String str, boolean z5) {
        this.f29977b = z5;
        this.f29978c = str;
        this.f29979d = hc.a(i11) - 1;
        this.f29980e = gc.a(i12) - 1;
        this.f29981f = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f29977b ? 1 : 0);
        tf.h(parcel, 2, this.f29978c);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f29979d);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f29980e);
        tf.l(parcel, 5, 8);
        parcel.writeLong(this.f29981f);
        tf.n(iM, parcel);
    }
}
