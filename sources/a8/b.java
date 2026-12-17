package a8;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;
import m7.i;
import o7.y;
import s7.r;
import s7.s;
import s7.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c, s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f196b;

    @Override // s7.s
    public r A(x xVar) {
        return new s7.b(this.f196b, xVar.b(Uri.class, InputStream.class));
    }

    @Override // a8.c
    public y b(y yVar, i iVar) {
        if (yVar == null) {
            return null;
        }
        return new v7.c(this.f196b, yVar);
    }
}
