package pn;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Size;
import com.google.common.util.concurrent.j0;
import java.io.File;
import na.ud;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f35487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vo.i f35488b;

    public k(j0 j0Var, vo.i iVar) {
        this.f35487a = j0Var;
        this.f35488b = iVar;
    }

    public final File a(int i11, String str) {
        return new File(this.f35488b.D(), str + "__" + i11);
    }

    public final Bitmap b(String str, int i11, Size size) {
        int iMax = Math.max(size.getWidth(), size.getHeight());
        ud.a();
        File fileA = a(i11, str);
        if (fileA.exists()) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileA.getPath());
            if (bitmapDecodeFile == null) {
                fileA.delete();
                return null;
            }
            if (Math.max(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight()) >= iMax) {
                return bitmapDecodeFile;
            }
        }
        return null;
    }
}
