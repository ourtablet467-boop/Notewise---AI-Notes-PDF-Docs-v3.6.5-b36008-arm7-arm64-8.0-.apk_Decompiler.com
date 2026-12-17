package va;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p3 extends q9.a {
    public static final Parcelable.Creator<p3> CREATOR = new s1.c1(17);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f42787b;

    public p3(ArrayList arrayList) {
        this.f42787b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.k(parcel, 1, this.f42787b);
        tf.n(iM, parcel);
    }
}
