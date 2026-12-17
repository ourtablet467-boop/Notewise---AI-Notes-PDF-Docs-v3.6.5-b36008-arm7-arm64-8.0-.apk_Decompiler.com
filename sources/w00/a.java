package w00;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import g8.c;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends f8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u00.b f43734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f43735f;

    public a(b bVar, u00.b bVar2) {
        this.f43735f = bVar;
        this.f43734e = bVar2;
    }

    @Override // f8.b, f8.f
    public final void g(Drawable drawable) {
        HashMap map = this.f43735f.f43737e;
        u00.b bVar = this.f43734e;
        if (map.remove(bVar) == null || drawable == null || bVar.getCallback() == null) {
            return;
        }
        if (drawable.getBounds().isEmpty()) {
            drawable.setBounds(new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
        }
        bVar.d(drawable);
    }

    @Override // f8.f
    public final void h(Object obj, c cVar) {
        Drawable drawable = (Drawable) obj;
        HashMap map = this.f43735f.f43737e;
        u00.b bVar = this.f43734e;
        if (map.remove(bVar) == null || bVar.getCallback() == null) {
            return;
        }
        if (drawable.getBounds().isEmpty()) {
            drawable.setBounds(new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
        }
        bVar.d(drawable);
    }

    @Override // f8.b, f8.f
    public final void i(Drawable drawable) {
        if (drawable != null) {
            u00.b bVar = this.f43734e;
            if (bVar.getCallback() != null) {
                if (drawable.getBounds().isEmpty()) {
                    drawable.setBounds(new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
                }
                bVar.d(drawable);
            }
        }
    }

    @Override // f8.f
    public final void k(Drawable drawable) {
        Drawable drawable2;
        u00.b bVar = this.f43734e;
        if (bVar.getCallback() == null || (drawable2 = bVar.f40625e) == null) {
            return;
        }
        drawable2.setCallback(null);
        bVar.f40625e = null;
        bVar.setBounds(0, 0, 0, 0);
    }
}
