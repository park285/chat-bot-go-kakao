package com.kakao.talk.core.ui.widget;

import S2.q;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VerticalSeekBar2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\b\u0006*\u0002<?\b\u0007\u0018\u00002\u00020\u0001:\u0001CB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010'\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010&R*\u0010+\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010&R*\u0010/\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010#\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010&R*\u00103\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010&R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "getProgress", "()I", "value", "C", "Z", "isDrawingPenType", "()Z", "setDrawingPenType", "(Z)V", "D", "I", "getMinProgress", "setMinProgress", "(I)V", "minProgress", "E", "getMaxProgress", "setMaxProgress", "maxProgress", "F", "getDrawingProgress", "setDrawingProgress", "drawingProgress", "G", "getEraserProgress", "setEraserProgress", "eraserProgress", "Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$a;", "H", "Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$a;", "getOnSeekBarChangeListener", "()Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$a;", "setOnSeekBarChangeListener", "(Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$a;)V", "onSeekBarChangeListener", "com/kakao/talk/core/ui/widget/VerticalSeekBar2$c", "Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$c;", "track", "com/kakao/talk/core/ui/widget/VerticalSeekBar2$b", "J", "Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$b;", "thumb", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class VerticalSeekBar2 extends View {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean isDrawingPenType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int minProgress;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int maxProgress;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int drawingProgress;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int eraserProgress;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public a onSeekBarChangeListener;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final c track;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final b thumb;

    /* JADX INFO: compiled from: VerticalSeekBar2.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/kakao/talk/core/ui/widget/VerticalSeekBar2$a;", "", "", "progress", "", "e", "(I)Z", "", "d", "(I)V", "c", "()V", "b", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void b();

        void c();

        void d(int progress);

        boolean e(int progress);
    }

    /* JADX INFO: compiled from: VerticalSeekBar2.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001d*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\u001b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000fR\"\u0010 \u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u001f\u0010\u000fR\u0011\u0010!\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u0011\u0010#\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\"\u0010\rR\u0011\u0010%\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b$\u0010\rR\u0011\u0010&\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\r¨\u0006'"}, d2 = {"com/kakao/talk/core/ui/widget/VerticalSeekBar2$b", "", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "l", "(Landroid/graphics/drawable/Drawable;)V", "drawable", "", "I", "k", "()I", "r", "(I)V", "width", "c", "m", "height", "d", "f", "o", "paddingLeft", "e", "h", "q", "paddingTop", "g", "p", "paddingRight", "n", "paddingBottom", "left", "j", "top", "i", "right", "bottom", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Drawable drawable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int width;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int height;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int paddingLeft;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int paddingTop;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int paddingRight;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int paddingBottom;

        public b() {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(-16777216);
            this.drawable = shapeDrawable;
        }

        public final int a() {
            return j() + this.height;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final int d() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPaddingBottom() {
            return this.paddingBottom;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getPaddingLeft() {
            return this.paddingLeft;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getPaddingRight() {
            return this.paddingRight;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getPaddingTop() {
            return this.paddingTop;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public final int j() {
            return wx0.b.e(((VerticalSeekBar2.this.getMaxProgress() - VerticalSeekBar2.this.getProgress()) * VerticalSeekBar2.this.track.getHeight()) / (VerticalSeekBar2.this.getMaxProgress() - VerticalSeekBar2.this.getMinProgress()));
        }

        public final int k() {
            return this.width;
        }

        public final void l(Drawable drawable) {
            Intrinsics.j(drawable, "<set-?>");
            this.drawable = drawable;
        }

        public final void m(int i) {
            this.height = i;
        }

        public final void n(int i) {
            this.paddingBottom = i;
        }

        public final void o(int i) {
            this.paddingLeft = i;
        }

        public final void p(int i) {
            this.paddingRight = i;
        }

        public final void q(int i) {
            this.paddingTop = i;
        }

        public final void r(int i) {
            this.width = i;
        }
    }

    /* JADX INFO: compiled from: VerticalSeekBar2.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\u001a\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0011\u0010\u001f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\r¨\u0006!"}, d2 = {"com/kakao/talk/core/ui/widget/VerticalSeekBar2$c", "", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "i", "(Landroid/graphics/drawable/Drawable;)V", "drawable", "", "I", "getWidth", "()I", "m", "(I)V", "width", "c", "j", "height", "d", "e", "k", "paddingLeft", "f", "l", "paddingRight", "left", "h", "top", "g", "right", "bottom", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Drawable drawable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int width;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int height;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int paddingLeft;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int paddingRight;

        public c() {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
            shapeDrawable.getPaint().setColor(570425344);
            this.drawable = shapeDrawable;
        }

        public final int a() {
            return h() + this.height;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final int d() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPaddingLeft() {
            return this.paddingLeft;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getPaddingRight() {
            return this.paddingRight;
        }

        public final int g() {
            return VerticalSeekBar2.this.getWidth();
        }

        public final int h() {
            return (VerticalSeekBar2.this.getHeight() - this.height) / 2;
        }

        public final void i(Drawable drawable) {
            Intrinsics.j(drawable, "<set-?>");
            this.drawable = drawable;
        }

        public final void j(int i) {
            this.height = i;
        }

        public final void k(int i) {
            this.paddingLeft = i;
        }

        public final void l(int i) {
            this.paddingRight = i;
        }

        public final void m(int i) {
            this.width = i;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalSeekBar2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public final int getDrawingProgress() {
        return this.drawingProgress;
    }

    public final int getEraserProgress() {
        return this.eraserProgress;
    }

    public final int getMaxProgress() {
        return this.maxProgress;
    }

    public final int getMinProgress() {
        return this.minProgress;
    }

    public final a getOnSeekBarChangeListener() {
        return this.onSeekBarChangeListener;
    }

    public final int getProgress() {
        return this.isDrawingPenType ? this.drawingProgress : this.eraserProgress;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        c cVar = this.track;
        cVar.getDrawable().setBounds(cVar.d() + cVar.getPaddingLeft(), cVar.h(), cVar.g() - cVar.getPaddingRight(), cVar.a());
        cVar.getDrawable().draw(canvas);
        b bVar = this.thumb;
        bVar.getDrawable().setBounds(bVar.d() + bVar.getPaddingLeft(), bVar.j() + bVar.getPaddingTop(), bVar.getWidth() - bVar.getPaddingRight(), bVar.a() - bVar.getPaddingBottom());
        bVar.getDrawable().draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        this.thumb.r(defaultSize);
        b bVar = this.thumb;
        bVar.m(bVar.k());
        this.track.m(defaultSize);
        this.track.j(defaultSize2 - this.thumb.getHeight());
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.j(event, "event");
        int action = event.getAction() & 255;
        if (action == 0) {
            a aVar = this.onSeekBarChangeListener;
            if (aVar != null) {
                aVar.c();
            }
        } else if (action == 1) {
            a aVar2 = this.onSeekBarChangeListener;
            if (aVar2 != null) {
                aVar2.b();
            }
        } else if (action == 2) {
            float height = this.track.getHeight();
            int i = this.maxProgress;
            float f = height / (i - this.minProgress);
            if (this.isDrawingPenType) {
                setDrawingProgress(i - ((int) (((event.getY() - this.track.h()) + (0.5f * f)) / f)));
            } else {
                setEraserProgress(i - ((int) (((event.getY() - this.track.h()) + (0.5f * f)) / f)));
            }
        }
        return true;
    }

    public final void setDrawingPenType(boolean z) {
        if (this.isDrawingPenType == z) {
            return;
        }
        this.isDrawingPenType = z;
        invalidate();
    }

    public final void setDrawingProgress(int i) {
        int iM = kotlin.ranges.b.m(kotlin.ranges.b.h(i, this.minProgress), this.maxProgress);
        if (this.drawingProgress == iM) {
            return;
        }
        a aVar = this.onSeekBarChangeListener;
        if (aVar == null || aVar.e(iM)) {
            this.drawingProgress = iM;
            a aVar2 = this.onSeekBarChangeListener;
            if (aVar2 != null) {
                aVar2.d(iM);
            }
            invalidate();
        }
    }

    public final void setEraserProgress(int i) {
        int iM = kotlin.ranges.b.m(kotlin.ranges.b.h(i, this.minProgress), this.maxProgress);
        if (this.eraserProgress == iM) {
            return;
        }
        a aVar = this.onSeekBarChangeListener;
        if (aVar == null || aVar.e(iM)) {
            this.eraserProgress = iM;
            a aVar2 = this.onSeekBarChangeListener;
            if (aVar2 != null) {
                aVar2.d(iM);
            }
            invalidate();
        }
    }

    public final void setMaxProgress(int i) {
        if (i <= this.minProgress) {
            throw new IllegalArgumentException("It must be maxProgress > minProgress.");
        }
        if (this.maxProgress == i) {
            return;
        }
        this.maxProgress = i;
        invalidate();
    }

    public final void setMinProgress(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("It must be minProgress >= 0.");
        }
        if (this.minProgress == i) {
            return;
        }
        this.minProgress = i;
        invalidate();
    }

    public final void setOnSeekBarChangeListener(a aVar) {
        this.onSeekBarChangeListener = aVar;
    }

    public /* synthetic */ VerticalSeekBar2(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalSeekBar2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.j(context, "context");
        this.isDrawingPenType = true;
        this.maxProgress = 100;
        int i3 = this.minProgress;
        this.drawingProgress = i3;
        this.eraserProgress = i3;
        c cVar = new c();
        this.track = cVar;
        b bVar = new b();
        this.thumb = bVar;
        int[] iArr = q.h1;
        Intrinsics.i(iArr, "VerticalSeekBar2");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        setMinProgress(typedArrayObtainStyledAttributes.getInt(q.j1, this.minProgress));
        setMaxProgress(typedArrayObtainStyledAttributes.getInt(q.i1, this.maxProgress));
        int i4 = q.k1;
        setDrawingProgress(typedArrayObtainStyledAttributes.getInt(i4, this.drawingProgress));
        setEraserProgress(typedArrayObtainStyledAttributes.getInt(i4, this.eraserProgress));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(q.q1);
        if (drawable != null) {
            cVar.i(drawable);
        }
        cVar.k(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.r1, 0));
        cVar.l(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.s1, 0));
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(q.l1);
        if (drawable2 != null) {
            bVar.l(drawable2);
        }
        bVar.o(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.n1, 0));
        bVar.q(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.p1, 0));
        bVar.p(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.o1, 0));
        bVar.n(typedArrayObtainStyledAttributes.getDimensionPixelSize(q.m1, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
