package l0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f26881a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f26882b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f26883c = new Object();

    public static Typeface a(Context context, int i11, TypedValue typedValue, int i12, b bVar, boolean z5, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i11, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i11) + "\" (" + Integer.toHexString(i11) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i13 = typedValue.assetCookie;
            w.j jVar = m0.e.f28198b;
            Typeface typeface = (Typeface) jVar.c(m0.e.b(resources, i11, string, i13, i12));
            if (typeface != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new ey.h(19, bVar, typeface));
                }
                typefaceA = typeface;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d dVarI = b.i(resources.getXml(i11), resources);
                        if (dVarI != null) {
                            typefaceA = m0.e.a(context, dVarI, resources, i11, string, typedValue.assetCookie, i12, bVar, z5);
                        } else if (bVar != null) {
                            bVar.a(-3);
                        }
                    } else {
                        int i14 = typedValue.assetCookie;
                        Typeface typefaceD = m0.e.f28197a.d(context, resources, i11, string, i12);
                        if (typefaceD != null) {
                            jVar.d(m0.e.b(resources, i11, string, i14, i12), typefaceD);
                        }
                        if (bVar != null) {
                            if (typefaceD != null) {
                                new Handler(Looper.getMainLooper()).post(new ey.h(19, bVar, typefaceD));
                            } else {
                                bVar.a(-3);
                            }
                        }
                        typefaceA = typefaceD;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (bVar != null) {
                        bVar.a(-3);
                    }
                }
            }
        } else if (bVar != null) {
            bVar.a(-3);
        }
        if (typefaceA != null || bVar != null || z11) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i11) + " could not be retrieved.");
    }
}
