package g;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new i(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IntentSender f19560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f19561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19563e;

    public j(IntentSender intentSender, Intent intent, int i11, int i12) {
        Intrinsics.checkNotNullParameter(intentSender, "intentSender");
        this.f19560b = intentSender;
        this.f19561c = intent;
        this.f19562d = i11;
        this.f19563e = i12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f19560b, i11);
        dest.writeParcelable(this.f19561c, i11);
        dest.writeInt(this.f19562d);
        dest.writeInt(this.f19563e);
    }
}
