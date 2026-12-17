package pa;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class bh extends q9.a {
    public static final Parcelable.Creator<bh> CREATOR = new c3(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f34653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f34654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f34656f;

    public bh(String str, Rect rect, ArrayList arrayList, float f10, float f11) {
        this.f34652b = str;
        this.f34653c = rect;
        this.f34654d = arrayList;
        this.f34655e = f10;
        this.f34656f = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f34652b);
        na.tf.g(parcel, 2, this.f34653c, i11);
        na.tf.k(parcel, 3, this.f34654d);
        na.tf.l(parcel, 4, 4);
        parcel.writeFloat(this.f34655e);
        na.tf.l(parcel, 5, 4);
        parcel.writeFloat(this.f34656f);
        na.tf.n(iM, parcel);
    }
}
