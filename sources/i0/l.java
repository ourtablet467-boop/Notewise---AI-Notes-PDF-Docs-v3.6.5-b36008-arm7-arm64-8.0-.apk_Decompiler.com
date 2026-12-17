package i0;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f22692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f22693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f22697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PendingIntent f22698g;

    public l(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat iconCompatA = i11 == 0 ? null : IconCompat.a(i11);
        Bundle bundle = new Bundle();
        this.f22695d = true;
        this.f22693b = iconCompatA;
        if (iconCompatA != null && iconCompatA.c() == 2) {
            this.f22696e = iconCompatA.b();
        }
        this.f22697f = r.b(charSequence);
        this.f22698g = pendingIntent;
        this.f22692a = bundle;
        this.f22694c = true;
        this.f22695d = true;
    }
}
