package na;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ci extends q9.a {
    public static final Parcelable.Creator<ci> CREATOR = new bi(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30096b;

    public ci(ArrayList arrayList) {
        this.f30096b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.k(parcel, 1, this.f30096b);
        tf.n(iM, parcel);
    }
}
