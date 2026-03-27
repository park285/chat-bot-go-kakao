package com.kakao.talk.core.ui.widget.dialog.picker;

import R40.e;
import S2.m;
import S2.o;
import S2.o0;
import S2.p;
import S2.q;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView;
import com.kakao.talk.core.ui.widget.dialog.picker.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.C3006d;
import s50.h;
import tr.C3277a;

/* JADX INFO: compiled from: TalkCalendarView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0002yzB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010)\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J7\u00106\u001a\u00020\t2\u0006\u00103\u001a\u00020'2\u0006\u0010#\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0013H\u0014¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020\t2\u0006\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0013H\u0014¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020<2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020'H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020A2\b\u0010)\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bD\u0010ER\"\u0010L\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010T\u001a\u00020\"8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010$R\u0016\u0010W\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010\\\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0017\u0010a\u001a\u00020]8\u0006¢\u0006\f\n\u0004\bV\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010g\u001a\u00020b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010VR$\u0010w\u001a\u00020%2\u0006\u0010t\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010I\"\u0004\bv\u0010K¨\u0006{"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView;", "Landroid/view/ViewGroup;", "Lcom/kakao/talk/core/ui/widget/dialog/picker/b$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "r", "()V", "", "yearMonthTitle", "o", "(Ljava/lang/String;)V", "s", "k", "(Landroid/util/AttributeSet;)V", "", "size", "setTileSize", "(I)V", "setTileWidth", "setTileHeight", "color", "setSelectionColor", "resourceId", "setDateTextAppearance", "setWeekDayTextAppearance", "showOtherDates", "setShowOtherDates", "n", "(Landroid/content/Context;)I", "Lcom/kakao/talk/core/ui/widget/dialog/picker/a;", "l", "()Lcom/kakao/talk/core/ui/widget/dialog/picker/a;", "LR40/e;", "day", "", "useSmoothScroll", "p", "(LR40/e;Z)V", "Landroid/view/View$OnClickListener;", "listener", "setOnTitleClickListener", "(Landroid/view/View$OnClickListener;)V", "Lcom/kakao/talk/core/ui/widget/dialog/picker/c;", "dayView", "a", "(Lcom/kakao/talk/core/ui/widget/dialog/picker/c;)V", "changed", "t", "b", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lcom/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView$d;", "m", "(Landroid/util/AttributeSet;)Lcom/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView$d;", "shouldDelayChildPressedState", "()Z", "Landroid/view/ViewGroup$LayoutParams;", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "C", "LR40/e;", "getCurrentDate", "()LR40/e;", "setCurrentDate", "(LR40/e;)V", "currentDate", "Landroidx/viewpager/widget/ViewPager;", "D", "Landroidx/viewpager/widget/ViewPager;", "pager", "E", "Lcom/kakao/talk/core/ui/widget/dialog/picker/a;", "getAdapter", "adapter", "F", "I", "tileHeight", "G", "tileWidth", "H", "Landroid/view/ViewGroup;", "topbar", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title", "Ltr/a;", "J", "Ltr/a;", "getDateChanger", "()Ltr/a;", "dateChanger", "Landroid/widget/ImageView;", "K", "Landroid/widget/ImageView;", "buttonPast", "L", "buttonFuture", "Landroidx/viewpager/widget/ViewPager$j;", "M", "Landroidx/viewpager/widget/ViewPager$j;", "pageChangeListener", "N", "accentColor", "value", "getSelectedDay", "setSelectedDay", "selectedDay", "O", "c", "d", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class TalkCalendarView extends ViewGroup implements b.c {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int P = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public e currentDate;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ViewPager pager;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final com.kakao.talk.core.ui.widget.dialog.picker.a adapter;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int tileHeight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int tileWidth;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final ViewGroup topbar;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final TextView title;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final C3277a dateChanger;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final ImageView buttonPast;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final ImageView buttonFuture;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final ViewPager.j pageChangeListener;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public int accentColor;

    /* JADX INFO: compiled from: TalkCalendarView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, TalkCalendarView.class, "onDateTitleChanged", "onDateTitleChanged(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            Intrinsics.j(str, "p0");
            ((TalkCalendarView) ((CallableReference) this).receiver).o(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TalkCalendarView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0010R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0010¨\u0006!"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView$c;", "", "<init>", "()V", "", "showOtherDates", "", "d", "(I)Z", "e", "c", "size", "spec", "b", "(II)I", "MIN_YEAR", "I", "MAX_YEAR", "MAX_MONTHS", "INVALID_TILE_DIMENSION", "", "DEFAULT_TILE_SIZE_DP", "F", "DEFAULT_DAYS_IN_WEEK", "DEFAULT_MAX_WEEKS", "SHOW_NONE", "SHOW_OTHER_MONTHS", "SHOW_OUT_OF_RANGE", "SHOW_DECORATED_DISABLED", "SHOW_DEFAULTS", "SHOW_ALL", "VERTICAL", "HORIZONTAL", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int b(int size, int spec) {
            int mode = View.MeasureSpec.getMode(spec);
            int size2 = View.MeasureSpec.getSize(spec);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? size : size2 : kotlin.ranges.b.m(size, size2);
        }

        public final boolean c(int showOtherDates) {
            return (showOtherDates & 4) != 0;
        }

        public final boolean d(int showOtherDates) {
            return (showOtherDates & 1) != 0;
        }

        public final boolean e(int showOtherDates) {
            return (showOtherDates & 2) != 0;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: TalkCalendarView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView$d;", "Landroid/view/ViewGroup$MarginLayoutParams;", "", "tileHeight", "<init>", "(I)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends ViewGroup.MarginLayoutParams {
        public d(int i) {
            super(-1, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkCalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        Intrinsics.j(attributeSet, "attrs");
        this.tileHeight = -10;
        this.tileWidth = -10;
        setClipToPadding(false);
        setClipChildren(false);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        C3006d c3006dC = C3006d.c((LayoutInflater) systemService, null, false);
        Intrinsics.i(c3006dC, "inflate(...)");
        ConstraintLayout constraintLayout = c3006dC.c;
        this.topbar = constraintLayout;
        ImageButton imageButton = c3006dC.f;
        this.buttonPast = imageButton;
        TextView textView = c3006dC.d;
        this.title = textView;
        ImageButton imageButton2 = c3006dC.e;
        this.buttonFuture = imageButton2;
        C3277a c3277a = new C3277a(textView);
        this.dateChanger = c3277a;
        c3277a.j(new a(this));
        addView(constraintLayout);
        View viewPager = new ViewPager(context);
        this.pager = viewPager;
        com.kakao.talk.core.ui.widget.dialog.picker.a aVarL = l();
        this.adapter = aVarL;
        viewPager.setAdapter(aVarL);
        viewPager.setOffscreenPageLimit(1);
        viewPager.setPageTransformer(false, new ViewPager.k() { // from class: tr.c
            public final void a(View view, float f) {
                TalkCalendarView.e(view, f);
            }
        });
        b bVar = new b();
        this.pageChangeListener = bVar;
        viewPager.addOnPageChangeListener(bVar);
        viewPager.setLayoutParams(new d(7));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: tr.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TalkCalendarView.f(this.C, view);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: tr.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TalkCalendarView.g(this.C, view);
            }
        });
        k(attributeSet);
        imageButton.getLayoutParams().width = this.tileWidth;
        imageButton.getLayoutParams().height = this.tileHeight;
        imageButton2.getLayoutParams().width = this.tileWidth;
        imageButton2.getLayoutParams().height = this.tileHeight;
        addView(viewPager, new d(7));
        r();
    }

    public static final void e(View view, float f) {
        Intrinsics.j(view, "page");
        view.setAlpha((float) Math.sqrt(((double) 1) - ((double) Math.abs(f))));
    }

    public static final void f(TalkCalendarView talkCalendarView, View view) {
        ViewPager viewPager = talkCalendarView.pager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() - 1, true);
    }

    public static final void g(TalkCalendarView talkCalendarView, View view) {
        ViewPager viewPager = talkCalendarView.pager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
    }

    public static /* synthetic */ void q(TalkCalendarView talkCalendarView, e eVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentDate");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        talkCalendarView.p(eVar, z);
    }

    private final void setDateTextAppearance(int resourceId) {
        this.adapter.k(resourceId);
    }

    private final void setSelectionColor(int color) {
        if (color == 0) {
            if (!isInEditMode()) {
                return;
            } else {
                color = -7829368;
            }
        }
        this.accentColor = color;
        this.adapter.l(color);
        invalidate();
    }

    private final void setShowOtherDates(int showOtherDates) {
        this.adapter.m(showOtherDates);
    }

    private final void setTileHeight(int size) {
        this.tileHeight = size;
        requestLayout();
    }

    private final void setTileSize(int size) {
        this.tileWidth = size;
        this.tileHeight = size;
        requestLayout();
    }

    private final void setTileWidth(int size) {
        this.tileWidth = size;
        requestLayout();
    }

    private final void setWeekDayTextAppearance(int resourceId) {
        this.adapter.n(resourceId);
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.picker.b.c
    public void a(c dayView) {
        Intrinsics.j(dayView, "dayView");
        this.adapter.a();
        this.adapter.j(dayView.getDate(), true);
        setCurrentDate(dayView.getDate());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof d;
    }

    public final com.kakao.talk.core.ui.widget.dialog.picker.a getAdapter() {
        return this.adapter;
    }

    public final e getCurrentDate() {
        e eVar = this.currentDate;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.B("currentDate");
        return null;
    }

    public final C3277a getDateChanger() {
        return this.dateChanger;
    }

    public final e getSelectedDay() {
        e eVarG = this.adapter.g();
        return eVarG == null ? getCurrentDate() : eVarG;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final void k(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, q.n, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(q.s, -10);
            if (layoutDimension > -10) {
                setTileSize(layoutDimension);
            }
            int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(q.t, -10);
            if (layoutDimension2 > -10) {
                setTileWidth(layoutDimension2);
            }
            int layoutDimension3 = typedArrayObtainStyledAttributes.getLayoutDimension(q.r, -10);
            if (layoutDimension3 > -10) {
                setTileHeight(layoutDimension3);
            }
            int i = q.p;
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            setSelectionColor(typedArrayObtainStyledAttributes.getColor(i, n(context)));
            setShowOtherDates(typedArrayObtainStyledAttributes.getInteger(q.q, 4));
            setWeekDayTextAppearance(typedArrayObtainStyledAttributes.getResourceId(q.u, p.r0));
            setDateTextAppearance(typedArrayObtainStyledAttributes.getResourceId(q.o, p.p0));
        } catch (Exception unused) {
        }
    }

    public com.kakao.talk.core.ui.widget.dialog.picker.a l() {
        return new com.kakao.talk.core.ui.widget.dialog.picker.a(this);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(AttributeSet attrs) {
        return new d(1);
    }

    public final int n(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorAccent, typedValue, true);
        return typedValue.data;
    }

    public final void o(String yearMonthTitle) {
        s(yearMonthTitle);
        P40.a.a.c(getContext(), yearMonthTitle);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b2) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int right = ((getRight() - getLeft()) - paddingLeft) - getPaddingRight();
        int paddingTop = getPaddingTop();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int i2 = ((right - measuredWidth) / 2) + paddingLeft;
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                childAt.layout(i2, paddingTop, measuredWidth + i2, measuredHeight);
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iE;
        Object next;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int paddingLeft = ((size - getPaddingLeft()) - getPaddingRight()) / 7;
        int paddingTop = ((size2 - getPaddingTop()) - getPaddingBottom()) / 7;
        int i = this.tileWidth;
        int i2 = -1;
        if (i == -10 && this.tileHeight == -10) {
            if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
                if (mode2 == 1073741824) {
                    paddingLeft = kotlin.ranges.b.m(paddingLeft, paddingTop);
                }
                paddingTop = paddingLeft;
            } else if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
                iE = -1;
                paddingTop = -1;
            }
            iE = -1;
        } else {
            if (i > 0) {
                paddingLeft = i;
            }
            int i3 = this.tileHeight;
            if (i3 > 0) {
                paddingTop = i3;
            }
            i2 = paddingLeft;
            iE = paddingTop;
            paddingTop = -1;
        }
        if (paddingTop > 0) {
            iE = paddingTop;
        } else if (paddingTop <= 0) {
            paddingTop = i2 <= 0 ? wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 44.0f) : i2;
            if (iE <= 0) {
                iE = wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 44.0f);
            }
        } else {
            paddingTop = i2;
        }
        int i4 = paddingTop * 7;
        float f = 4;
        int i5 = (((int) (Resources.getSystem().getDisplayMetrics().density * f)) + iE) * 7;
        Iterator it = o0.b(this).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((View) next).getId() == m.T) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        int paddingBottom = i5 + (view != null ? view.getPaddingBottom() : 0) + iE;
        int paddingLeft2 = getPaddingLeft() + getPaddingRight() + i4;
        int paddingTop2 = paddingBottom + getPaddingTop() + getPaddingBottom();
        Companion companion = INSTANCE;
        setMeasuredDimension(companion.b(paddingLeft2, widthMeasureSpec), companion.b(paddingTop2, heightMeasureSpec));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.h(layoutParams, "null cannot be cast to non-null type com.kakao.talk.core.ui.widget.dialog.picker.TalkCalendarView.LayoutParams");
            d dVar = (d) layoutParams;
            if (childAt.getId() == m.T) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) dVar).height * (((int) (Resources.getSystem().getDisplayMetrics().density * f)) + iE), 1073741824));
            }
        }
    }

    public final void p(e day, boolean useSmoothScroll) {
        Intrinsics.j(day, "day");
        setCurrentDate(day);
        this.dateChanger.f(getCurrentDate());
        this.adapter.i(day);
        this.pager.setCurrentItem(this.adapter.f(e.m(day, false, 1, (Object) null), e.j(day, false, 1, (Object) null), day.h(), day.g()));
    }

    public final void r() {
        P40.a.p(P40.a.a, this.title, (String) null, 2, (Object) null);
    }

    public final void s(String yearMonthTitle) {
        TextView textView = this.title;
        ArrayList arrayList = new ArrayList();
        arrayList.add(yearMonthTitle);
        String string = getContext().getString(o.e);
        Intrinsics.i(string, "getString(...)");
        arrayList.add(string);
        String string2 = getContext().getString(o.n);
        Intrinsics.i(string2, "getString(...)");
        arrayList.add(string2);
        textView.setContentDescription(CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    public final void setCurrentDate(e eVar) {
        Intrinsics.j(eVar, "<set-?>");
        this.currentDate = eVar;
    }

    public final void setOnTitleClickListener(View.OnClickListener listener) {
        this.title.setOnClickListener(listener);
    }

    public final void setSelectedDay(e eVar) {
        Intrinsics.j(eVar, "value");
        this.adapter.a();
        setCurrentDate(eVar);
        this.dateChanger.f(getCurrentDate());
        this.adapter.i(eVar);
        this.adapter.a();
        this.adapter.j(eVar, true);
        this.pager.setCurrentItem(this.adapter.f(e.m(eVar, false, 1, (Object) null), e.j(eVar, false, 1, (Object) null), eVar.h(), eVar.g()));
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new d(1);
    }

    /* JADX INFO: compiled from: TalkCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/picker/TalkCalendarView$b", "Landroidx/viewpager/widget/ViewPager$j;", "", "position", "", "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements ViewPager.j {
        public b() {
        }

        public void onPageSelected(int position) {
            TalkCalendarView.this.getDateChanger().k(TalkCalendarView.this.getCurrentDate());
            TalkCalendarView talkCalendarView = TalkCalendarView.this;
            talkCalendarView.setCurrentDate(talkCalendarView.getAdapter().c(position, TalkCalendarView.this.getCurrentDate().h()));
            TalkCalendarView.this.getDateChanger().f(TalkCalendarView.this.getCurrentDate());
            h.p(TalkCalendarView.this.buttonPast, position != 0);
            h.p(TalkCalendarView.this.buttonFuture, position + 1 != TalkCalendarView.this.getAdapter().getCount());
        }

        public void onPageScrollStateChanged(int state) {
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
