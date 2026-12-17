package pa;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class wg extends q9.a {
    public static final Parcelable.Creator<wg> CREATOR = new c3(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f35073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f35076f;

    public wg(String str, Rect rect, ArrayList arrayList, String str2, ArrayList arrayList2) {
        this.f35072b = str;
        this.f35073c = rect;
        this.f35074d = arrayList;
        this.f35075e = str2;
        this.f35076f = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f35072b);
        na.tf.g(parcel, 2, this.f35073c, i11);
        na.tf.k(parcel, 3, this.f35074d);
        na.tf.h(parcel, 4, this.f35075e);
        na.tf.k(parcel, 5, this.f35076f);
        na.tf.n(iM, parcel);
    }
}
