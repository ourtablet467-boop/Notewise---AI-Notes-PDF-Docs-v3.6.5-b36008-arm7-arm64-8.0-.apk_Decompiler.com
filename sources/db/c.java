package db;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.yygg.note.app.R;
import java.io.IOException;
import java.util.Locale;
import oa.ld;
import org.xmlpull.v1.XmlPullParserException;
import ub.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f16710b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f16711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f16712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f16713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16718j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16719l;

    public c(Context context, b bVar) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        b bVar2 = bVar == null ? new b() : bVar;
        int i11 = bVar2.f16685b;
        if (i11 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i11);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
                notFoundException.initCause(e10);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayL = r.l(context, attributeSet, ab.a.f270c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f16711c = typedArrayL.getDimensionPixelSize(5, -1);
        this.f16717i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f16718j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f16712d = typedArrayL.getDimensionPixelSize(15, -1);
        this.f16713e = typedArrayL.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.f16715g = typedArrayL.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f16714f = typedArrayL.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.f16716h = typedArrayL.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayL.getInt(25, 1);
        this.f16719l = typedArrayL.getInt(2, 0);
        b bVar3 = this.f16710b;
        int i12 = bVar2.f16693j;
        bVar3.f16693j = i12 == -2 ? 255 : i12;
        int i13 = bVar2.f16694l;
        if (i13 != -2) {
            bVar3.f16694l = i13;
        } else if (typedArrayL.hasValue(24)) {
            this.f16710b.f16694l = typedArrayL.getInt(24, 0);
        } else {
            this.f16710b.f16694l = -1;
        }
        String str = bVar2.k;
        if (str != null) {
            this.f16710b.k = str;
        } else if (typedArrayL.hasValue(8)) {
            this.f16710b.k = typedArrayL.getString(8);
        }
        b bVar4 = this.f16710b;
        bVar4.f16698p = bVar2.f16698p;
        CharSequence charSequence = bVar2.f16699q;
        bVar4.f16699q = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        b bVar5 = this.f16710b;
        int i14 = bVar2.f16700r;
        bVar5.f16700r = i14 == 0 ? R.plurals.mtrl_badge_content_description : i14;
        int i15 = bVar2.f16701s;
        bVar5.f16701s = i15 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i15;
        Boolean bool = bVar2.f16703u;
        bVar5.f16703u = Boolean.valueOf(bool == null || bool.booleanValue());
        b bVar6 = this.f16710b;
        int i16 = bVar2.f16695m;
        bVar6.f16695m = i16 == -2 ? typedArrayL.getInt(22, -2) : i16;
        b bVar7 = this.f16710b;
        int i17 = bVar2.f16696n;
        bVar7.f16696n = i17 == -2 ? typedArrayL.getInt(23, -2) : i17;
        b bVar8 = this.f16710b;
        Integer num = bVar2.f16689f;
        bVar8.f16689f = Integer.valueOf(num == null ? typedArrayL.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        b bVar9 = this.f16710b;
        Integer num2 = bVar2.f16690g;
        bVar9.f16690g = Integer.valueOf(num2 == null ? typedArrayL.getResourceId(7, 0) : num2.intValue());
        b bVar10 = this.f16710b;
        Integer num3 = bVar2.f16691h;
        bVar10.f16691h = Integer.valueOf(num3 == null ? typedArrayL.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        b bVar11 = this.f16710b;
        Integer num4 = bVar2.f16692i;
        bVar11.f16692i = Integer.valueOf(num4 == null ? typedArrayL.getResourceId(17, 0) : num4.intValue());
        b bVar12 = this.f16710b;
        Integer num5 = bVar2.f16686c;
        bVar12.f16686c = Integer.valueOf(num5 == null ? ld.a(context, typedArrayL, 1).getDefaultColor() : num5.intValue());
        b bVar13 = this.f16710b;
        Integer num6 = bVar2.f16688e;
        bVar13.f16688e = Integer.valueOf(num6 == null ? typedArrayL.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = bVar2.f16687d;
        if (num7 != null) {
            this.f16710b.f16687d = num7;
        } else if (typedArrayL.hasValue(10)) {
            this.f16710b.f16687d = Integer.valueOf(ld.a(context, typedArrayL, 10).getDefaultColor());
        } else {
            int iIntValue = this.f16710b.f16688e.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, i.a.f22663x);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = ld.a(context, typedArrayObtainStyledAttributes, 3);
            ld.a(context, typedArrayObtainStyledAttributes, 4);
            ld.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i18 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i18, 0);
            typedArrayObtainStyledAttributes.getString(i18);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            ld.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, ab.a.H);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.getString(typedArrayObtainStyledAttributes2.hasValue(3) ? 3 : 1);
            typedArrayObtainStyledAttributes2.recycle();
            this.f16710b.f16687d = Integer.valueOf(colorStateListA.getDefaultColor());
        }
        b bVar14 = this.f16710b;
        Integer num8 = bVar2.f16702t;
        bVar14.f16702t = Integer.valueOf(num8 == null ? typedArrayL.getInt(3, 8388661) : num8.intValue());
        b bVar15 = this.f16710b;
        Integer num9 = bVar2.f16704v;
        bVar15.f16704v = Integer.valueOf(num9 == null ? typedArrayL.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        b bVar16 = this.f16710b;
        Integer num10 = bVar2.f16705w;
        bVar16.f16705w = Integer.valueOf(num10 == null ? typedArrayL.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        b bVar17 = this.f16710b;
        Integer num11 = bVar2.f16706x;
        bVar17.f16706x = Integer.valueOf(num11 == null ? typedArrayL.getDimensionPixelOffset(19, 0) : num11.intValue());
        b bVar18 = this.f16710b;
        Integer num12 = bVar2.f16707y;
        bVar18.f16707y = Integer.valueOf(num12 == null ? typedArrayL.getDimensionPixelOffset(26, 0) : num12.intValue());
        b bVar19 = this.f16710b;
        Integer num13 = bVar2.f16708z;
        bVar19.f16708z = Integer.valueOf(num13 == null ? typedArrayL.getDimensionPixelOffset(20, bVar19.f16706x.intValue()) : num13.intValue());
        b bVar20 = this.f16710b;
        Integer num14 = bVar2.A;
        bVar20.A = Integer.valueOf(num14 == null ? typedArrayL.getDimensionPixelOffset(27, bVar20.f16707y.intValue()) : num14.intValue());
        b bVar21 = this.f16710b;
        Integer num15 = bVar2.D;
        bVar21.D = Integer.valueOf(num15 == null ? typedArrayL.getDimensionPixelOffset(21, 0) : num15.intValue());
        b bVar22 = this.f16710b;
        Integer num16 = bVar2.B;
        bVar22.B = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        b bVar23 = this.f16710b;
        Integer num17 = bVar2.C;
        bVar23.C = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        b bVar24 = this.f16710b;
        Boolean bool2 = bVar2.E;
        bVar24.E = Boolean.valueOf(bool2 == null ? typedArrayL.getBoolean(0, false) : bool2.booleanValue());
        typedArrayL.recycle();
        Locale locale = bVar2.f16697o;
        if (locale == null) {
            this.f16710b.f16697o = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f16710b.f16697o = locale;
        }
        this.f16709a = bVar2;
    }
}
