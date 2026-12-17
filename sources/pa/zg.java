package pa;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class zg extends q9.a {
    public static final Parcelable.Creator<zg> CREATOR = new c3(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f35288c;

    public zg(String str, ArrayList arrayList) {
        this.f35287b = str;
        this.f35288c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f35287b);
        na.tf.k(parcel, 2, this.f35288c);
        na.tf.n(iM, parcel);
    }
}
