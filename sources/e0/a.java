package e0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17373a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17379g;

    public a(a aVar, Object obj) {
        aVar.getClass();
        this.f17374b = aVar.f17374b;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), q.f17537d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i11 = 0;
        boolean z5 = false;
        Object objValueOf = null;
        for (int i12 = 0; i12 < indexCount; i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            int i13 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z5 = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i11 = 6;
            } else {
                int i14 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i14 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i14 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i11 = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i13 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i11 = i13;
                            }
                        }
                        i11 = 7;
                    }
                }
                i11 = i14;
            }
        }
        if (string != null && objValueOf != null) {
            a aVar = new a();
            aVar.f17374b = i11;
            aVar.f17373a = z5;
            aVar.b(objValueOf);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (z.d.e(this.f17374b)) {
            case 0:
            case 7:
                this.f17375c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f17376d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f17379g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f17377e = (String) obj;
                break;
            case 5:
                this.f17378f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f17376d = ((Float) obj).floatValue();
                break;
        }
    }
}
