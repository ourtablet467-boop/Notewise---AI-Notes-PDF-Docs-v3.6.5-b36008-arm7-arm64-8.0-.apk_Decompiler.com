package um;

import android.os.Parcel;
import android.os.Parcelable;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new c1(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f41390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f41391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41392g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "TouchPoint{action=" + this.f41387b + ", type=" + this.f41388c + ", x=" + this.f41389d + ", y=" + this.f41390e + ", pressure=" + this.f41391f + ", time=" + this.f41392g + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f41387b);
        parcel.writeInt(this.f41388c);
        parcel.writeFloat(this.f41389d);
        parcel.writeFloat(this.f41390e);
        parcel.writeFloat(this.f41391f);
        parcel.writeLong(this.f41392g);
    }
}
