package k9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q9.a {
    public static final Parcelable.Creator<a> CREATOR = new g.i(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f26162d;

    public a(int i11, int i12, Bundle bundle) {
        this.f26160b = i11;
        this.f26161c = i12;
        this.f26162d = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f26160b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f26161c);
        tf.a(parcel, 3, this.f26162d);
        tf.n(iM, parcel);
    }
}
