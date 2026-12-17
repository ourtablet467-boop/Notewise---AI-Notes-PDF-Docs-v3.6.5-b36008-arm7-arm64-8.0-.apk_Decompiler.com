package gk;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface n {
    /* JADX INFO: renamed from: addClickListener */
    void mo51addClickListener(h hVar);

    /* JADX INFO: renamed from: addForegroundLifecycleListener */
    void mo52addForegroundLifecycleListener(j jVar);

    /* JADX INFO: renamed from: addPermissionObserver */
    void mo53addPermissionObserver(o oVar);

    /* JADX INFO: renamed from: clearAllNotifications */
    void mo54clearAllNotifications();

    /* JADX INFO: renamed from: getCanRequestPermission */
    boolean mo55getCanRequestPermission();

    /* JADX INFO: renamed from: getPermission */
    boolean mo56getPermission();

    /* JADX INFO: renamed from: removeClickListener */
    void mo57removeClickListener(h hVar);

    /* JADX INFO: renamed from: removeForegroundLifecycleListener */
    void mo58removeForegroundLifecycleListener(j jVar);

    /* JADX INFO: renamed from: removeGroupedNotifications */
    void mo59removeGroupedNotifications(String str);

    /* JADX INFO: renamed from: removeNotification */
    void mo60removeNotification(int i11);

    /* JADX INFO: renamed from: removePermissionObserver */
    void mo61removePermissionObserver(o oVar);

    Object requestPermission(boolean z5, t40.c<? super Boolean> cVar);
}
