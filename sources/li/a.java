package li;

import android.graphics.ColorSpace;
import android.util.SparseArray;
import com.miui.penengine.colorpick.MiuiColorPick;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SparseArray f27715b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MiuiColorPick.ColorListener f27716a;

    static {
        SparseArray sparseArray = new SparseArray();
        f27715b = sparseArray;
        sparseArray.put(0, ColorSpace.Named.SRGB);
        sparseArray.put(1, ColorSpace.Named.LINEAR_SRGB);
        sparseArray.put(2, ColorSpace.Named.EXTENDED_SRGB);
        sparseArray.put(3, ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        sparseArray.put(4, ColorSpace.Named.BT709);
        sparseArray.put(5, ColorSpace.Named.BT2020);
        sparseArray.put(6, ColorSpace.Named.DCI_P3);
        sparseArray.put(7, ColorSpace.Named.DISPLAY_P3);
        sparseArray.put(8, ColorSpace.Named.NTSC_1953);
        sparseArray.put(9, ColorSpace.Named.SMPTE_C);
        sparseArray.put(10, ColorSpace.Named.ADOBE_RGB);
        sparseArray.put(11, ColorSpace.Named.PRO_PHOTO_RGB);
        sparseArray.put(12, ColorSpace.Named.ACES);
        sparseArray.put(13, ColorSpace.Named.ACESCG);
        sparseArray.put(14, ColorSpace.Named.CIE_XYZ);
        sparseArray.put(15, ColorSpace.Named.CIE_LAB);
    }
}
