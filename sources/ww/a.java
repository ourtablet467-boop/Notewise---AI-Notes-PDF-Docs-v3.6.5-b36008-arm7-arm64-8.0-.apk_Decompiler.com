package ww;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.yygg.note.app.jni.pdfiumutility.JNIMatrix;
import com.yygg.note.app.jni.pdfiumutility.PdfiumUtilityJNI;
import cy.u;
import java.util.function.Consumer;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Canvas f44720a = new Canvas();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f44721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f44722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f44723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f44724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f44725f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(h hVar, float f10, float f11) {
        JNIMatrix userSpaceToRotatedBoundingBoxMatrix;
        this.f44721b = hVar;
        this.f44724e = f10;
        this.f44725f = f11;
        float fS = hVar.s();
        float fT = hVar.t();
        synchronized (PdfiumUtilityJNI.f15017a) {
            try {
                tc.b.e(!hVar.f44749d);
                userSpaceToRotatedBoundingBoxMatrix = PdfiumUtilityJNI.getUserSpaceToRotatedBoundingBoxMatrix(hVar.f44748c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f44722c = userSpaceToRotatedBoundingBoxMatrix.toGraphicsMatrix();
        Matrix matrix = new Matrix();
        this.f44723d = matrix;
        matrix.setScale(1.0f, -1.0f, f10 / 2.0f, f11 / 2.0f);
        matrix.postScale(fT / f10, fS / f11);
    }

    public final boolean a(Bitmap bitmap, float f10, float f11, float f12, float f13) {
        if (f10 >= this.f44724e || f11 >= this.f44725f || f12 <= 0.0f || f13 <= 0.0f || f11 >= f13 || f10 >= f12) {
            return true;
        }
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, 1.0f, 1.0f), new RectF(f10, f11, f12, f13), Matrix.ScaleToFit.FILL);
        matrix.preScale(1.0f, -1.0f, 0.5f, 0.5f);
        matrix.postConcat(this.f44723d);
        matrix.postConcat(this.f44722c);
        return this.f44721b.b(bitmap, matrix);
    }

    public final boolean b(Bitmap bitmap, Matrix matrix) {
        Matrix matrix2 = new Matrix();
        matrix2.postScale(1.0f, -1.0f, 0.5f, 0.5f);
        matrix2.postConcat(matrix);
        matrix2.postConcat(this.f44723d);
        matrix2.postConcat(this.f44722c);
        return this.f44721b.b(bitmap, matrix2);
    }

    public final boolean c(Consumer consumer, float f10, float f11, Matrix matrix) {
        int iCeil = (int) Math.ceil(f10);
        int iCeil2 = (int) Math.ceil(f11);
        if (iCeil == 0 || iCeil2 == 0) {
            return true;
        }
        Paint paint = pu.d.f35687a;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = this.f44720a;
        canvas.setBitmap(bitmapCreateBitmap);
        consumer.accept(canvas);
        Matrix matrix2 = new Matrix();
        matrix2.postScale(1.0f, -1.0f, 0.5f, 0.5f);
        matrix2.postConcat(matrix);
        matrix2.postConcat(this.f44723d);
        matrix2.postConcat(this.f44722c);
        return this.f44721b.b(bitmapCreateBitmap, matrix2);
    }

    public final boolean d(float[] fArr, float[] fArr2, u uVar, u uVar2, float f10, float[] fArr3, boolean z5, Matrix matrix) {
        boolean zDrawShapeOnPage;
        if (fArr.length != 0 && fArr.length == fArr2.length) {
            int iV = wd.v(uVar);
            int iV2 = wd.v(uVar2);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.postConcat(this.f44723d);
            matrix2.postConcat(this.f44722c);
            h hVar = this.f44721b;
            if (fArr.length != 0 && fArr.length == fArr2.length) {
                int iAlpha = Color.alpha(iV);
                int iRed = Color.red(iV);
                int iGreen = Color.green(iV);
                int iBlue = Color.blue(iV);
                int iAlpha2 = Color.alpha(iV2);
                int iRed2 = Color.red(iV2);
                int iGreen2 = Color.green(iV2);
                int iBlue2 = Color.blue(iV2);
                JNIMatrix jNIMatrix = new JNIMatrix(matrix2);
                synchronized (PdfiumUtilityJNI.f15017a) {
                    try {
                        tc.b.e(!hVar.f44749d);
                        zDrawShapeOnPage = PdfiumUtilityJNI.drawShapeOnPage(hVar.f44748c, fArr, fArr2, f10, fArr3 == null ? h.f44746e : fArr3, iRed, iGreen, iBlue, iAlpha, iRed2, iGreen2, iBlue2, iAlpha2, z5, jNIMatrix);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return zDrawShapeOnPage;
            }
        }
        return false;
    }

    public final boolean e(float[] fArr, float[] fArr2, u uVar, float f10, float[] fArr3, int i11, int i12, Matrix matrix) {
        int i13;
        String str;
        boolean zDrawStrokeOnPage;
        if (fArr.length != 0 && fArr.length == fArr2.length) {
            int iV = wd.v(uVar);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.postConcat(this.f44723d);
            matrix2.postConcat(this.f44722c);
            h hVar = this.f44721b;
            int iE = z.d.e(i11);
            if (iE == 0) {
                i13 = 0;
            } else if (iE == 1) {
                i13 = 1;
            } else {
                if (iE != 2) {
                    throw new IncompatibleClassChangeError();
                }
                i13 = 2;
            }
            int iE2 = z.d.e(i12);
            if (iE2 != 1) {
                str = iE2 != 2 ? "Normal" : "Lighten";
            } else {
                str = "Darken";
            }
            String str2 = str;
            if (fArr.length != 0 && fArr.length == fArr2.length) {
                int iAlpha = Color.alpha(iV);
                int iRed = Color.red(iV);
                int iGreen = Color.green(iV);
                int iBlue = Color.blue(iV);
                JNIMatrix jNIMatrix = new JNIMatrix(matrix2);
                synchronized (PdfiumUtilityJNI.f15017a) {
                    try {
                        tc.b.e(!hVar.f44749d);
                        zDrawStrokeOnPage = PdfiumUtilityJNI.drawStrokeOnPage(hVar.f44748c, fArr, fArr2, f10, fArr3 == null ? h.f44746e : fArr3, iRed, iGreen, iBlue, iAlpha, i13, str2, jNIMatrix);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return zDrawStrokeOnPage;
            }
        }
        return false;
    }
}
