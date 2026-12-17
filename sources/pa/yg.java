package pa;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class yg extends q9.a {
    public static final Parcelable.Creator<yg> CREATOR = new c3(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f35270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f35273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f35274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f35275h;

    public yg(float f10, float f11, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f35269b = str;
        this.f35270c = rect;
        this.f35271d = arrayList;
        this.f35272e = str2;
        this.f35273f = arrayList2;
        this.f35274g = f10;
        this.f35275h = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f35269b);
        na.tf.g(parcel, 2, this.f35270c, i11);
        na.tf.k(parcel, 3, this.f35271d);
        na.tf.h(parcel, 4, this.f35272e);
        na.tf.k(parcel, 5, this.f35273f);
        na.tf.l(parcel, 6, 4);
        parcel.writeFloat(this.f35274g);
        na.tf.l(parcel, 7, 4);
        parcel.writeFloat(this.f35275h);
        na.tf.n(iM, parcel);
    }
}
