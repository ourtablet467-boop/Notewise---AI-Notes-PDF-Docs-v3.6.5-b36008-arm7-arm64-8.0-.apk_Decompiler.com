package oa;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class jg extends q9.a {
    public static final Parcelable.Creator<jg> CREATOR = new dg(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f32205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f32206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f32207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f32208e;

    public jg(ArrayList arrayList, float[] fArr, Bitmap bitmap, ArrayList arrayList2) {
        this.f32205b = arrayList;
        this.f32206c = fArr;
        this.f32207d = bitmap;
        this.f32208e = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.k(parcel, 1, this.f32205b);
        float[] fArr = this.f32206c;
        if (fArr != null) {
            int iM2 = na.tf.m(2, parcel);
            parcel.writeFloatArray(fArr);
            na.tf.n(iM2, parcel);
        }
        na.tf.g(parcel, 3, this.f32207d, i11);
        List list = this.f32208e;
        if (list != null) {
            int iM3 = na.tf.m(4, parcel);
            int size = list.size();
            parcel.writeInt(size);
            for (int i12 = 0; i12 < size; i12++) {
                parcel.writeFloat(((Float) list.get(i12)).floatValue());
            }
            na.tf.n(iM3, parcel);
        }
        na.tf.n(iM, parcel);
    }
}
