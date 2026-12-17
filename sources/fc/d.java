package fc;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends View.BaseSavedState {
    public static final Parcelable.Creator<d> CREATOR = new android.support.v4.media.a(28);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f19173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19175f;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeFloat(this.f19171b);
        parcel.writeFloat(this.f19172c);
        parcel.writeList(this.f19173d);
        parcel.writeFloat(this.f19174e);
        parcel.writeBooleanArray(new boolean[]{this.f19175f});
    }
}
