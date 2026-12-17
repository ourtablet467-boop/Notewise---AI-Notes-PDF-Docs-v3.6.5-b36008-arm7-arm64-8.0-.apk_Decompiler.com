package com.yygg.note.app.jni.pdfiumutility;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class PdfiumUtilityJNI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f15017a;

    static {
        System.loadLibrary("pdfium_utility");
        f15017a = new Object();
    }

    public static native void closeDocument(long j11);

    public static native void closeFont(long j11);

    public static native void closePage(long j11);

    public static native boolean copyPagesToDst(long j11, int[] iArr, long j12, int i11);

    public static native long createNewDocument();

    public static native long createNewPage(long j11, int i11, float f10, float f11);

    public static native boolean drawBitmap(long j11, long j12, Bitmap bitmap, JNIMatrix jNIMatrix);

    public static native boolean drawShapeOnPage(long j11, float[] fArr, float[] fArr2, float f10, float[] fArr3, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z5, JNIMatrix jNIMatrix);

    public static native boolean drawStrokeOnPage(long j11, float[] fArr, float[] fArr2, float f10, float[] fArr3, int i11, int i12, int i13, int i14, int i15, String str, JNIMatrix jNIMatrix);

    public static native boolean drawTextOnPage(long j11, long j12, long j13, String str, float f10, int i11, int i12, int i13, int i14, JNIMatrix jNIMatrix);

    public static native boolean flattenAndResizePage(long j11, float f10, float f11);

    public static native JNIPdfCharacter[] getAllTextsOnPage(long j11);

    public static native JNIPdfBookmark[] getBookmarkTree(long j11);

    public static native int getDocumentPageCount(long j11);

    public static native float[] getDocumentPageSize(long j11, int i11);

    public static native JNIPdfLink getLinkOnPage(long j11, long j12, float f10, float f11);

    public static native float getPageHeight(long j11);

    public static native int getPageRotation(long j11);

    public static native float getPageWidth(long j11);

    public static native JNIMatrix getUserSpaceToRotatedBoundingBoxMatrix(long j11);

    public static native boolean hasTextOnPage(long j11);

    public static native boolean isPasswordError(long j11);

    public static native long[] loadDocumentFromFilePath(String str, String str2);

    public static native long loadPage(long j11, int i11);

    public static native long loadTrueTypeFont(long j11, byte[] bArr, boolean z5);

    public static native void renderPageOnBitmap(long j11, Bitmap bitmap, JNIMatrix jNIMatrix, boolean z5);

    public static native boolean savePage(long j11);

    public static native boolean setJpegAsBackground(long j11, long j12, int i11, long j13);

    public static native void setPageRotation(long j11, int i11);

    public static native boolean writeDocumentToFd(long j11, int i11);

    public static native boolean writeDocumentToFdWithoutSecurity(long j11, int i11);
}
