package s1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Parcelable {
    public static final Parcelable.Creator<y0> CREATOR = new n9.r(29);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f38818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f38819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f38820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f38823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f38824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f38825i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f38818b);
        parcel.writeStringList(this.f38819c);
        parcel.writeTypedArray(this.f38820d, i11);
        parcel.writeInt(this.f38821e);
        parcel.writeString(this.f38822f);
        parcel.writeStringList(this.f38823g);
        parcel.writeTypedList(this.f38824h);
        parcel.writeTypedList(this.f38825i);
    }
}
