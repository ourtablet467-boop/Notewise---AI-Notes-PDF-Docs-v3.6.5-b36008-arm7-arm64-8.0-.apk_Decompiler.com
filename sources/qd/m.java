package qd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.n0;
import com.google.android.gms.internal.p000firebaseauthapi.zzzx;
import com.huawei.hms.support.feature.result.CommonConstant;
import na.tf;
import org.json.JSONException;
import org.json.JSONObject;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new n9.r(21);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f36724e;

    public m(String str, String str2, long j11, n0 n0Var) {
        e0.d(str);
        this.f36721b = str;
        this.f36722c = str2;
        this.f36723d = j11;
        e0.h(n0Var, "totpInfo cannot be null.");
        this.f36724e = n0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static m l(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
        }
        long jOptLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") == null) {
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        return new m(jSONObject.optString("uid"), jSONObject.optString(CommonConstant.KEY_DISPLAY_NAME), jOptLong, new n0());
    }

    @Override // qd.i
    public final String g() {
        return "totp";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // qd.i
    public final JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f36721b);
            jSONObject.putOpt(CommonConstant.KEY_DISPLAY_NAME, this.f36722c);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f36723d));
            jSONObject.putOpt("totpInfo", this.f36724e);
            return jSONObject;
        } catch (JSONException e10) {
            throw new zzzx(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36721b);
        tf.h(parcel, 2, this.f36722c);
        tf.l(parcel, 3, 8);
        parcel.writeLong(this.f36723d);
        tf.g(parcel, 4, this.f36724e, i11);
        tf.n(iM, parcel);
    }
}
