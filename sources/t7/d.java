package t7;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import m7.i;
import s7.q;
import s7.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f40116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f40117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f40118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f40119d;

    public d(Context context, r rVar, r rVar2, Class cls) {
        this.f40116a = context.getApplicationContext();
        this.f40117b = rVar;
        this.f40118c = rVar2;
        this.f40119d = cls;
    }

    @Override // s7.r
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && e.b.c((Uri) obj);
    }

    @Override // s7.r
    public final q b(Object obj, int i11, int i12, i iVar) {
        Uri uri = (Uri) obj;
        return new q(new h8.d(uri), new c(this.f40116a, this.f40117b, this.f40118c, uri, i11, i12, iVar, this.f40119d));
    }
}
