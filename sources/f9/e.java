package f9;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import g5.d1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d1 implements a {
    public static final Parcelable.Creator<e> CREATOR = new android.support.v4.media.a(26);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19145j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19148n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.f19141f);
        parcel.writeFloat(this.f19142g);
        parcel.writeInt(this.f19143h);
        parcel.writeFloat(this.f19144i);
        parcel.writeInt(this.f19145j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f19146l);
        parcel.writeInt(this.f19147m);
        parcel.writeByte(this.f19148n ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
