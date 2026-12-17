package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends q9.a {
    public static final Parcelable.Creator<q> CREATOR = new n9.r(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f34567c;

    public q(int i11, List list) {
        this.f34566b = i11;
        this.f34567c = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34566b);
        tf.k(parcel, 2, this.f34567c);
        tf.n(iM, parcel);
    }
}
