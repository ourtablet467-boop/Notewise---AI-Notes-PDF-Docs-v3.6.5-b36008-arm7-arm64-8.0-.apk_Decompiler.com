package qd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.zzzx;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.revenuecat.purchases.common.networking.Xf.jYGed;
import na.tf;
import org.json.JSONException;
import org.json.JSONObject;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new n9.r(19);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36719e;

    public k(String str, String str2, String str3, long j11) {
        e0.d(str);
        this.f36716b = str;
        this.f36717c = str2;
        this.f36718d = j11;
        e0.d(str3);
        this.f36719e = str3;
    }

    public static k l(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
        }
        return new k(jSONObject.optString("uid"), jSONObject.optString(CommonConstant.KEY_DISPLAY_NAME), jSONObject.optString("phoneNumber"), jSONObject.optLong("enrollmentTimestamp"));
    }

    @Override // qd.i
    public final String g() {
        return "phone";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36716b);
        tf.h(parcel, 2, this.f36717c);
        tf.l(parcel, 3, 8);
        parcel.writeLong(this.f36718d);
        tf.h(parcel, 4, this.f36719e);
        tf.n(iM, parcel);
    }

    @Override // qd.i
    public final JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(jYGed.lDibnGaUAuUc, "phone");
            jSONObject.putOpt("uid", this.f36716b);
            jSONObject.putOpt(CommonConstant.KEY_DISPLAY_NAME, this.f36717c);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f36718d));
            jSONObject.putOpt("phoneNumber", this.f36719e);
            return jSONObject;
        } catch (JSONException e10) {
            throw new zzzx(e10);
        }
    }
}
