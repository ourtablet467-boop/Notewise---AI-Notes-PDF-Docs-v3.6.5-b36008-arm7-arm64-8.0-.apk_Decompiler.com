package gs;

import android.opengl.GLES20;
import na.id;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20742a;

    public final void a() {
        int i11 = this.f20742a;
        if (i11 != 0) {
            int[] iArr = {i11};
            if (id.f30200a == 1) {
                GLES20.glDeleteTextures(1, iArr, 0);
            } else {
                GLES20.glDeleteTextures(1, iArr, 0);
            }
            this.f20742a = 0;
        }
    }
}
