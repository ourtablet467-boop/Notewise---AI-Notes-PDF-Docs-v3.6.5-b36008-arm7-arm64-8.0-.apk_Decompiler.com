package n;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import com.huawei.hms.network.embedded.p9;
import java.io.IOException;
import o.n;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.i1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f29564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f29565f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f29566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f29567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f29568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29569d;

    static {
        Class[] clsArr = {Context.class};
        f29564e = clsArr;
        f29565f = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f29568c = context;
        Object[] objArr = {context};
        this.f29566a = objArr;
        this.f29567b = objArr;
    }

    public static Object a(Object obj) {
        Object objA = obj;
        if (objA instanceof Activity) {
            return objA;
        }
        if (objA instanceof ContextWrapper) {
            objA = a(((ContextWrapper) objA).getBaseContext());
        }
        return objA;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        g gVar = new g(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i11 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z5 = false;
        boolean z11 = false;
        String str = null;
        while (!z5) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i11) {
                if (!z11) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f29568c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f22656q);
                        gVar.f29540b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        gVar.f29541c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        gVar.f29542d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        gVar.f29543e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        gVar.f29544f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        gVar.f29545g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, i.a.f22657r);
                        gVar.f29547i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        gVar.f29548j = (typedArrayObtainStyledAttributes2.getInt(5, gVar.f29541c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, gVar.f29542d) & 65535);
                        gVar.k = typedArrayObtainStyledAttributes2.getText(7);
                        gVar.f29549l = typedArrayObtainStyledAttributes2.getText(8);
                        gVar.f29550m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        gVar.f29551n = string == null ? (char) 0 : string.charAt(0);
                        gVar.f29552o = typedArrayObtainStyledAttributes2.getInt(16, p9.b.k);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        gVar.f29553p = string2 == null ? (char) 0 : string2.charAt(0);
                        gVar.f29554q = typedArrayObtainStyledAttributes2.getInt(20, p9.b.k);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            gVar.f29555r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            gVar.f29555r = gVar.f29543e;
                        }
                        gVar.f29556s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        gVar.f29557t = typedArrayObtainStyledAttributes2.getBoolean(4, gVar.f29544f);
                        gVar.f29558u = typedArrayObtainStyledAttributes2.getBoolean(1, gVar.f29545g);
                        gVar.f29559v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        gVar.f29562y = typedArrayObtainStyledAttributes2.getString(12);
                        gVar.f29560w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        gVar.f29561x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        if (string3 != null && gVar.f29560w == 0 && gVar.f29561x == null) {
                            gVar.f29563z = (n) gVar.a(string3, f29565f, this.f29567b);
                        } else {
                            gVar.f29563z = null;
                        }
                        gVar.A = typedArrayObtainStyledAttributes2.getText(17);
                        gVar.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            gVar.D = i1.c(typedArrayObtainStyledAttributes2.getInt(19, -1), gVar.D);
                        } else {
                            gVar.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = j0.b.c(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            gVar.C = colorStateList;
                        } else {
                            gVar.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        gVar.f29546h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        gVar.f29546h = true;
                        SubMenu subMenuAddSubMenu = gVar.f29539a.addSubMenu(gVar.f29540b, gVar.f29547i, gVar.f29548j, gVar.k);
                        gVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z11 = true;
                    }
                }
                z5 = z5;
            } else if (eventType != 3) {
                z5 = z5;
            } else {
                String name3 = xmlPullParser.getName();
                if (z11 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        gVar.f29540b = 0;
                        gVar.f29541c = 0;
                        gVar.f29542d = 0;
                        gVar.f29543e = 0;
                        gVar.f29544f = true;
                        gVar.f29545g = true;
                    } else if (name3.equals("item")) {
                        if (!gVar.f29546h) {
                            n nVar = gVar.f29563z;
                            if (nVar == null || !nVar.f31224b.hasSubMenu()) {
                                gVar.f29546h = true;
                                gVar.b(gVar.f29539a.add(gVar.f29540b, gVar.f29547i, gVar.f29548j, gVar.k));
                            } else {
                                gVar.f29546h = true;
                                gVar.b(gVar.f29539a.addSubMenu(gVar.f29540b, gVar.f29547i, gVar.f29548j, gVar.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z5 = true;
                    }
                    z5 = z5;
                }
            }
            eventType = xmlPullParser.next();
            i11 = 2;
            z5 = z5;
            z11 = z11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.view.MenuInflater
    public final void inflate(int i11, Menu menu) {
        if (!(menu instanceof o.k)) {
            super.inflate(i11, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z5 = false;
        try {
            try {
                layout = this.f29568c.getResources().getLayout(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof o.k) {
                    o.k kVar = (o.k) menu;
                    if (!kVar.f31187q) {
                        kVar.w();
                        z5 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z5) {
                    ((o.k) menu).v();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z5) {
                ((o.k) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
