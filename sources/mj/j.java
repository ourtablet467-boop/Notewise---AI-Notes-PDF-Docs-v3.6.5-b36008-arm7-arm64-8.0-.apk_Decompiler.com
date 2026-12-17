package mj;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface j {
    /* JADX INFO: renamed from: addClickListener */
    void mo42addClickListener(c cVar);

    /* JADX INFO: renamed from: addLifecycleListener */
    void mo43addLifecycleListener(g gVar);

    /* JADX INFO: renamed from: addTrigger */
    void mo44addTrigger(String str, String str2);

    /* JADX INFO: renamed from: addTriggers */
    void mo45addTriggers(Map<String, String> map);

    /* JADX INFO: renamed from: clearTriggers */
    void mo46clearTriggers();

    boolean getPaused();

    /* JADX INFO: renamed from: removeClickListener */
    void mo47removeClickListener(c cVar);

    /* JADX INFO: renamed from: removeLifecycleListener */
    void mo48removeLifecycleListener(g gVar);

    /* JADX INFO: renamed from: removeTrigger */
    void mo49removeTrigger(String str);

    /* JADX INFO: renamed from: removeTriggers */
    void mo50removeTriggers(Collection<String> collection);

    void setPaused(boolean z5);
}
