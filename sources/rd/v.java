package rd;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.zzzx;
import com.huawei.hms.support.feature.result.CommonConstant;
import na.tf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends q9.a implements qd.o {
    public static final Parcelable.Creator<v> CREATOR = new b(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f38075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f38078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f38079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f38081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f38082j;

    public v(String str, String str2, String str3, String str4, String str5, String str6, boolean z5, String str7) {
        this.f38074b = str;
        this.f38075c = str2;
        this.f38079g = str3;
        this.f38080h = str4;
        this.f38076d = str5;
        this.f38077e = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f38078f = Uri.parse(str6);
        }
        this.f38081i = z5;
        this.f38082j = str7;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static v g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new v(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString(CommonConstant.KEY_DISPLAY_NAME), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e10) {
            throw new zzzx(e10);
        }
    }

    @Override // qd.o
    public final Uri a() {
        String str = this.f38077e;
        if (!TextUtils.isEmpty(str) && this.f38078f == null) {
            this.f38078f = Uri.parse(str);
        }
        return this.f38078f;
    }

    @Override // qd.o
    public final String c() {
        return this.f38080h;
    }

    @Override // qd.o
    public final String d() {
        return this.f38076d;
    }

    @Override // qd.o
    public final String e() {
        return this.f38075c;
    }

    @Override // qd.o
    public final String getEmail() {
        return this.f38079g;
    }

    @Override // qd.o
    public final String getUid() {
        return this.f38074b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f38074b);
            jSONObject.putOpt("providerId", this.f38075c);
            jSONObject.putOpt(CommonConstant.KEY_DISPLAY_NAME, this.f38076d);
            jSONObject.putOpt("photoUrl", this.f38077e);
            jSONObject.putOpt("email", this.f38079g);
            jSONObject.putOpt("phoneNumber", this.f38080h);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f38081i));
            jSONObject.putOpt("rawUserInfo", this.f38082j);
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new zzzx(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f38074b);
        tf.h(parcel, 2, this.f38075c);
        tf.h(parcel, 3, this.f38076d);
        tf.h(parcel, 4, this.f38077e);
        tf.h(parcel, 5, this.f38079g);
        tf.h(parcel, 6, this.f38080h);
        boolean z5 = this.f38081i;
        tf.l(parcel, 7, 4);
        parcel.writeInt(z5 ? 1 : 0);
        tf.h(parcel, 8, this.f38082j);
        tf.n(iM, parcel);
    }
}
