package pn;

import android.graphics.Bitmap;
import com.google.common.util.concurrent.j0;
import java.io.File;
import java.io.FileOutputStream;
import na.ud;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f35485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vo.i f35486b;

    public j(j0 j0Var, vo.i iVar) {
        this.f35485a = j0Var;
        this.f35486b = iVar;
    }

    public final void a(String str, Bitmap bitmap) {
        ud.a();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f35486b.t(), str));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable unused) {
        }
    }
}
