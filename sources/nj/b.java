package nj;

import com.onesignal.inAppMessages.internal.d;
import java.util.List;
import kotlin.jvm.functions.Function0;
import o40.w;
import t40.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    Object getIAMData(String str, String str2, String str3, c<? super a> cVar);

    Object getIAMPreviewData(String str, String str2, c<? super d> cVar);

    Object listInAppMessages(String str, String str2, pi.b bVar, Function0 function0, c<? super List<com.onesignal.inAppMessages.internal.a>> cVar);

    Object listInAppMessagesIv(String str, String str2, String str3, String str4, pi.b bVar, Function0 function0, String str5, c<? super List<com.onesignal.inAppMessages.internal.a>> cVar);

    Object sendIAMClick(String str, String str2, String str3, String str4, String str5, boolean z5, c<? super w> cVar);

    Object sendIAMImpression(String str, String str2, String str3, String str4, c<? super w> cVar);

    Object sendIAMPageImpression(String str, String str2, String str3, String str4, String str5, c<? super w> cVar);
}
