package x6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f45088d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f45091c;

    public a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f45090b = str;
        } else {
            this.f45090b = str.concat(AgentHeaderCreator.AGENT_DIVIDER);
        }
        this.f45091c = map;
        if (callback instanceof View) {
            this.f45089a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f45089a = null;
        }
    }
}
