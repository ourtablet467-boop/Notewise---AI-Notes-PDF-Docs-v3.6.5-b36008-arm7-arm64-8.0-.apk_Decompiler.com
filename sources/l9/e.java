package l9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends q9.a {
    public static final Parcelable.Creator<e> CREATOR = new i(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f27258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f27259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f27260d;

    public e(Bundle bundle, ArrayList arrayList) {
        this.f27258b = bundle;
        this.f27259c = arrayList;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            d dVar = (d) obj;
            map.put(dVar.f27257c, dVar);
        }
        this.f27260d = map;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.a(parcel, 1, this.f27258b);
        tf.k(parcel, 2, this.f27259c);
        tf.n(iM, parcel);
    }
}
