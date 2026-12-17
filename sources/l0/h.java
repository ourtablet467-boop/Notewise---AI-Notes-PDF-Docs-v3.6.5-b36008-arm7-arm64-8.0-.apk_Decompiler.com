package l0;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f26876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f26877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26878c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f26876a = colorStateList;
        this.f26877b = configuration;
        this.f26878c = theme == null ? 0 : theme.hashCode();
    }
}
