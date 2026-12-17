package rd;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends q9.a {
    public static final Parcelable.Creator<l> CREATOR = new b(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f38054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f38055c;

    public l(ArrayList arrayList, ArrayList arrayList2) {
        this.f38054b = arrayList == null ? new ArrayList() : arrayList;
        this.f38055c = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.k(parcel, 1, this.f38054b);
        tf.k(parcel, 2, this.f38055c);
        tf.n(iM, parcel);
    }
}
