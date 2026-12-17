package oj;

import c3.lLkm.QMGcFKCmWznq;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p40.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a INSTANCE = new a();
    private static final List<String> PREFERRED_VARIANT_ORDER = m.g("android", "app", "all");

    private a() {
    }

    public final String variantIdForMessage(com.onesignal.inAppMessages.internal.a message, dj.a aVar) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(aVar, QMGcFKCmWznq.FLtRBQAHfUuDhVz);
        String language = aVar.getLanguage();
        for (String str : PREFERRED_VARIANT_ORDER) {
            if (message.getVariants().containsKey(str)) {
                Map<String, String> map = message.getVariants().get(str);
                Intrinsics.checkNotNull(map);
                Map<String, String> map2 = map;
                if (!map2.containsKey(language)) {
                    language = PolicyNetworkService.ProfileConstants.DEFAULT;
                }
                return map2.get(language);
            }
        }
        return null;
    }
}
