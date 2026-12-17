package ol;

import java.util.Map;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    Object createSubscription(String str, String str2, String str3, h hVar, String str4, t40.c<? super o40.h> cVar);

    Object deleteSubscription(String str, String str2, String str3, t40.c<? super w> cVar);

    Object getIdentityFromSubscription(String str, String str2, t40.c<? super Map<String, String>> cVar);

    Object transferSubscription(String str, String str2, String str3, String str4, String str5, t40.c<? super w> cVar);

    Object updateSubscription(String str, String str2, h hVar, String str3, t40.c<? super pi.b> cVar);
}
