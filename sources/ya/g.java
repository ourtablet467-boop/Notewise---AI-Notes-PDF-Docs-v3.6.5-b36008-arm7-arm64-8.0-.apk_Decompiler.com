package ya;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.x;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends q9.a {
    public static final Parcelable.Creator<g> CREATOR = new c1(27);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f46028c;

    public g(int i11, x xVar) {
        this.f46027b = i11;
        this.f46028c = xVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f46027b);
        tf.g(parcel, 2, this.f46028c, i11);
        tf.n(iM, parcel);
    }
}
