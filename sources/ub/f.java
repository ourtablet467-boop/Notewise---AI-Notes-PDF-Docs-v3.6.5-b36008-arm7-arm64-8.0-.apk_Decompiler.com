package ub;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41076e;

    public int getItemSpacing() {
        return this.f41074c;
    }

    public int getLineSpacing() {
        return this.f41073b;
    }

    public int getRowCount() {
        return this.f41076e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        int marginEnd;
        int marginStart;
        int i15 = 0;
        if (getChildCount() == 0) {
            this.f41076e = 0;
            return;
        }
        boolean z11 = true;
        this.f41076e = 1;
        boolean z12 = getLayoutDirection() == 1;
        int paddingRight = z12 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z12 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i16 = 0;
        int measuredWidth = paddingRight;
        int i17 = paddingTop;
        while (i16 < getChildCount()) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginStart = marginLayoutParams.getMarginStart();
                    marginEnd = marginLayoutParams.getMarginEnd();
                } else {
                    marginEnd = i15;
                    marginStart = marginEnd;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth + marginStart;
                int i18 = i13 - i11;
                int i19 = i18 - paddingLeft;
                if (!this.f41075d && measuredWidth2 > i19) {
                    measuredWidth2 = childAt.getMeasuredWidth() + paddingRight + marginStart;
                    i17 = paddingTop + this.f41073b;
                    this.f41076e++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f41076e - 1));
                int measuredHeight = childAt.getMeasuredHeight() + i17;
                if (z12) {
                    childAt.layout(i18 - measuredWidth2, i17, (i18 - measuredWidth) - marginStart, measuredHeight);
                } else {
                    childAt.layout(measuredWidth + marginStart, i17, measuredWidth2, measuredHeight);
                }
                measuredWidth += childAt.getMeasuredWidth() + marginStart + marginEnd + this.f41074c;
                paddingTop = measuredHeight;
            }
            i16++;
            z11 = z11;
            i15 = 0;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int i16 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i16 - getPaddingRight();
        int i17 = paddingTop;
        int i18 = 0;
        for (int i19 = 0; i19 < getChildCount(); i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i11, i12);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i15 = marginLayoutParams.leftMargin;
                    i14 = marginLayoutParams.rightMargin;
                } else {
                    i14 = 0;
                    i15 = 0;
                }
                int i21 = i14;
                if (childAt.getMeasuredWidth() + paddingLeft + i15 > paddingRight && !((ChipGroup) this).f41075d) {
                    paddingLeft = getPaddingLeft();
                    i17 = paddingTop + this.f41073b;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i15;
                int measuredHeight = childAt.getMeasuredHeight() + i17;
                if (measuredWidth > i18) {
                    i18 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i15 + i21 + this.f41074c + paddingLeft;
                if (i19 == getChildCount() - 1) {
                    i18 += i21;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i18;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i13 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i13 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i13) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i11) {
        this.f41074c = i11;
    }

    public void setLineSpacing(int i11) {
        this.f41073b = i11;
    }

    public void setSingleLine(boolean z5) {
        this.f41075d = z5;
    }
}
