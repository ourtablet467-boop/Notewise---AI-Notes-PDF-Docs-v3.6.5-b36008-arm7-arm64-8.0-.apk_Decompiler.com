package t6;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends View.BaseSavedState {
    public static final Parcelable.Creator<e> CREATOR = new c1(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f39973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f39974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f39975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39977h;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f39971b);
        parcel.writeFloat(this.f39973d);
        parcel.writeInt(this.f39974e ? 1 : 0);
        parcel.writeString(this.f39975f);
        parcel.writeInt(this.f39976g);
        parcel.writeInt(this.f39977h);
    }
}
