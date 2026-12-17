package bin.ghost;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DrawFilter;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public class dw extends View {

    /* JADX INFO: renamed from: ʾᵔ, reason: collision with root package name */
    public static final int f3231 = Color.parseColor("#0061FF");

    /* JADX INFO: renamed from: ʾᵢ, reason: contains not printable characters */
    public static final int f1 = Color.parseColor("#60EFFF");

    /* JADX INFO: renamed from: ʾˈ, reason: collision with root package name */
    public float f3232;

    /* JADX INFO: renamed from: ʾˉ, reason: collision with root package name */
    public int f3233;

    /* JADX INFO: renamed from: ʾˊ, reason: collision with root package name */
    public int f3234;

    /* JADX INFO: renamed from: ʾˋ, reason: collision with root package name */
    public float[] f3235;

    /* JADX INFO: renamed from: ʾˎ, reason: collision with root package name */
    public float[] f3236;

    /* JADX INFO: renamed from: ʾˏ, reason: collision with root package name */
    public float[] f3237;

    /* JADX INFO: renamed from: ʾˑ, reason: collision with root package name */
    public int f3238;

    /* JADX INFO: renamed from: ʾי, reason: collision with root package name */
    public int f3239;

    /* JADX INFO: renamed from: ʾـ, reason: contains not printable characters */
    public int f10;

    /* JADX INFO: renamed from: ʾٴ, reason: contains not printable characters */
    public int f11;

    /* JADX INFO: renamed from: ʾᐧ, reason: contains not printable characters */
    public Paint f12;

    /* JADX INFO: renamed from: ʾᴵ, reason: contains not printable characters */
    public Paint f13;

    /* JADX INFO: renamed from: ʾᵎ, reason: contains not printable characters */
    public DrawFilter f14;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(Context context) {
        super(context, null);
        start();
    }

    public dw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        start();
    }

    public static native int at(Object obj, Object obj2);

    @Override // android.view.View
    public native void onDraw(Canvas canvas);

    @Override // android.view.View
    public native void onSizeChanged(int i11, int i12, int i13, int i14);

    public native void start();

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public final native void m1();
}
