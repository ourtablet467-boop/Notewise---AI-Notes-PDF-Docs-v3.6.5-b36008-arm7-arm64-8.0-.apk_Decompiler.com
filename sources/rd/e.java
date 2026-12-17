package rd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements q9.b {
    public static final Parcelable.Creator<e> CREATOR = new b(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38039c;

    public e(long j11, long j12) {
        this.f38038b = j11;
        this.f38039c = j12;
    }

    public static e a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new e(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 8);
        parcel.writeLong(this.f38038b);
        tf.l(parcel, 2, 8);
        parcel.writeLong(this.f38039c);
        tf.n(iM, parcel);
    }
}
