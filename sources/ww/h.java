package ww;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.yygg.note.app.jni.pdfiumutility.JNIMatrix;
import com.yygg.note.app.jni.pdfiumutility.JNIPdfCharacter;
import com.yygg.note.app.jni.pdfiumutility.PdfiumUtilityJNI;
import cy.s4;
import uc.c1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements AutoCloseable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f44746e = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f44747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f44749d = false;

    public h(c cVar, long j11) {
        this.f44747b = cVar;
        this.f44748c = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean b(Bitmap bitmap, Matrix matrix) {
        boolean zDrawBitmap;
        synchronized (PdfiumUtilityJNI.f15017a) {
            tc.b.e(!this.f44749d);
            c cVar = this.f44747b;
            tc.b.e(!cVar.f44733d);
            zDrawBitmap = PdfiumUtilityJNI.drawBitmap(cVar.f44731b, this.f44748c, bitmap, new JNIMatrix(matrix));
        }
        return zDrawBitmap;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        z();
    }

    public final void finalize() throws Throwable {
        if (!this.f44749d) {
            IllegalStateException illegalStateException = new IllegalStateException("close() must be explicitly called when PdfiumPage is not in use: " + this.f44748c);
            xm.c.m(illegalStateException);
            illegalStateException.toString();
            z();
        }
        super.finalize();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final f1 i(s4 s4Var) {
        float fT;
        float fS;
        JNIMatrix userSpaceToRotatedBoundingBoxMatrix;
        JNIPdfCharacter[] allTextsOnPage;
        synchronized (PdfiumUtilityJNI.f15017a) {
            try {
                tc.b.e(!this.f44749d);
                fT = t();
                fS = s();
                userSpaceToRotatedBoundingBoxMatrix = PdfiumUtilityJNI.getUserSpaceToRotatedBoundingBoxMatrix(this.f44748c);
                allTextsOnPage = PdfiumUtilityJNI.getAllTextsOnPage(this.f44748c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Matrix graphicsMatrix = userSpaceToRotatedBoundingBoxMatrix.toGraphicsMatrix();
        graphicsMatrix.invert(graphicsMatrix);
        c1 c1VarK = f1.k();
        for (JNIPdfCharacter jNIPdfCharacter : allTextsOnPage) {
            if (jNIPdfCharacter != null) {
                c1VarK.d(new b(jNIPdfCharacter, fT, fS, s4Var.getWidth(), s4Var.getHeight(), graphicsMatrix));
            }
        }
        return c1VarK.g();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final float s() {
        float pageHeight;
        synchronized (PdfiumUtilityJNI.f15017a) {
            tc.b.e(!this.f44749d);
            pageHeight = PdfiumUtilityJNI.getPageHeight(this.f44748c);
        }
        return pageHeight;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final float t() {
        float pageWidth;
        synchronized (PdfiumUtilityJNI.f15017a) {
            tc.b.e(!this.f44749d);
            pageWidth = PdfiumUtilityJNI.getPageWidth(this.f44748c);
        }
        return pageWidth;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void u() {
        synchronized (PdfiumUtilityJNI.f15017a) {
            tc.b.e(!this.f44749d);
            PdfiumUtilityJNI.savePage(this.f44748c);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean w(int i11, long j11) {
        boolean jpegAsBackground;
        synchronized (PdfiumUtilityJNI.f15017a) {
            tc.b.e(!this.f44749d);
            c cVar = this.f44747b;
            tc.b.e(!cVar.f44733d);
            jpegAsBackground = PdfiumUtilityJNI.setJpegAsBackground(cVar.f44731b, this.f44748c, i11, j11);
        }
        return jpegAsBackground;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void z() {
        synchronized (PdfiumUtilityJNI.f15017a) {
            try {
                if (!this.f44749d) {
                    this.f44749d = true;
                    PdfiumUtilityJNI.closePage(this.f44748c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
