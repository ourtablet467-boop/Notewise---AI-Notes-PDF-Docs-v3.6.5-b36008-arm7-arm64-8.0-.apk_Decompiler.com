package l9;

import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends q9.a {
    public static final Parcelable.Creator<f> CREATOR = new i(26);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27263d;

    public f(String str, boolean z5, byte[] bArr) {
        this.f27261b = bArr;
        this.f27262c = z5;
        this.f27263d = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.b(parcel, 1, this.f27261b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f27262c ? 1 : 0);
        tf.h(parcel, 3, this.f27263d);
        tf.n(iM, parcel);
    }
}
