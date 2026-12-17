package tw;

import android.graphics.Bitmap;
import com.huawei.hms.network.embedded.s2;
import org.opencv.android.Utils;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;
import x60.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f40566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f40567b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    static {
        boolean z5;
        boolean z11 = false;
        try {
            System.loadLibrary("opencv_java4");
            String[] strArrSplit = Core.a().split(System.getProperty(s2.f13656e));
            int length = strArrSplit.length;
            for (?? r11 = z11; r11 < length; r11++) {
                String str = strArrSplit[r11];
            }
            z5 = true;
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            z5 = z11;
        }
        f40566a = z5;
        f40567b = new e(3.0d, 3.0d);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Mat a(Bitmap bitmap) {
        Mat mat = new Mat();
        Mat mat2 = new Mat();
        try {
            Utils.a(bitmap, mat);
            Imgproc.d(mat, mat2);
            Imgproc.a(mat2, mat2, f40567b);
            mat.j();
            return mat2;
        } catch (Throwable th2) {
            try {
                mat2.j();
                throw th2;
            } catch (Throwable th3) {
                mat.j();
                throw th3;
            }
        }
    }
}
