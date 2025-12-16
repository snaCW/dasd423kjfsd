package rased.vpn.app.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mxtunnel.pro.R;
import defpackage.AbstractC0620dc;
import defpackage.AbstractC0868iA;
import defpackage.Bt;
import defpackage.G2;

/* loaded from: classes2.dex */
public class MaterialEditText extends G2 {
    public boolean m;
    public Drawable n;
    public final boolean o;
    public int p;
    public int q;
    public int r;
    public int s;

    public MaterialEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.m = false;
        this.o = true;
        this.p = 0;
        this.s = 40;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0868iA.b);
            this.q = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.ic_visibility_grey_900_24dp);
            this.r = typedArrayObtainStyledAttributes.getResourceId(1, R.drawable.ic_visibility_off_grey_900_24dp);
            this.p = typedArrayObtainStyledAttributes.getColor(3, 0);
            this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 40);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.q = R.drawable.ic_visibility_grey_900_24dp;
            this.r = R.drawable.ic_visibility_off_grey_900_24dp;
        }
        this.o = getResources().getConfiguration().getLayoutDirection() != 1;
        setMaxLines(1);
        setSingleLine(true);
        this.m = false;
        setTransformationMethod(PasswordTransformationMethod.getInstance());
        setSaveEnabled(true);
        if (!TextUtils.isEmpty(getText())) {
            c(true);
        }
        addTextChangedListener(new Bt(this));
    }

    public final void c(boolean z) {
        Context context;
        int i;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[1];
        Drawable drawable3 = compoundDrawables[2];
        Drawable drawable4 = compoundDrawables[3];
        if (z) {
            if (this.m) {
                context = getContext();
                i = this.r;
            } else {
                context = getContext();
                i = this.q;
            }
            Drawable drawable5 = AbstractC0620dc.getDrawable(context, i);
            drawable5.mutate();
            int i2 = this.p;
            if (i2 == 0) {
                boolean z2 = this.o;
                if (!z2) {
                    drawable = drawable5;
                }
                if (z2) {
                    drawable3 = drawable5;
                }
                setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                return;
            }
            drawable5.setTint(i2);
            boolean z3 = this.o;
            if (!z3) {
                drawable = drawable5;
            }
            if (z3) {
                drawable3 = drawable5;
            }
        } else {
            boolean z4 = this.o;
            if (!z4) {
                drawable = null;
            }
            if (z4) {
                drawable3 = null;
            }
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void finalize() throws Throwable {
        this.n = null;
        super.finalize();
    }

    public int getAdditionalTouchTargetSizePixels() {
        return this.s;
    }

    public int getVisibilityIndicatorHide() {
        return this.r;
    }

    public int getVisibilityIndicatorShow() {
        return this.q;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            boolean z = bundle.getBoolean("IS_SHOWING_PASSWORD_STATE_KEY", false);
            this.m = z;
            if (z) {
                setTransformationMethod(null);
            }
            parcelable = bundle.getParcelable("SUPER_STATE_KEY");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("SUPER_STATE_KEY", super.onSaveInstanceState());
        bundle.putBoolean("IS_SHOWING_PASSWORD_STATE_KEY", this.m);
        return bundle;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Drawable drawable;
        if (motionEvent.getAction() == 1 && (drawable = this.n) != null) {
            Rect bounds = drawable.getBounds();
            int x = (int) motionEvent.getX();
            int iWidth = bounds.width() + (this.o ? getPaddingRight() : getPaddingLeft()) + this.s;
            if ((this.o && x >= getRight() - iWidth) || (!this.o && x <= getLeft() + iWidth)) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                if (this.m) {
                    setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    setTransformationMethod(null);
                }
                setSelection(selectionStart, selectionEnd);
                this.m = !this.m;
                c(true);
                motionEvent.setAction(3);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAdditionalTouchTargetSizePixels(int i) {
        this.s = i;
    }

    @Override // defpackage.G2, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        boolean z = this.o;
        if (z && drawable3 != null) {
            this.n = drawable3;
        } else if (!z && drawable != null) {
            this.n = drawable;
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setTintColor(int i) {
        this.p = i;
    }

    public void setVisibilityIndicatorHide(int i) {
        this.r = i;
    }

    public void setVisibilityIndicatorShow(int i) {
        this.q = i;
    }
}