package tj;

import hj.b;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements sj.a {
    private final b _prefs;

    public a(b _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this._prefs = _prefs;
    }

    @Override // sj.a
    public void cleanInAppMessageClickedClickIds(Set<String> set) {
        Set<String> stringSet;
        if (set != null && !set.isEmpty() && (stringSet = this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", null)) != null && !stringSet.isEmpty()) {
            Set<String> setW = p.W(stringSet);
            setW.removeAll(set);
            this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", setW);
        }
    }

    @Override // sj.a
    public void cleanInAppMessageIds(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            Set<String> stringSet = this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_DISPLAYED_IAMS", null);
            Set<String> stringSet2 = this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IMPRESSIONED_IAMS", null);
            if (stringSet != null && !stringSet.isEmpty()) {
                Set<String> setW = p.W(stringSet);
                setW.removeAll(set);
                this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_DISPLAYED_IAMS", setW);
            }
            if (stringSet2 != null && !stringSet2.isEmpty()) {
                Set<String> setW2 = p.W(stringSet2);
                setW2.removeAll(set);
                this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IMPRESSIONED_IAMS", setW2);
            }
        }
    }

    @Override // sj.a
    public Set<String> getClickedMessagesId() {
        return this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", null);
    }

    @Override // sj.a
    public Set<String> getDismissedMessagesId() {
        return this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_DISPLAYED_IAMS", null);
    }

    @Override // sj.a
    public Set<String> getImpressionesMessagesId() {
        return this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IMPRESSIONED_IAMS", null);
    }

    @Override // sj.a
    public Long getLastTimeInAppDismissed() {
        return this._prefs.getLong(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IAM_LAST_DISMISSED_TIME", null);
    }

    @Override // sj.a
    public String getSavedIAMs() {
        return this._prefs.getString(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CACHED_IAMS", null);
    }

    @Override // sj.a
    public Set<String> getViewPageImpressionedIds() {
        return this._prefs.getStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", null);
    }

    @Override // sj.a
    public void setClickedMessagesId(Set<String> set) {
        this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", set);
    }

    @Override // sj.a
    public void setDismissedMessagesId(Set<String> set) {
        this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_DISPLAYED_IAMS", set);
    }

    @Override // sj.a
    public void setImpressionesMessagesId(Set<String> set) {
        this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IMPRESSIONED_IAMS", set);
    }

    @Override // sj.a
    public void setLastTimeInAppDismissed(Long l11) {
        this._prefs.saveLong(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_IAM_LAST_DISMISSED_TIME", l11);
    }

    @Override // sj.a
    public void setSavedIAMs(String str) {
        this._prefs.saveString(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_CACHED_IAMS", str);
    }

    @Override // sj.a
    public void setViewPageImpressionedIds(Set<String> set) {
        this._prefs.saveStringSet(com.onesignal.common.threading.b.BASE_THREAD_NAME, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", set);
    }
}
