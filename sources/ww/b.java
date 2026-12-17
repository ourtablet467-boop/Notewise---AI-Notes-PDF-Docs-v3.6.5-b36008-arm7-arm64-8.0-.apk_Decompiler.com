package ww;

import android.graphics.Matrix;
import com.yygg.note.app.jni.pdfiumutility.JNIPdfCharacter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f44726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f44727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f44728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f44729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f44730e;

    public b(JNIPdfCharacter jNIPdfCharacter, float f10, float f11, int i11, int i12, Matrix matrix) {
        float[] fArr = {(float) jNIPdfCharacter.left(), (float) jNIPdfCharacter.top(), (float) jNIPdfCharacter.right(), (float) jNIPdfCharacter.bottom(), 0.0f, 0.0f};
        matrix.mapPoints(fArr);
        float fMin = Math.min(fArr[0], fArr[2]);
        float fMin2 = Math.min(fArr[1], fArr[3]);
        float fMax = Math.max(fArr[0], fArr[2]);
        float fMax2 = Math.max(fArr[1], fArr[3]);
        this.f44726a = jNIPdfCharacter.unicode();
        float f12 = i11;
        this.f44727b = (fMin / f10) * f12;
        float f13 = i12;
        this.f44728c = (1.0f - (fMax2 / f11)) * f13;
        this.f44729d = (fMax / f10) * f12;
        this.f44730e = (1.0f - (fMin2 / f11)) * f13;
    }
}
