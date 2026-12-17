package pa;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends q9.a {
    public static final Parcelable.Creator<xg> CREATOR = new c3(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f35237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f35240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f35241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f35242h;

    public xg(float f10, float f11, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f35236b = str;
        this.f35237c = rect;
        this.f35238d = arrayList;
        this.f35239e = str2;
        this.f35240f = f10;
        this.f35241g = f11;
        this.f35242h = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f35236b);
        na.tf.g(parcel, 2, this.f35237c, i11);
        na.tf.k(parcel, 3, this.f35238d);
        na.tf.h(parcel, 4, this.f35239e);
        na.tf.l(parcel, 5, 4);
        parcel.writeFloat(this.f35240f);
        na.tf.l(parcel, 6, 4);
        parcel.writeFloat(this.f35241g);
        na.tf.k(parcel, 7, this.f35242h);
        na.tf.n(iM, parcel);
    }
}
