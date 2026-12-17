package zb;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import oa.md;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f47847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f47848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ md f47849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f47850d;

    public c(d dVar, Context context, TextPaint textPaint, md mdVar) {
        this.f47850d = dVar;
        this.f47847a = context;
        this.f47848b = textPaint;
        this.f47849c = mdVar;
    }

    @Override // oa.md
    public final void a(int i11) {
        this.f47849c.a(i11);
    }

    @Override // oa.md
    public final void b(Typeface typeface, boolean z5) {
        this.f47850d.f(this.f47847a, this.f47848b, typeface);
        this.f47849c.b(typeface, z5);
    }
}
