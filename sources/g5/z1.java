package g5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements Parcelable {
    public static final Parcelable.Creator<z1> CREATOR = new g.i(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f20269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f20271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f20272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20274j;
    public boolean k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f20266b);
        parcel.writeInt(this.f20267c);
        parcel.writeInt(this.f20268d);
        if (this.f20268d > 0) {
            parcel.writeIntArray(this.f20269e);
        }
        parcel.writeInt(this.f20270f);
        if (this.f20270f > 0) {
            parcel.writeIntArray(this.f20271g);
        }
        parcel.writeInt(this.f20273i ? 1 : 0);
        parcel.writeInt(this.f20274j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeList(this.f20272h);
    }
}
