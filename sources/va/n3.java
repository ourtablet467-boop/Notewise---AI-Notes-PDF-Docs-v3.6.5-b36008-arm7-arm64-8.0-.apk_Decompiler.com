package va;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n3 extends q9.a {
    public static final Parcelable.Creator<n3> CREATOR = new s1.c1(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f42743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f42745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f42747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42748h;

    public n3(long j11, byte[] bArr, String str, Bundle bundle, int i11, long j12, String str2) {
        this.f42742b = j11;
        this.f42743c = bArr;
        this.f42744d = str;
        this.f42745e = bundle;
        this.f42746f = i11;
        this.f42747g = j12;
        this.f42748h = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 8);
        parcel.writeLong(this.f42742b);
        tf.b(parcel, 2, this.f42743c);
        tf.h(parcel, 3, this.f42744d);
        tf.a(parcel, 4, this.f42745e);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f42746f);
        tf.l(parcel, 6, 8);
        parcel.writeLong(this.f42747g);
        tf.h(parcel, 7, this.f42748h);
        tf.n(iM, parcel);
    }
}
