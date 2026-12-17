package sk;

import java.util.List;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    Object clearOldestOverLimitFallback(int i11, int i12, t40.c<? super w> cVar);

    Object createNotification(String str, String str2, String str3, boolean z5, boolean z11, int i11, String str4, String str5, long j11, String str6, t40.c<? super w> cVar);

    Object createSummaryNotification(int i11, String str, t40.c<? super w> cVar);

    Object deleteExpiredNotifications(t40.c<? super w> cVar);

    Object doesNotificationExist(String str, t40.c<? super Boolean> cVar);

    Object getAndroidIdForGroup(String str, boolean z5, t40.c<? super Integer> cVar);

    Object getAndroidIdFromCollapseKey(String str, t40.c<? super Integer> cVar);

    Object getGroupId(int i11, t40.c<? super String> cVar);

    Object listNotificationsForGroup(String str, t40.c<? super List<c>> cVar);

    Object listNotificationsForOutstanding(List<Integer> list, t40.c<? super List<c>> cVar);

    Object markAsConsumed(int i11, boolean z5, String str, boolean z11, t40.c<? super w> cVar);

    Object markAsDismissed(int i11, t40.c<? super Boolean> cVar);

    Object markAsDismissedForGroup(String str, t40.c<? super w> cVar);

    Object markAsDismissedForOutstanding(t40.c<? super w> cVar);
}
