package rk;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private final Context context;
    private final JSONObject fcmPayload;

    public h(Context context, JSONObject fcmPayload) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fcmPayload, "fcmPayload");
        this.context = context;
        this.fcmPayload = fcmPayload;
    }

    public final boolean getShouldOpenApp() {
        return g.INSTANCE.getShouldOpenActivity(this.context) && getUri() == null;
    }

    public final Uri getUri() {
        g gVar = g.INSTANCE;
        if (gVar.getShouldOpenActivity(this.context) && !gVar.getSuppressLaunchURL(this.context)) {
            JSONObject jSONObject = new JSONObject(this.fcmPayload.optString(c.PAYLOAD_OS_ROOT_CUSTOM));
            if (jSONObject.has("u")) {
                String strOptString = jSONObject.optString("u");
                if (!Intrinsics.areEqual(strOptString, "")) {
                    Intrinsics.checkNotNull(strOptString);
                    int length = strOptString.length() - 1;
                    int i11 = 0;
                    boolean z5 = false;
                    while (i11 <= length) {
                        boolean z11 = Intrinsics.compare((int) strOptString.charAt(!z5 ? i11 : length), 32) <= 0;
                        if (z5) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i11++;
                        } else {
                            z5 = true;
                        }
                    }
                    return Uri.parse(strOptString.subSequence(i11, length + 1).toString());
                }
            }
            return null;
        }
        return null;
    }
}
