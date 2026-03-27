package com.kakao.talk.core.ui.widget.keypad;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.CharRange;
import wx0.b;
import yr.h;

/* JADX INFO: compiled from: KeypadView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010%\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/kakao/talk/core/ui/widget/keypad/KeypadView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onFinishInflate", "()V", "Lkotlin/Function1;", "", "onNumberClick", "setOnNumberClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onDeleteClick", "setOnDeleteClickListener", "(Lkotlin/jvm/functions/Function0;)V", "textResId", "onClick", "c", "(ILkotlin/jvm/functions/Function0;)V", "", "D", "Ljava/util/List;", "getNumbers", "()Ljava/util/List;", "numbers", "Lyr/h;", "E", "Lyr/h;", "getKeypadAdapter", "()Lyr/h;", "keypadAdapter", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class KeypadView extends RecyclerView {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final List<Character> numbers;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final h keypadAdapter;

    /* JADX INFO: compiled from: KeypadView.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/core/ui/widget/keypad/KeypadView$a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "<init>", "(Lcom/kakao/talk/core/ui/widget/keypad/KeypadView;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$B;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public final class a extends RecyclerView.o {
        public a() {
        }

        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.B state) {
            Intrinsics.j(outRect, "outRect");
            Intrinsics.j(view, "view");
            Intrinsics.j(parent, "parent");
            Intrinsics.j(state, "state");
            int iE = b.e(Resources.getSystem().getDisplayMetrics().density * 0.5f);
            outRect.set(iE, iE, iE, iE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KeypadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    public void c(int textResId, Function0<Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        getKeypadAdapter().B(textResId, onClick);
    }

    public h getKeypadAdapter() {
        return this.keypadAdapter;
    }

    public final List<Character> getNumbers() {
        return this.numbers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onFinishInflate() {
        super/*android.view.View*/.onFinishInflate();
        setLayoutManager(new GridLayoutManager(getContext()) { // from class: com.kakao.talk.core.ui.widget.keypad.KeypadView.onFinishInflate.1
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        });
        setAdapter(getKeypadAdapter());
        addItemDecoration(new a());
    }

    public final void setOnDeleteClickListener(Function0<Unit> onDeleteClick) {
        Intrinsics.j(onDeleteClick, "onDeleteClick");
        getKeypadAdapter().C(onDeleteClick);
    }

    public final void setOnNumberClickListener(Function1<? super Character, Unit> onNumberClick) {
        Intrinsics.j(onNumberClick, "onNumberClick");
        getKeypadAdapter().A(onNumberClick);
    }

    public /* synthetic */ KeypadView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KeypadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        List<Character> listPlus = CollectionsKt.plus(new CharRange('1', '9'), '0');
        this.numbers = listPlus;
        this.keypadAdapter = new h(listPlus, 0, 2, null);
    }
}
