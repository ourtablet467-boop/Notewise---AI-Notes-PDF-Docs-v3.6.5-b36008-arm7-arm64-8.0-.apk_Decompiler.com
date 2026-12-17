package lk;

import android.content.ComponentName;
import android.content.Context;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.ShortcutBadgeException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void executeBadge(Context context, ComponentName componentName, int i11) throws ShortcutBadgeException;

    List<String> getSupportLaunchers();
}
