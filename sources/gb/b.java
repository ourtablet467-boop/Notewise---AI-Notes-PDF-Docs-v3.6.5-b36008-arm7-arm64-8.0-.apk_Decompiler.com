package gb;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.yygg.note.app.R;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import xb.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public final int A0;
    public final int B0;
    public final int C0;
    public final int D0;
    public boolean E0;
    public final ArrayList F0;

    public b(Context context) {
        super(context);
        this.F0 = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.A0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.B0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.C0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.D0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        int measuredWidth = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                if (getLayoutDirection() == 1) {
                    int i18 = i15 - measuredWidth;
                    childAt.layout(i18 - childAt.getMeasuredWidth(), 0, i18, i16);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i16);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0082  */
    /* JADX WARN: Code duplicated, block: B:20:0x0085  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13;
        int iMax;
        int i14;
        View childAt;
        View childAt2;
        int visibility;
        int iMax2;
        int i15;
        int i16;
        int iMin;
        int iMin2;
        int i17;
        int i18;
        int i19;
        int size = View.MeasureSpec.getSize(i11);
        int currentVisibleContentItemCount = getCurrentVisibleContentItemCount();
        int childCount = getChildCount();
        ArrayList arrayList = this.F0;
        arrayList.clear();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12), IntCompanionObject.MIN_VALUE);
        int i21 = 1;
        int i22 = 0;
        if (getItemIconGravity() == 0) {
            int labelVisibilityMode = getLabelVisibilityMode();
            int i23 = this.C0;
            if (labelVisibilityMode == -1) {
                if (currentVisibleContentItemCount > 3) {
                    if (this.E0) {
                        childAt2 = getChildAt(getSelectedItemPosition());
                        visibility = childAt2.getVisibility();
                        iMax2 = this.D0;
                        if (visibility != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i23, IntCompanionObject.MIN_VALUE), iMakeMeasureSpec);
                            iMax2 = Math.max(iMax2, childAt2.getMeasuredWidth());
                        }
                        if (childAt2.getVisibility() != 8) {
                            i15 = 1;
                        } else {
                            i15 = 0;
                        }
                        i16 = currentVisibleContentItemCount - i15;
                        iMin = Math.min(size - (this.B0 * i16), Math.min(iMax2, i23));
                        int i24 = size - iMin;
                        if (i16 == 0) {
                            i21 = i16;
                        }
                        iMin2 = Math.min(i24 / i21, this.A0);
                        i17 = i24 - (i16 * iMin2);
                        for (i18 = 0; i18 < childCount; i18++) {
                            if (getChildAt(i18).getVisibility() != 8) {
                                if (i18 == getSelectedItemPosition()) {
                                    i19 = iMin;
                                } else {
                                    i19 = iMin2;
                                }
                                if (i17 > 0) {
                                    i19++;
                                    i17--;
                                }
                                arrayList.add(Integer.valueOf(i19));
                            } else {
                                i19 = 0;
                            }
                            arrayList.add(Integer.valueOf(i19));
                        }
                    }
                }
                i13 = 0;
                iMax = 0;
                while (i22 < childCount) {
                    childAt = getChildAt(i22);
                    if (childAt.getVisibility() != 8) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i22)).intValue(), 1073741824), iMakeMeasureSpec);
                        childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                        int measuredWidth = childAt.getMeasuredWidth() + i13;
                        iMax = Math.max(iMax, childAt.getMeasuredHeight());
                        i13 = measuredWidth;
                    }
                    i22++;
                }
            } else {
                if (labelVisibilityMode == 0) {
                    if (this.E0) {
                        childAt2 = getChildAt(getSelectedItemPosition());
                        visibility = childAt2.getVisibility();
                        iMax2 = this.D0;
                        if (visibility != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i23, IntCompanionObject.MIN_VALUE), iMakeMeasureSpec);
                            iMax2 = Math.max(iMax2, childAt2.getMeasuredWidth());
                        }
                        if (childAt2.getVisibility() != 8) {
                            i15 = 1;
                        } else {
                            i15 = 0;
                        }
                        i16 = currentVisibleContentItemCount - i15;
                        iMin = Math.min(size - (this.B0 * i16), Math.min(iMax2, i23));
                        int i25 = size - iMin;
                        if (i16 == 0) {
                            i21 = i16;
                        }
                        iMin2 = Math.min(i25 / i21, this.A0);
                        i17 = i25 - (i16 * iMin2);
                        while (i18 < childCount) {
                            if (getChildAt(i18).getVisibility() != 8) {
                                if (i18 == getSelectedItemPosition()) {
                                    i19 = iMin;
                                } else {
                                    i19 = iMin2;
                                }
                                if (i17 > 0) {
                                    i19++;
                                    i17--;
                                }
                                arrayList.add(Integer.valueOf(i19));
                            } else {
                                i19 = 0;
                            }
                            arrayList.add(Integer.valueOf(i19));
                        }
                    }
                }
                i13 = 0;
                iMax = 0;
                while (i22 < childCount) {
                    childAt = getChildAt(i22);
                    if (childAt.getVisibility() != 8) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i22)).intValue(), 1073741824), iMakeMeasureSpec);
                        childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                        int measuredWidth2 = childAt.getMeasuredWidth() + i13;
                        iMax = Math.max(iMax, childAt.getMeasuredHeight());
                        i13 = measuredWidth2;
                    }
                    i22++;
                }
            }
            if (currentVisibleContentItemCount != 0) {
                i21 = currentVisibleContentItemCount;
            }
            int iMin3 = Math.min(size / i21, i23);
            int i26 = size - (currentVisibleContentItemCount * iMin3);
            for (int i27 = 0; i27 < childCount; i27++) {
                if (getChildAt(i27).getVisibility() == 8) {
                    i14 = 0;
                } else if (i26 > 0) {
                    i14 = iMin3 + 1;
                    i26--;
                } else {
                    i14 = iMin3;
                }
                arrayList.add(Integer.valueOf(i14));
            }
            i13 = 0;
            iMax = 0;
            while (i22 < childCount) {
                childAt = getChildAt(i22);
                if (childAt.getVisibility() != 8) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i22)).intValue(), 1073741824), iMakeMeasureSpec);
                    childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                    int measuredWidth3 = childAt.getMeasuredWidth() + i13;
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                    i13 = measuredWidth3;
                }
                i22++;
            }
        } else {
            if (currentVisibleContentItemCount == 0) {
                currentVisibleContentItemCount = 1;
            }
            float f10 = size;
            float fMin = Math.min((currentVisibleContentItemCount + 3) / 10.0f, 0.9f) * f10;
            float f11 = currentVisibleContentItemCount;
            int iRound = Math.round(fMin / f11);
            int iRound2 = Math.round(f10 / f11);
            int i28 = 0;
            int iMax3 = 0;
            while (i22 < childCount) {
                View childAt3 = getChildAt(i22);
                if (childAt3.getVisibility() != 8) {
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iRound2, IntCompanionObject.MIN_VALUE), iMakeMeasureSpec);
                    if (childAt3.getMeasuredWidth() < iRound) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), iMakeMeasureSpec);
                    }
                    int measuredWidth4 = childAt3.getMeasuredWidth() + i28;
                    iMax3 = Math.max(iMax3, childAt3.getMeasuredHeight());
                    i28 = measuredWidth4;
                }
                i22++;
            }
            i13 = i28;
            iMax = iMax3;
        }
        setMeasuredDimension(i13, Math.max(iMax, getSuggestedMinimumHeight()));
    }

    public void setItemHorizontalTranslationEnabled(boolean z5) {
        this.E0 = z5;
    }
}
