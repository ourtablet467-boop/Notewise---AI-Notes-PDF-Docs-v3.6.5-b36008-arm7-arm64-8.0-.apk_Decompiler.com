package n2;

import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.util.GlUtil$GlException;
import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;
import com.huawei.hms.network.embedded.c4;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.xmlpull.v1.XmlPullParser;
import uc.d1;
import uc.f1;
import uc.w0;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExecutorService f29629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f29630b = new Object();

    public static void a(String str, Throwable th2) {
        String strReplace;
        String str2;
        if (th2 == null) {
            str2 = null;
        } else {
            synchronized (f29630b) {
                Throwable cause = th2;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            str2 = strReplace;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        str2.replace("\n", "\n  ");
    }

    public static void b(int i11, int i12) throws GlUtil$GlException {
        GLES20.glBindTexture(i11, i12);
        c();
        GLES20.glTexParameteri(i11, 10240, 9729);
        c();
        GLES20.glTexParameteri(i11, 10241, 9729);
        c();
        GLES20.glTexParameteri(i11, 10242, 33071);
        c();
        GLES20.glTexParameteri(i11, 10243, 33071);
        c();
    }

    public static void c() throws GlUtil$GlException {
        StringBuilder sb2 = new StringBuilder();
        Object[] objArrCopyOf = new Object[4];
        boolean z5 = false;
        int i11 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z5) {
                sb2.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb2.append("glError: ");
            sb2.append(strGluErrorString);
            Integer numValueOf = Integer.valueOf(iGlGetError);
            int i12 = i11 + 1;
            int iC = w0.c(objArrCopyOf.length, i12);
            if (objArrCopyOf.length < iC) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i11] = numValueOf;
            z5 = true;
            i11 = i12;
        }
        if (z5) {
            throw new GlUtil$GlException(sb2.toString(), f1.h(objArrCopyOf, i11));
        }
    }

    public static void d(String str, boolean z5) throws GlUtil$GlException {
        if (z5) {
            return;
        }
        int i11 = f1.f41183c;
        throw new GlUtil$GlException(str, w3.f41348e);
    }

    public static FloatBuffer e(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static void f(String str) {
        synchronized (f29630b) {
            a(str, null);
        }
    }

    public static void g(String str) {
        synchronized (f29630b) {
            a(str, null);
        }
    }

    public static void h(String str, Throwable th2) {
        synchronized (f29630b) {
            a(str, th2);
        }
    }

    public static synchronized Executor i() {
        try {
            if (f29629a == null) {
                String str = d0.f29648a;
                f29629a = Executors.newSingleThreadExecutor(new n1.a(1, "ExoPlayer:BackgroundExecutor"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f29629a;
    }

    public static String j(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            if (xmlPullParser.getAttributeName(i11).equals(str)) {
                return xmlPullParser.getAttributeValue(i11);
            }
        }
        return null;
    }

    public static int[] k(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i11 = iIndexOf5 + 2;
        if (i11 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i11) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static void l(String str) {
        synchronized (f29630b) {
            a(str, null);
        }
    }

    public static boolean m(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean n(String str) throws GlUtil$GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        d("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        d("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        String str2 = "Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(iEglGetError);
        Integer numValueOf = Integer.valueOf(iEglGetError);
        int i11 = f1.f41183c;
        throw new GlUtil$GlException(str2, new d1(numValueOf));
    }

    public static boolean o(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void p(MediaFormat mediaFormat, String str, int i11) {
        if (i11 != -1) {
            mediaFormat.setInteger(str, i11);
        }
    }

    public static String r(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrK = k(str2);
        if (iArrK[0] != -1) {
            sb2.append(str2);
            q(sb2, iArrK[1], iArrK[2]);
            return sb2.toString();
        }
        int[] iArrK2 = k(str);
        if (iArrK[3] == 0) {
            sb2.append((CharSequence) str, 0, iArrK2[3]);
            sb2.append(str2);
            return sb2.toString();
        }
        if (iArrK[2] == 0) {
            sb2.append((CharSequence) str, 0, iArrK2[2]);
            sb2.append(str2);
            return sb2.toString();
        }
        int i11 = iArrK[1];
        if (i11 != 0) {
            int i12 = iArrK2[0] + 1;
            sb2.append((CharSequence) str, 0, i12);
            sb2.append(str2);
            return q(sb2, iArrK[1] + i12, i12 + iArrK[2]);
        }
        if (str2.charAt(i11) == '/') {
            sb2.append((CharSequence) str, 0, iArrK2[1]);
            sb2.append(str2);
            int i13 = iArrK2[1];
            return q(sb2, i13, iArrK[2] + i13);
        }
        int i14 = iArrK2[0] + 2;
        int i15 = iArrK2[1];
        if (i14 >= i15 || i15 != iArrK2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrK2[2] - 1);
            int i16 = iLastIndexOf == -1 ? iArrK2[1] : iLastIndexOf + 1;
            sb2.append((CharSequence) str, 0, i16);
            sb2.append(str2);
            return q(sb2, iArrK2[1], i16 + iArrK[2]);
        }
        sb2.append((CharSequence) str, 0, i15);
        sb2.append(c4.f11942n);
        sb2.append(str2);
        int i17 = iArrK2[1];
        return q(sb2, i17, iArrK[2] + i17 + 1);
    }

    public static Uri s(String str, String str2) {
        return Uri.parse(r(str, str2));
    }

    public static void t(MediaFormat mediaFormat, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mediaFormat.setByteBuffer(q.g(i11, "csd-"), ByteBuffer.wrap((byte[]) list.get(i11)));
        }
    }

    public static void u(String str) {
        synchronized (f29630b) {
            a(str, null);
        }
    }

    public static void v(String str, Throwable th2) {
        synchronized (f29630b) {
            a(str, th2);
        }
    }

    public static String q(StringBuilder sb2, int i11, int i12) {
        int i13;
        int iLastIndexOf;
        if (i11 >= i12) {
            return sb2.toString();
        }
        if (sb2.charAt(i11) == '/') {
            i11++;
        }
        int i14 = i11;
        int i15 = i14;
        while (i14 <= i12) {
            if (i14 == i12) {
                i13 = i14;
            } else if (sb2.charAt(i14) == '/') {
                i13 = i14 + 1;
            } else {
                i14++;
            }
            int i16 = i15 + 1;
            if (i14 == i16 && sb2.charAt(i15) == '.') {
                sb2.delete(i15, i13);
                i12 -= i13 - i15;
            } else {
                if (i14 == i15 + 2 && sb2.charAt(i15) == '.' && sb2.charAt(i16) == '.') {
                    iLastIndexOf = sb2.lastIndexOf(fTxWeNWwRqg.qPFIzSveFua, i15 - 2) + 1;
                    int i17 = iLastIndexOf > i11 ? iLastIndexOf : i11;
                    sb2.delete(i17, i13);
                    i12 -= i13 - i17;
                } else {
                    iLastIndexOf = i14 + 1;
                }
                i15 = iLastIndexOf;
            }
            i14 = i15;
        }
        return sb2.toString();
    }
}
