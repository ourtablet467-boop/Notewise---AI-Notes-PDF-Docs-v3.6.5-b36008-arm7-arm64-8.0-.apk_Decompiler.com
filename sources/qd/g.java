package qd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends ba.f {
    public static final Parcelable.Creator<g> CREATOR = new n9.r(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36708b;

    public g(String str) {
        e0.d(str);
        this.f36708b = str;
    }

    @Override // ba.f
    public final String g() {
        return "github.com";
    }

    @Override // ba.f
    public final ba.f h() {
        return new g(this.f36708b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36708b);
        tf.n(iM, parcel);
    }
}
