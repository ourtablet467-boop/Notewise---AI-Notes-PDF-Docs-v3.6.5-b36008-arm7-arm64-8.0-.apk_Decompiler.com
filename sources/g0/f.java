package g0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c1.b {
    public static final Parcelable.Creator<f> CREATOR = new bc.b(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray f19585d;

    public f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i11 = parcel.readInt();
        int[] iArr = new int[i11];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f19585d = new SparseArray(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.f19585d.append(iArr[i12], parcelableArray[i12]);
        }
    }

    @Override // c1.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        SparseArray sparseArray = this.f19585d;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i12 = 0; i12 < size; i12++) {
            iArr[i12] = this.f19585d.keyAt(i12);
            parcelableArr[i12] = (Parcelable) this.f19585d.valueAt(i12);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i11);
    }
}
