package ba;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.revenuecat.purchases.common.networking.Xf.jYGed;
import ia.v;
import java.util.Arrays;
import na.tf;
import org.json.JSONException;
import org.json.JSONObject;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends q9.a {
    public static final Parcelable.Creator<l> CREATOR = new android.support.v4.media.a(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f2596c;

    public l(boolean z5, v vVar) {
        this.f2595b = z5;
        this.f2596c = vVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f2595b == lVar.f2595b && e0.k(this.f2596c, lVar.f2596c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2595b), this.f2596c});
    }

    public final String toString() {
        return df.f.l("AuthenticationExtensionsPrfOutputs{", g().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f2595b ? 1 : 0);
        v vVar = this.f2596c;
        tf.b(parcel, 2, vVar == null ? null : vVar.h());
        tf.n(iM, parcel);
    }

    public final JSONObject g() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f2595b) {
                jSONObject.put("enabled", true);
            }
            v vVar = this.f2596c;
            byte[] bArrH = vVar == null ? null : vVar.h();
            if (bArrH != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(bArrH, 32), 11));
                if (bArrH.length == 64) {
                    jSONObject2.put(jYGed.kndjpExzSGDHfrG, Base64.encodeToString(Arrays.copyOfRange(bArrH, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e10);
        }
    }
}
